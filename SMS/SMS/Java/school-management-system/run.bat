@echo off
echo Cleaning old compiled files...
rmdir /s /q out
mkdir out

echo Compiling all Java files...
javac -d out -cp src\main\java src\main\java\org\sms\Main.java

if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b
)

echo Running...
cd out
java org.sms.Main

pause
