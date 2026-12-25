#!/bin/sh
# Builds the browser demo into dist/. Needs a JDK, version 17 or newer.
set -e
cd "$(dirname "$0")/.."

rm -rf dist out/demo
mkdir -p dist out/demo
cp web/index.html web/style.css web/demo.js dist/

javac --release 17 -d out/demo -sourcepath src web/DemoLauncher.java
cp web/sample-wallet.txt out/demo/
jar --create --file dist/wallet.jar --main-class DemoLauncher -C out/demo .
