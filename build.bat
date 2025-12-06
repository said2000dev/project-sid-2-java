@echo off
REM Batch shim: forward to PowerShell build script
setlocal
set script=%~dp0build.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File "%script%" %*
endlocal
