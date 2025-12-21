# 基础镜像
FROM nginx
# author
LABEL org.opencontainers.image.authors="airobot"

# 挂载目录
VOLUME /home/airobot/projects/airobot-ui
# 创建目录
RUN mkdir -p /home/airobot/projects/airobot-ui
# 指定路径
WORKDIR /home/airobot/projects/airobot-ui
# 复制conf文件到路径
COPY ./conf/nginx.conf /etc/nginx/nginx.conf
# 复制html文件到路径
COPY ./html/dist /home/airobot/projects/airobot-ui
