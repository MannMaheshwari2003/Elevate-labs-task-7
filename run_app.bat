@echo off
echo ==========================================
echo    Starting Employee Database App
echo ==========================================
echo.

REM Compile the Java files
echo Compiling Java files...
javac -d . src\main\java\com\elevatelabs\employee\Employee.java
javac -d . src\main\java\com\elevatelabs\employee\SimpleEmployeeApp.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Starting the application...
echo.

REM Run the application
java com.elevatelabs.employee.SimpleEmployeeApp

echo.
echo Application closed. Press any key to exit...
pause > nul
