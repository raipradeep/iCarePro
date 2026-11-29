# iCare Pro

An Android health-care app that connects **patients and doctors**. Patients can measure basic vital signs with the phone camera, chat and video-call doctors, book appointments, and get medicine reminders.

> ⚠️ **Disclaimer:** This is a college/learning project. The vital-sign readings are estimates and are **not a medical device**. Do not use them for diagnosis or treatment.

## Screenshots

<img width="250" alt="Screenshot_20261129-134854" src="https://github.com/user-attachments/assets/0c123826-6d10-46a7-b59f-25093beb6c11" />
<img width="250" alt="Screenshot_20261129-134351" src="https://github.com/user-attachments/assets/9c922281-a0db-44fc-a447-694fc76b56ba" />
<img width="250" alt="Screenshot_20261129-134432" src="https://github.com/user-attachments/assets/07892b63-0403-423c-a7cf-3a91e094c6bb" />
<img width="250" alt="Screenshot_20261129-124454" src="https://github.com/user-attachments/assets/0c91b132-c0ab-484f-9bb0-ed8ceeb12cf9" />
<img width="250"  alt="Screenshot_20261129-124442" src="https://github.com/user-attachments/assets/bd0ad18c-389f-4624-a5b3-667518cf36c8" />

## Features

### For patients
- **Onboarding, registration and login** with Firebase Authentication (email and password).
- **Vital signs measurement**: put your finger over the rear camera and flash. The app estimates heart rate, respiratory rate, blood pressure (systolic/diastolic) and oxygen level using signal processing (FFT / filtering).
- **Results and history**: add your blood sugar by hand, save the reading, and look back at your history. Readings are stored on the device with Room.
- **Find doctors**: browse registered doctors and open their details (speciality, degree, college, certification).
- **Appointment booking** with a doctor.
- **Chat** with doctors in real time: typing indicator, seen status and image messages.
- **Audio and video calls** using Agora, with an incoming-call screen.
- **Medicine reminders**: add a medicine and get an alarm and notification at the set time.
- **Edit profile**: name, photo, age, height, weight and so on.
- **Push notifications** with Firebase Cloud Messaging.

### For doctors
- Separate **doctor registration** (degree, speciality, college, certification, photo).
- **Doctor home screen** that lists the bookings made with them.
- Chat and call patients.

## Tech stack

| Area | What is used |
|---|---|
| Language | Java (Kotlin plugin enabled for Room KTX) |
| UI | XML layouts, View Binding and Data Binding, Material Components, RecyclerView |
| Backend | Firebase Authentication, Realtime Database, Cloud Storage, Cloud Messaging, Crashlytics, In-App Messaging |
| Local storage | Room (`vitalSigns_table`), ViewModel and LiveData |
| Calls | Agora RTC SDK |
| Networking | Retrofit, OkHttp, Gson |
| Images | Glide, Picasso, CircleImageView |
| Build | Gradle 8.13, Android Gradle Plugin 8.13.2, Kotlin 1.9.24, Java 17 |
| SDK | minSdk 24, targetSdk and compileSdk 33 |

## Project structure

```
app/src/main/java/com/vat/icare/
├── onBoarding/          intro screens
├── login/ registration/ doctorRegistration/   sign in and sign up
├── main/                patient home (bottom navigation: Doctors, BP/Heart, Chats, Profile)
├── doctor/              doctor screens (home, details, chat, edit profile)
├── appointmentBooking/  book and list appointments
├── virtualSigns/        camera-based vital signs, results and history (FFT, image processing)
├── chats/               one-to-one chat, adapters, FCM helpers, Agora token code
├── calls/               audio, video and incoming-call screens
├── medicineAlerts/      add medicine, alarm and notification
├── editProfile/         profile editing
├── service/             Firebase Messaging service
├── pojo/ domin/ utils/  models, ViewModels, Room database, helpers
```

## Firebase data layout

| Node | Purpose |
|---|---|
| `Users/{uid}` | profile, `type` (`Doctor` or patient), online status, FCM token, call state (`Incoming`, `Outgoing`) |
| `Chats/{uid}/{otherUid}` | chat list entry, `typing` and `seen` flags |
| `Messages/...` | chat messages |
| `Bookings` | appointments (`doctorId`, patient, date and so on) |
| `Notifications/{uid}` | notification queue |
| Storage `message_images/` | images sent in chat |

## Setup (run it with your own Firebase)

1. Clone the repo and open it in Android Studio. Use JDK 17 or newer as the Gradle JDK.
2. In the [Firebase console](https://console.firebase.google.com), create a project and add an Android app with package name `com.vat.icare`.
3. Run `./gradlew signingReport` and add your debug **SHA-1 and SHA-256** under Project settings, then **Add fingerprint**.
4. Enable **Authentication** (Email/Password, and Google if you use it), **Realtime Database**, **Storage**, **Cloud Messaging** and **Crashlytics**.
5. Download `google-services.json` and put it in `app/`. This file is git-ignored, so do not commit it.
6. Create an [Agora](https://www.agora.io) project and put your App ID where the call screens expect it. Do not commit the App Certificate.
7. Apply the security rules from the section below, then run the app.

## Security notes (read before publishing)

- Never commit `google-services.json`, Agora certificates, FCM keys or keystores.
- Do not store passwords in the database. Firebase Auth already handles them.
- Write Realtime Database rules so users can only read and write their own data and their own chats. Do not leave test-mode rules in place.
- Generate Agora tokens on a server or Cloud Function, not inside the app.

## Roadmap / To do

**Fix first**
- [ ] Remove the hardcoded Agora App Certificate and the old FCM server key from the code.
- [ ] Stop saving passwords in the database during registration.
- [ ] Replace the committed `google-services.json` with your own and add it to `.gitignore`.
- [ ] Remove the `firebase-crash` dependency (Crashlytics replaces it) and add a Facebook app ID only if Facebook login is kept.
- [ ] Finish `PersonalChats.sendMessage()` (it clears the text box but does not yet write the message).
- [ ] Fix `InComingCallActivity.cancelCall()` (`HasCalled` is checked but `IsCalling` is read).
- [ ] Fix `EditProfileActivity` image pick (crashes because `data.getExtras()` is null).
- [ ] Show the heart rate correctly on the results screen.

**Backend and quality**
- [ ] Database security rules and `.indexOn` indexes.
- [ ] Query only the data needed (doctors by `type`, bookings by `doctorId`) instead of downloading whole nodes.
- [ ] Remove listeners in `onStop` / `onDestroyView` to avoid leaks and crashes.
- [ ] Push notifications through FCM HTTP v1 using a Cloud Function.
- [ ] Update dependencies, `targetSdk` and `compileSdk` (Google Play now requires a newer target).

**Feature ideas**
- [ ] Forgot-password and email verification.
- [ ] Appointment status (pending, accepted, cancelled) with notifications.
- [ ] Doctor availability slots and ratings.
- [ ] Sync vital-sign history to Firebase and share it with a doctor.
- [ ] Charts for heart rate, blood pressure and sugar over time.
- [ ] Medicine reminders that survive a reboot and repeat daily.
- [ ] Dark mode, and Hindi and other languages.
- [ ] Unit and UI tests, plus GitHub Actions to build on every push.

## Credits

Developed by **Pradeep Rai** for a college project, in collaboration with _(add your partner's name)_.
