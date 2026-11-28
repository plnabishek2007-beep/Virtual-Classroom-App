@echo off
for /f "tokens=2" %%p in ('jps -l ^| findstr "virtual-classroom-app"') do taskkill /PID %%p /F
echo Application stop requested.
