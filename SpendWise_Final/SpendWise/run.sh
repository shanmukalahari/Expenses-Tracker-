#!/bin/sh
# Mac / Linux launcher
cd "$(dirname "$0")"
mkdir -p out
find src -name '*.java' > sources.txt
javac -encoding UTF-8 -d out @sources.txt || { rm -f sources.txt; echo "Build failed."; exit 1; }
rm -f sources.txt
java -cp out main.Main
