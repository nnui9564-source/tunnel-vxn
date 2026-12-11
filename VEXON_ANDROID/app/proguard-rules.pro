# VEXON — ProGuard/R8 rules
# Goal: obfuscate our own app code (class/method/field names) and strip unused code,
# while keeping everything the Xray JNI bridge and the SSH library find by exact name.

# --- Xray-core (gomobile AAR): Go calls into these exact Java class/method signatures over JNI.
# Renaming or stripping anything here breaks the native bridge at runtime (not at compile time).
-keep class libv2ray.** { *; }
-keep interface libv2ray.** { *; }
-keepclassmembers class libv2ray.** { *; }

# --- JSch (SSH): looks up cipher/kex/mac/signature implementation classes by name at runtime.
-keep class com.jcraft.jsch.** { *; }
-dontwarn com.jcraft.jsch.**

# --- org.json: part of the Android platform, nothing to keep, but avoid shrinker warnings.
-dontwarn org.json.**

# --- VpnService / BroadcastReceiver / notifications reference classes via Intent by name.
-keep class com.vexon.vpn.VexonVpnService { *; }
-keep class com.vexon.vpn.MainActivity { *; }
-keep class com.vexon.vpn.VxnFileProvider { *; }

# Keep line numbers for readable crash traces, but hide the real source file name.
-keepattributes SourceFile
-renamesourcefileattribute VEXON

# Obf is referenced only by name-independent calls, nothing to keep, but silence shrinker notes.
-dontnote com.vexon.vpn.Obf
