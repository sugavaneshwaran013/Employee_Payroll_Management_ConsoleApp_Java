@echo off
echo Compiling...
javac -d out -cp ".;lib/mysql-connector-j-9.5.0.jar" src/*.java
if errorlevel 1 goto :error

echo Running...
java -cp ".;lib/mysql-connector-j-9.5.0.jar;out" App
goto :eof

:error
echo Compilation failed.
pause
