# 基础镜像
FROM  maven:3.9.11-eclipse-temurin-25-alpine
# author
LABEL org.opencontainers.image.authors="airobot"

ENV JAVA_OPTS "-XX:+UnlockExperimentalVMOptions \
              -XX:+UseZGC \
              -XX:+UnlockDiagnosticVMOptions \
              -XX:+UseCompressedOops"
ENV JVM_PROPS "-Djava.security.egd=file:/dev/./urandom \
              -Dfile.encoding=UTF-8 \
              -Dguice_custom_class_loading=CHILD \
              --add-exports=java.base/jdk.internal.misc=ALL-UNNAMED \
              --add-exports=java.base/jdk.internal.ref=ALL-UNNAMED \
              --add-exports=java.base/sun.nio.ch=ALL-UNNAMED \
              --add-opens=java.base/java.lang.module=ALL-UNNAMED \
              --add-opens=java.base/java.lang.reflect=ALL-UNNAMED \
              --add-opens=java.base/java.nio=ALL-UNNAMED \
              --add-opens=java.base/sun.nio.ch=ALL-UNNAMED \
              --add-opens=java.base/java.misc=ALL-UNNAMED \
              --add-opens=java.base/jdk.internal.misc=ALL-UNNAMED \
              --add-opens=java.base/jdk.internal.loader=ALL-UNNAMED \
              --add-opens=java.base/jdk.internal.ref=ALL-UNNAMED \
              --add-opens=java.base/jdk.internal.reflect=ALL-UNNAMED \
              --add-opens=java.base/jdk.internal.module=ALL-UNNAMED \
              -Xshare:off \
              --enable-native-access=ALL-UNNAMED \
              -Dio.netty.tryReflectionSetAccessible=true"

# 挂载目录
VOLUME /home/airobot
# 创建目录
RUN mkdir -p /home/airobot
# 指定路径
WORKDIR /home/airobot
# 复制jar文件到路径
COPY ./jar/airobot-gateway.jar /home/airobot/airobot-gateway.jar
# 启动网关服务
ENTRYPOINT ["/bin/sh","-c","java $JAVA_OPTS $JVM_PROPS -jar airobot-gateway.jar"]
