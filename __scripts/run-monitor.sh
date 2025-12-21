#!/usr/bin/env bash

echo ""
echo "[信息] 使用Jar命令运行Monitor工程。"
echo ""

cd "$(dirname "$0")" || exit
cd ../airobot-visual/airobot-monitor/target || exit

JAVA_OPTS="-Xms512m -Xmx1024m -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m"

java "$JAVA_OPTS" -jar airobot-visual-monitor.jar
