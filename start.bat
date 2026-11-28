@echo off
echo Starting Virtual Classroom Application...
where java >nul 2>nul || (echo Java 17 or newer is required.& pause& exit /b 1)
where mysql >nul 2>nul && echo MySQL detected.
if exist mvnw.cmd (
  start "" http://localhost:8080
  mvnw.cmd spring-boot:run
) else (
  echo Maven Wrapper was not found. Run: mvnw.cmd spring-boot:run
  pause
)
