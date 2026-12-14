#!/data/data/com.termux/files/usr/bin/bash

set -e

PROJECT="$HOME/NovaBank/android"
APP="$PROJECT/app"

SDK="$HOME/lib/android-sdk-9123335"

# Android 35 is needed to compile the biometric Java code.
JAVA_PLATFORM="$SDK/platforms/android-35"

# Android 28 works with the ARM64 Termux aapt2.
RESOURCE_PLATFORM="$SDK/platforms/android-28"

BUILD_TOOLS="$SDK/build-tools/37.0.0"

AAPT2="$PREFIX/bin/aapt2"
D8="$BUILD_TOOLS/d8"
APKSIGNER="$PREFIX/bin/apksigner"

BUILD="$APP/build-debug"

rm -rf "$BUILD"

mkdir -p "$BUILD/classes"
mkdir -p "$BUILD/dex"
mkdir -p "$BUILD/res"
mkdir -p "$BUILD/apk"

echo "================================"
echo " NovaBank Debug Build"
echo "================================"

echo "1. Compiling resources..."

"$AAPT2" compile \
    --dir "$APP/src/main/res" \
    -o "$BUILD/resources.zip"

echo "2. Linking resources..."

"$AAPT2" link \
    -o "$BUILD/apk/novabank-unsigned.apk" \
    -I "$RESOURCE_PLATFORM/android.jar" \
    --manifest "$APP/src/main/AndroidManifest.xml" \
    "$BUILD/resources.zip"

echo "3. Compiling Java..."

javac \
    -source 8 \
    -target 8 \
    -bootclasspath "$JAVA_PLATFORM/android.jar" \
    -d "$BUILD/classes" \
    "$APP/src/main/java/com/novabank/MainActivity.java"

echo "4. Converting Java to DEX..."

"$D8" \
    --lib "$JAVA_PLATFORM/android.jar" \
    --output "$BUILD/dex" \
    "$BUILD/classes/com/novabank/MainActivity.class"

echo "5. Adding classes.dex..."

cd "$BUILD/dex"

zip -j \
    "$BUILD/apk/novabank-unsigned.apk" \
    classes.dex

echo "6. Signing APK..."

"$APKSIGNER" sign \
    --ks "$HOME/NovaBank/novabank-release.keystore" \
    --ks-key-alias novabank \
    --out "$BUILD/apk/novabank-debug.apk" \
    "$BUILD/apk/novabank-unsigned.apk"

echo ""
echo "================================"
echo " BUILD SUCCESSFUL"
echo "================================"
echo ""
echo "APK:"
echo "$BUILD/apk/novabank-debug.apk"
