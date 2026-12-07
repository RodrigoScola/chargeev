@echo off
cd /d "%~dp0"
echo Compilando...
if exist bin rmdir /s /q bin
if exist build rmdir /s /q build
if exist dist\ChargeEV rmdir /s /q dist\ChargeEV
javac -encoding UTF-8 -cp "lib\*" -d bin src\*.java || goto erro
mkdir build
jar --create --file build\chargeev.jar --main-class Main -C bin . || goto erro
copy /y lib\*.jar build\ >nul
echo Criando ChargeEV.exe (pode levar um minuto)...
jpackage --type app-image --name ChargeEV --app-version 1.0 --vendor ChargeEV --icon icone\chargeev.ico --input build --main-jar chargeev.jar --main-class Main --dest dist --add-modules java.base,java.desktop,java.logging,jdk.crypto.ec,jdk.localedata --jlink-options "--strip-debug --no-man-pages --no-header-files --include-locales=en,pt" || goto erro
rmdir /s /q build
echo.
echo Pronto! Abra dist\ChargeEV\ChargeEV.exe
pause
exit /b 0
:erro
echo.
echo Erro ao criar o executavel.
pause
exit /b 1
