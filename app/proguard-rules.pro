# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile
# Only used when `minifyEnabled true` is set for the release build type.

# Readable crash reports (Crashlytics uses these)
-keepattributes SourceFile,LineNumberTable,Signature,*Annotation*
-renamesourcefileattribute SourceFile

# Agora SDK (this rule was already in your file)
-keep class io.agora.**{*;}

# Firebase Realtime Database maps snapshots onto these classes by field/getter name,
# so R8 must not rename or remove their members.
-keep class com.vat.icare.pojo.** { *; }

# Room entity and its fields
-keep class com.vat.icare.utils.romDB.VitalSign { *; }

# Gson / Retrofit models, if you still use them
-keep class com.vat.icare.chats.fcm.** { *; }
