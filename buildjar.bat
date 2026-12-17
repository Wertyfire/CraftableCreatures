@echo off
setlocal enabledelayedexpansion
set MOD_BASE_NAME=CraftableCreatures-1.3.2

echo ==============================================================================
echo                        Build jar script. Version 1.1
echo                          Launching build system...
echo ==============================================================================
echo.

echo Was version in mod MAIN CLASS updated?
echo Version in @Mod annotation must match with mcmod.info version field!
set /p CONFIRM="Type 'yes' if it was: "
if /i "%CONFIRM%" neq "yes" (
	echo Build cancelled. Exit code: 10
	goto :end
)

echo.
echo Reading version from mcmod.info...

set INFO_PATH=src\common\mcmod.info
if not exist %INFO_PATH% (
	echo File %INFO_PATH% was not found! Requesting manual version input...
	set /p MOD_VERSION="Enter mod's version: "
) else (
	set MOD_VERSION=
	for /f "tokens=2 delims=:" %%a in ('findstr /i "version" "%INFO_PATH%"') do (
		set "val=%%a"
		set "val=!val: =!"
		set "val=!val:"=!"
		set "val=!val:,=!"
		set "MOD_VERSION=!val!"
	)
	if "!MOD_VERSION!"=="" (
		echo Failed to automatically read version from mcmod.info!
		set /p MOD_VERSION="Enter mod version: "
	) else (
		echo Found current version: !MOD_VERSION!
	)
)

set MOD_NAME=%MOD_BASE_NAME%-!MOD_VERSION!

echo.
echo Starting mod compilation...
if exist build/%MOD_NAME%.jar del build/%MOD_NAME%.jar

echo. | call recompile.bat
if %errorlevel% neq 0 (
    echo [ERROR] Recompile failed! Exit code: 20
    goto :error
)
echo.
echo Recompile success.
echo.
echo Reobfuscating...
echo.
echo. | call reobfuscate.bat
::if %errorlevel% neq 0 (
::	echo Reobfuscation failed! Exit code: 21
::	goto :end
::)
echo.
echo Reobfuscation success.
echo.

if exist src\common\craftablecreatures (
	echo Copying craftablecreatures folder...
	xcopy /E /I /Y src\common\craftablecreatures reobf\minecraft\craftablecreatures >nul
)
echo.

echo Building jar...

if exist %INFO_PATH% copy %INFO_PATH% reobf\minecraft\ >nul

if not exist build mkdir build

cd reobf\minecraft
"C:\Program Files\Java\jdk1.8.0_321\bin\jar.exe" -cf ..\..\build\%MOD_NAME%.jar *

cd ..\..

echo.

echo ==============================================================================
echo          Successfully compiled mod into %MOD_NAME%.jar
echo ==============================================================================
echo.

pause