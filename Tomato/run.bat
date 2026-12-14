
@echo off
title Tomato Food Ordering System

echo.
echo ==================================
echo       TOMATO FOOD ORDERING
echo ==================================
echo.

if not exist out mkdir out

echo Compiling Java files...

javac -encoding UTF-8 -d out Main.java TomatoOrchestrator.java factories\*.java managers\*.java models\*.java services\*.java strategies\*.java utils\*.java

if errorlevel 1 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo Starting Tomato...
echo.

java -Dfile.encoding=UTF-8 -cp out Tomato.Main

echo.
echo ==================================
echo          APPLICATION CLOSED
echo ==================================

pause
