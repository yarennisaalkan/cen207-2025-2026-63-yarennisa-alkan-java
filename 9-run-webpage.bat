@echo off
@setlocal enableextensions
@cd /d "%~dp0"

cd pmanagement-app

echo ========================================
echo Step 1: Running Tests...
echo ========================================
call mvn clean test -q
if %errorlevel% neq 0 (
    echo [WARNING] Tests may have failed, continuing...
)

echo.
echo ========================================
echo Step 2: Generating Site (skipping Doxygen)...
echo ========================================
call mvn site -Dexec.skip=true -q
if %errorlevel% neq 0 (
    echo [WARNING] Site had issues, continuing...
)

echo.
echo ========================================
echo Step 3: Generating Test Reports...
echo ========================================
call mvn surefire-report:report -DskipTests -q

echo.
echo ========================================
echo Step 4: Running Doxygen...
echo ========================================
cd ..
if exist "Doxyfile" (
    doxygen Doxyfile 2>nul
    echo Doxygen completed.
) else (
    if exist "Pmanagement-app\Doxyfile" (
        doxygen Pmanagement-app\Doxyfile 2>nul
        echo Doxygen completed.
    ) else (
        echo [WARNING] Doxyfile not found, skipping...
    )
)

echo.
echo ========================================
echo Step 5: Running Coverxygen...
echo ========================================
if exist "Pmanagement-app\target\site\doxygen\xml" (
    if not exist "Pmanagement-app\target\site\coverxygen" mkdir Pmanagement-app\target\site\coverxygen
    python -m coverxygen --xml-dir Pmanagement-app/target/site/doxygen/xml --src-dir Pmanagement-app/src/main/java --output Pmanagement-app/target/site/coverxygen/lcov.info --format lcov 2>nul
    echo Coverxygen completed.
    
    REM Generate HTML report
    perl C:/ProgramData/chocolatey/lib/lcov/tools/bin/genhtml Pmanagement-app/target/site/coverxygen/lcov.info -o Pmanagement-app/target/site/coverxygen --ignore-errors source 2>nul
    echo HTML report generated.
) else (
    echo [WARNING] Doxygen XML not found, skipping coverxygen...
)

cd pmanagement-app

echo.
echo ========================================
echo Starting Web Server on http://localhost:9000/
echo To Exit Press CTRL+C
echo ========================================
echo.
start http://localhost:9000/
cd target\site
python -m http.server 9000

echo Operation Completed!
pause