@echo off
echo Attempting to push to GitHub...
git push -u origin main
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo -----------------------------------------------------------
    echo PUSH FAILED: You likely need to authenticate.
    echo If you haven't logged in, try running:
    echo git credential-manager login
    echo or use a Personal Access Token (PAT).
    echo -----------------------------------------------------------
    pause
) else (
    echo.
    echo PUSH SUCCESSFUL!
    pause
)
