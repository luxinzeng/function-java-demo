@echo off
setlocal
set "JAVA_HOME=D:\Develop\jdk25"
set "PATH=%JAVA_HOME%\bin;%PATH%"
call mvn -q -f "%~dp0pom.xml" compile
if errorlevel 1 exit /b 1
java -cp "%~dp0target\classes" com.itheima.Main
