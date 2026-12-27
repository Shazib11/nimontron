set -e
J=/usr/lib/android-sdk/platforms/android-23/android.jar; rm -rf /tmp/b; mkdir -p /tmp/b/c; unset JAVA_TOOL_OPTIONS
/usr/lib/jvm/java-17-openjdk-amd64/bin/javac -encoding UTF-8 -nowarn -source 8 -target 8 -bootclasspath $J -d /tmp/b/c src/*.java 2>/tmp/b/log || { grep -A3 error /tmp/b/log; echo "error: javac"; exit 1; }
dalvik-exchange --dex --min-sdk-version=26 --output=/tmp/b/classes.dex /tmp/b/c
aapt package -f -M tools/manifest-apk.xml -S android/app/src/main/res -A android/app/src/main/assets -I $J -F /tmp/b/u.apk
(cd /tmp/b && aapt add u.apk classes.dex >/dev/null); zipalign -f -p 4 /tmp/b/u.apk /tmp/b/a.apk
[ -f tools/debug.keystore ] || keytool -genkeypair -keystore tools/debug.keystore -storepass android -keypass android -alias dic -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Digital Invitation Card Test"
apksigner sign --ks tools/debug.keystore --ks-pass pass:android --min-sdk-version 29 --out digital-invitation-card.apk /tmp/b/a.apk; apksigner verify -v --min-sdk-version 29 digital-invitation-card.apk | head -5; ls -la digital-invitation-card.apk
