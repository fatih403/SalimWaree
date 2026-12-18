@echo off
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle is not installed. Install Gradle 8.11.1 or run the GitHub Actions workflow. 1>&2
  exit /b 1
)
gradle %*
