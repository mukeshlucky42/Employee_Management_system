@echo off
setlocal
if not exist out mkdir out
echo Compiling Employee Management System...
javac -d out src\main\java\com\example\ems\*.java
if errorlevel 1 (
  echo Compilation failed. Check that JDK 17 or later is installed.
  exit /b 1
)
echo Starting application...
java -cp out com.example.ems.Main
