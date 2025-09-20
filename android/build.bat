:: Android Build Script
@echo off
echo Starting clean build...
call gradlew clean
if %ERRORLEVEL% NEQ 0 (
    echo Failed to clean project
    exit /b %ERRORLEVEL%
)

echo Building debug APK...
call gradlew assembleDebug --stacktrace
if %ERRORLEVEL% NEQ 0 (
    echo Build failed
    exit /b %ERRORLEVEL%
)

echo Build completed successfully!
exit /b 0
