@echo off
where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (mvn %*) else (echo Maven is not installed. See README.md for Maven Wrapper bootstrap instructions.& exit /b 1)
