@echo off
cd /d "%~dp0"
chcp 65001 >nul
if exist QuanLyDuAn.jar (
    java -Dfile.encoding=UTF-8 -jar QuanLyDuAn.jar
    goto end
)
if not exist DuAn\build\classes mkdir DuAn\build\classes
javac -encoding UTF-8 -d DuAn\build\classes -sourcepath DuAn\src DuAn\src\Demo.java
if errorlevel 1 (
    echo Kiem tra JDK 21 tro len bang lenh javac -version
    goto end
)
java -Dfile.encoding=UTF-8 -cp DuAn\build\classes Demo
:end
pause
