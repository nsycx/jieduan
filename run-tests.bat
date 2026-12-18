@echo off
setlocal
cd /d "%~dp0"

set "JAVAC=javac"
set "JAVA=java"
if defined JAVA_HOME (
    set "JAVAC=%JAVA_HOME%\bin\javac"
    set "JAVA=%JAVA_HOME%\bin\java"
)

set "CP=lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar"

if not exist bin mkdir bin
if not exist test-bin mkdir test-bin
del /q /s bin\*.* >nul 2>&1
del /q /s test-bin\*.* >nul 2>&1

dir /s /b src\main\java\*.java > sources-main.txt
dir /s /b src\test\java\*.java > sources-test.txt

"%JAVAC%" --release 8 -encoding UTF-8 -d bin @sources-main.txt
if errorlevel 1 goto fail
"%JAVAC%" --release 8 -encoding UTF-8 -cp "bin;%CP%" -d test-bin @sources-test.txt
if errorlevel 1 goto fail

"%JAVA%" -cp "bin;test-bin;%CP%" org.junit.runner.JUnitCore ^
    com.gomoku.model.BoardTest ^
    com.gomoku.service.WinCheckerTest ^
    com.gomoku.service.GameServiceTest ^
    com.gomoku.util.CoordinateParserTest
goto end

:fail
echo 编译失败
exit /b 1

:end
endlocal
