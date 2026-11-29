// Sends a push notification whenever the app writes a record to /Notifications/{uid}/{id}.
// This replaces the old client-side call to the shut-down legacy FCM API (and its hardcoded server key).
const { onValueCreated } = require("firebase-functions/v2/database");
const admin = require("firebase-admin");

admin.initializeApp();

exports.sendPush = onValueCreated("/Notifications/{uid}/{id}", async (event) => {
  const n = event.data.val();
  if (!n) return;

  const tokenSnap = await admin.database().ref(`/Users/${event.params.uid}/token`).get();
  const token = tokenSnap.val();
  if (!token) return; // user has no device registered yet

  await admin.messaging().send({
    token,
    // Data-only message: the app's FirebaseMessagingService builds the notification itself.
    data: {
      title: String(n.title || "You have a new Message"),
      body: String(n.body || ""),
      from_user_id: String(n.from || ""),
    },
    android: { priority: "high" },
  });

  // Clean up the queue entry once it has been delivered to FCM.
  await event.data.ref.remove();
});
