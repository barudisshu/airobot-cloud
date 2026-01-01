#!/bin/sh

# 复制项目的文件到对应docker路径，便于一键生成镜像。
usage() {
	echo "Usage: sh copy.sh"
	exit 1
}


# copy sql
echo "begin copy sql "
cp ../__data_source/** ./postgresql/db

# copy html
echo "begin copy html "
cp -r ../airobot-ui/dist/** ./nginx/html/dist || exit


# copy jar
echo "begin copy airobot-gateway "
cp ../airobot-gateway/target/airobot-gateway.jar ./airobot/gateway/jar || exit

echo "begin copy airobot-auth "
cp ../airobot-auth/target/airobot-auth.jar ./airobot/auth/jar || exit

echo "begin copy airobot-visual "
cp ../airobot-visual/airobot-monitor/target/airobot-visual-monitor.jar  ./airobot/visual/monitor/jar || exit

echo "begin copy airobot-modules-system "
cp ../airobot-modules/airobot-system/target/airobot-modules-system.jar ./airobot/modules/system/jar || exit

echo "begin copy airobot-modules-file "
cp ../airobot-modules/airobot-file/target/airobot-modules-file.jar ./airobot/modules/file/jar || exit

echo "begin copy airobot-modules-job "
cp ../airobot-modules/airobot-job/target/airobot-modules-job.jar ./airobot/modules/job/jar || exit

echo "begin copy airobot-modules-gen "
cp ../airobot-modules/airobot-gen/target/airobot-modules-gen.jar ./airobot/modules/gen/jar || exit

