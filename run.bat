@echo off
cd /d "%~dp0"
call mvn -q compile || exit /b 1
call mvn -q exec:java
