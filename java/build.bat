@echo off
REM Build and run the Java edition of the Generalised Data Structures Library.
if not exist bin mkdir bin
dir /s /b src\*.java > sources.txt
javac -d bin @sources.txt
if errorlevel 1 goto :error
del sources.txt
echo Build successful. Running demo...
java -cp bin com.gdsl.Demo
goto :eof
:error
echo Build failed.
del sources.txt
