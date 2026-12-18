#!/usr/bin/env bash
# 编译并运行全部 JUnit 测试。需要先准备好 lib/ 下的 junit 和 hamcrest jar。
set -e

cd "$(dirname "$0")"

JAVAC="${JAVA_HOME:+$JAVA_HOME/bin/}javac"
JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
CP="lib/junit-4.13.2.jar;lib/hamcrest-core-1.3.jar"

rm -rf bin test-bin
mkdir -p bin test-bin

"$JAVAC" --release 8 -encoding UTF-8 -d bin $(find src/main/java -name '*.java' | tr '\n' ' ')
"$JAVAC" --release 8 -encoding UTF-8 -cp "bin;$CP" -d test-bin $(find src/test/java -name '*.java' | tr '\n' ' ')

"$JAVA" -cp "bin;test-bin;$CP" org.junit.runner.JUnitCore \
    com.gomoku.model.BoardTest \
    com.gomoku.service.WinCheckerTest \
    com.gomoku.service.GameServiceTest \
    com.gomoku.util.CoordinateParserTest
