#!/usr/bin/env bash

echo ""
echo "[信息] 使用Jar命令运行Modules-System工程。"
echo ""

cd "$(dirname "$0")" || exit
cd ../airobot-modules/airobot-system/target || exit

JAVA_OPTS="-Xms512m -Xmx1024m -XX:MetaspaceSize=128m -XX:MaxMetaspaceSize=512m"

java "$JAVA_OPTS" -jar airobot-modules-system.jar
