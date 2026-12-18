#!/usr/bin/env bash
# 下载 JUnit 4 依赖到 lib/。jar 不进仓库，跑测试前先执行这个脚本。
set -e

cd "$(dirname "$0")"
mkdir -p lib

BASE="https://maven.aliyun.com/repository/public"

if [ ! -f lib/junit-4.13.2.jar ]; then
    echo "下载 junit-4.13.2.jar ..."
    curl -fsSL "$BASE/junit/junit/4.13.2/junit-4.13.2.jar" -o lib/junit-4.13.2.jar
fi

if [ ! -f lib/hamcrest-core-1.3.jar ]; then
    echo "下载 hamcrest-core-1.3.jar ..."
    curl -fsSL "$BASE/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar" -o lib/hamcrest-core-1.3.jar
fi

echo "依赖已就绪。"
