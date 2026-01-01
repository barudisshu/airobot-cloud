truncate table users cascade;
insert into users (username, password, enabled)
values ('nacos', '$2a$10$EuWPZHzz32dJN7jexM34MOeYirDdFAZm2kuWj7VEOJhhZkDrxfvUu', TRUE);

truncate table roles cascade;
insert into roles (username, role)
VALUES ('nacos', 'ROLE_ADMIN');

truncate table config_info cascade;
insert into config_info(data_id, group_id, content, md5, gmt_create, gmt_modified, src_user, src_ip, app_name,
                        tenant_id, c_desc, c_use, effect, type, c_schema, encrypted_data_key)
values ('application-dev.yml', 'DEFAULT_GROUP',
        'spring:
  autoconfigure:
    exclude: com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure

# feign 配置
feign:
  sentinel:
    enabled: true
  okhttp:
    enabled: true
  httpclient:
    enabled: false
  client:
    config:
      default:
        connectTimeout: 10000
        readTimeout: 10000
  compression:
    request:
      enabled: true
      min-request-size: 8192
    response:
      enabled: true

# 暴露监控端点
management:
  endpoints:
    web:
      exposure:
        include: ''*''
',
        '9928f41dfb10386ad38b3254af5692e0', '2020-05-20 12:00:00', '2024-08-29 12:14:45', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '通用配置', 'null', 'null', 'yaml', '', ''),
       ('airobot-gateway-dev.yml', 'DEFAULT_GROUP',
        'spring:
  threads:
    virtual:
      enabled: true
  data:
    redis:
      host: airobot-redis
      port: 6379
      password: P@ssw0rd
  cloud:
    gateway:
      server:
        webmvc:
          routes:
          # 认证中心
          - id: airobot-auth
            uri: lb://airobot-auth
            predicates:
              - Path=/auth/**
            filters:
              # 验证码处理
              - CacheRequestBody
              - ValidateCodeFilter
              - StripPrefix=1
          # 代码生成
          - id: airobot-gen
            uri: lb://airobot-gen
            predicates:
              - Path=/code/**
            filters:
              - StripPrefix=1
          # 定时任务
          - id: airobot-job
            uri: lb://airobot-job
            predicates:
              - Path=/schedule/**
            filters:
              - StripPrefix=1
          # 系统模块
          - id: airobot-system
            uri: lb://airobot-system
            predicates:
              - Path=/system/**
            filters:
              - StripPrefix=1
          # 文件服务
          - id: airobot-file
            uri: lb://airobot-file
            predicates:
              - Path=/file/**
            filters:
              - StripPrefix=1
',
        '8c27a047f057fc05e5fc223adeb9c685', '2020-05-14 14:17:55', '2024-09-14 04:49:34', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '网关模块', 'null', 'null', 'yaml', '', ''),
       ('airobot-auth-dev.yml', 'DEFAULT_GROUP',
        'spring:
  data:
    redis:
      host: airobot-redis
      port: 6379
      password: P@ssw0rd
',
        '72565b1a725e013154ee57c8fd3045c4', '2020-11-20 00:00:00', '2024-09-14 04:49:42', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '认证中心', 'null', 'null', 'yaml', '', ''),
       ('airobot-monitor-dev.yml', 'DEFAULT_GROUP',
        '# spring
spring:
  security:
    user:
      name: airobot
      password: 123456
  boot:
    admin:
      ui:
        title: 爱宝服务状态监控
',
        '6f122fd2bfb8d45f858e7d6529a9cd44', '2020-11-20 00:00:00', '2024-08-29 12:15:11', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '监控中心', 'null', 'null', 'yaml', '', ''),
       ('airobot-system-dev.yml', 'DEFAULT_GROUP',
        '# spring配置
spring:
  data:
    redis:
      host: airobot-redis
      port: 6379
      password: P@ssw0rd
  datasource:
    druid:
      stat-view-servlet:
        enabled: true
        loginUsername: airobot
        loginPassword: 123456
    dynamic:
      druid:
        initial-size: 5
        min-idle: 5
        maxActive: 20
        maxWait: 60000
        connectTimeout: 30000
        socketTimeout: 60000
        timeBetweenEvictionRunsMillis: 60000
        minEvictableIdleTimeMillis: 300000
        validationQuery: SELECT 1 FROM DUAL
        testWhileIdle: true
        testOnBorrow: false
        testOnReturn: false
        poolPreparedStatements: true
        maxPoolPreparedStatementPerConnectionSize: 20
        filters: stat,slf4j
        connectionProperties: druid.stat.mergeSql=true;druid.stat.slowSqlMillis=5000
      datasource:
        # 主库数据源
        master:
          driver-class-name: org.postgresql.Driver
          url: jdbc:postgresql://airobot-postgres:5432/airobot-cloud
          username: postgres
          password: P@ssw0rd
        # 从库数据源
        # slave:
          # username:
          # password:
          # url:
          # driver-class-name:

# mybatis配置
mybatis:
  # 搜索指定包别名
  typeAliasesPackage: com.airobot.system
  # 配置mapper的扫描，找到所有的mapper.xml映射文件
  mapperLocations: classpath:mapper/**/*.xml

# springdoc配置
springdoc:
  gatewayUrl: http://localhost:8080/${spring.application.name}
  api-docs:
    # 是否开启接口文档
    enabled: true
  info:
    # 标题
    title: 系统模块接口文档
    # 描述
    description: 系统模块接口描述
    # 作者信息
    contact:
      name: RuoYi
      url: https://airobot.vip
',
        'a79ae256018abb7f3bbaba923baeb6af', '2020-11-20 00:00:00', '2024-09-14 04:49:54', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '系统模块', 'null', 'null', 'yaml', '', ''),
       ('airobot-gen-dev.yml', 'DEFAULT_GROUP',
        '# spring配置
spring:
  data:
    redis:
      host: airobot-redis
      port: 6379
      password: P@ssw0rd
  datasource:
    driver-class-name: org.postgresql.Driver
    url: jdbc:postgresql://airobot-postgres:5432/airobot-cloud
    username: postgres
    password: P@ssw0rd

# mybatis配置
mybatis:
  # 搜索指定包别名
  typeAliasesPackage: com.airobot.gen.domain
  # 配置mapper的扫描，找到所有的mapper.xml映射文件
  mapperLocations: classpath:mapper/**/*.xml

# springdoc配置
springdoc:
  gatewayUrl: http://localhost:8080/${spring.application.name}
  api-docs:
    # 是否开启接口文档
    enabled: true
  info:
    # 标题
    title: 代码生成接口文档
    # 描述
    description: 代码生成接口描述
    # 作者信息
    contact:
      name: RuoYi
      url: https://airobot.vip

# 代码生成
gen:
  # 作者
  author: airobot
  # 默认生成包路径 system 需改成自己的模块名称 如 system monitor tool
  packageName: com.airobot.system
  # 自动去除表前缀，默认是false
  autoRemovePre: false
  # 表前缀（生成类名不会包含表前缀，多个用逗号分隔）
  tablePrefix: sys_
  # 是否允许生成文件覆盖到本地（自定义路径），默认不允许
  allowOverwrite: false',
        '669b20230daf5b2eddda1c87a1e755d7', '2020-11-20 00:00:00', '2024-12-25 08:39:25', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '代码生成', 'null', 'null', 'yaml', '', ''),
       ('airobot-job-dev.yml', 'DEFAULT_GROUP',
        '# spring配置
spring:
  data:
    redis:
      host: airobot-redis
      port: 6379
      password: P@ssw0rd
  datasource:
    driver-class-name: org.postgresql.Driver
    url: jdbc:postgresql://airobot-postgres:5432/airobot-cloud
    username: postgres
    password: P@ssw0rd

# mybatis配置
mybatis:
  # 搜索指定包别名
  typeAliasesPackage: com.airobot.job.domain
  # 配置mapper的扫描，找到所有的mapper.xml映射文件
  mapperLocations: classpath:mapper/**/*.xml

# springdoc配置
springdoc:
  gatewayUrl: http://localhost:8080/${spring.application.name}
  api-docs:
    # 是否开启接口文档
    enabled: true
  info:
    # 标题
    title: 定时任务接口文档
    # 描述
    description: 定时任务接口描述
    # 作者信息
    contact:
      name: RuoYi
      url: https://airobot.vip
',
        '225445e638148dbcbadda8d9774ce3fd', '2020-11-20 00:00:00', '2024-09-14 04:50:12', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '定时任务', 'null', 'null', 'yaml', '', ''),
       ('airobot-file-dev.yml', 'DEFAULT_GROUP',
        '# 本地文件上传
file:
    domain: http://localhost:9300
    path: D:/airobot/uploadPath
    prefix: /statics

# FastDFS配置
fdfs:
  domain: http://localhost
  soTimeout: 3000
  connectTimeout: 2000
  trackerList: localhost:22122

# Minio配置
minio:
  url: http://localhost:9000
  accessKey: minioadmin
  secretKey: minioadmin
  bucketName: test

  # 防盗链配置
referer:
  # 防盗链开关
  enabled: false
  # 允许的域名列表
  allowed-domains: localhost,localhost,airobot.vip,www.airobot.vip
',
        '095791a04211d6e3d294359b21357394', '2020-11-20 00:00:00', '2025-09-02 05:10:11', 'nacos', '0:0:0:0:0:0:0:1',
        '', '', '文件服务', 'null', 'null', 'yaml', '', ''),
       ('sentinel-airobot-gateway', 'DEFAULT_GROUP',
        '[
    {
        "resource": "airobot-auth",
        "count": 500,
        "grade": 1,
        "limitApp": "default",
        "strategy": 0,
        "controlBehavior": 0
    },
	{
        "resource": "airobot-system",
        "count": 1000,
        "grade": 1,
        "limitApp": "default",
        "strategy": 0,
        "controlBehavior": 0
    },
	{
        "resource": "airobot-gen",
        "count": 200,
        "grade": 1,
        "limitApp": "default",
        "strategy": 0,
        "controlBehavior": 0
    },
	{
        "resource": "airobot-job",
        "count": 300,
        "grade": 1,
        "limitApp": "default",
        "strategy": 0,
        "controlBehavior": 0
    }
]',
        '9f3a3069261598f74220bc47958ec252', '2020-11-20 00:00:00', '2020-11-20 00:00:00', NULL, '0:0:0:0:0:0:0:1', '',
        '', '限流策略', 'null', 'null', 'json', NULL, '');

