#!/data/data/com.termux/files/usr/bin/bash

set -e

PROJECT="$HOME/NovaBank/android"
APP="$PROJECT/app"

SDK="$HOME/lib/android-sdk-9123335"
PLATFORM="$SDK/platforms/android-28"
BUILD_TOOLS="$SDK/build-tools/37.0.0"

rm -rf "$APP/build"

mkdir -p "$APP/build/classes"
mkdir -p "$APP/build/dex"
mkdir -p "$APP/build/apk"

echo "Compiling Java..."

javac \
    -source 8 \
    -target 8 \
    -bootclasspath "$PLATFORM/android.jar" \
    -d "$APP/build/classes" \
    "$APP/src/main/java/com/novabank/MainActivity.java"

echo "Converting Java classes to DEX..."

"$BUILD_TOOLS/d8" \
    --lib "$PLATFORM/android.jar" \
    --output "$APP/build/dex" \
    "$APP/build/classes/com/novabank/MainActivity.class"

echo "Creating APK..."

"$BUILD_TOOLS/aapt2" compile \
    --dir "$APP/src/main/res" \
    -o "$APP/build/resources.zip"

"$BUILD_TOOLS/aapt2" link \
    -o "$APP/build/apk/novabank-unsigned.apk" \
    -I "$PLATFORM/android.jar" \
    --manifest "$APP/src/main/AndroidManifest.xml" \
    "$APP/build/resources.zip"

cd "$APP/build/dex"

zip -j "$APP/build/apk/novabank-unsigned.apk" \
    classes.dex

echo "APK created:"
echo "$APP/build/apk/novabank-unsigned.apk"
