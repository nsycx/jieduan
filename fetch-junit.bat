@echo off
setlocal
cd /d "%~dp0"

if not exist lib mkdir lib

if not exist lib\junit-4.13.2.jar (
    echo 下载 junit-4.13.2.jar ...
    powershell -Command "Invoke-WebRequest -Uri 'https://maven.aliyun.com/repository/public/junit/junit/4.13.2/junit-4.13.2.jar' -OutFile 'lib\junit-4.13.2.jar'"
)

if not exist lib\hamcrest-core-1.3.jar (
    echo 下载 hamcrest-core-1.3.jar ...
    powershell -Command "Invoke-WebRequest -Uri 'https://maven.aliyun.com/repository/public/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar' -OutFile 'lib\hamcrest-core-1.3.jar'"
)

echo 依赖已就绪。
endlocal
