@echo off
cd /d "%~dp0"
if not exist out mkdir out
if exist sources.txt del sources.txt
for /r src %%f in (*.java) do @echo %%f>>sources.txt
javac -encoding UTF-8 -d out @sources.txt
if errorlevel 1 (
  echo.
  echo Build failed. Please check the Java errors above.
  del sources.txt
  pause
  exit /b 1
)
del sources.txt
java -cp out main.Main
