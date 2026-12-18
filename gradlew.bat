@echo off
setlocal
set VERSION=8.9
if not "%GRADLE_USER_HOME%"=="" (set GH=%GRADLE_USER_HOME%) else (set GH=%USERPROFILE%\.gradle)
set DIST=%GH%\wrapper\dists\gradle-%VERSION%-bin\tabfixpro-bootstrap
set GRADLE=%DIST%\gradle-%VERSION%\bin\gradle.bat
if not exist "%GRADLE%" (
  if not exist "%DIST%" mkdir "%DIST%"
  echo Downloading Gradle %VERSION%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-%VERSION%-bin.zip' -OutFile '%DIST%\gradle.zip'; Expand-Archive -Force '%DIST%\gradle.zip' '%DIST%'; Remove-Item '%DIST%\gradle.zip'"
  if errorlevel 1 exit /b 1
)
call "%GRADLE%" %*
exit /b %ERRORLEVEL%
