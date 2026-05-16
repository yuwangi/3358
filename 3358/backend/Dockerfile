# 构建阶段 (使用层缓存下载依赖)
# 基于 Maven 3.9 + Java 17
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# 1. 先拷贝配置和 pom.xml (利用缓存)
COPY settings.xml .
COPY pom.xml .

# 2. 预下载依赖 (只要 pom.xml 不变，这一层就会被 Docker 缓存)
RUN mvn -s settings.xml dependency:go-offline -B

# 3. 拷贝源码并打包
COPY src ./src
RUN mvn -s settings.xml package -DskipTests

# 运行阶段
# 使用 17-jre Ubuntu 镜像，彻底兼容
FROM eclipse-temurin:17-jre
WORKDIR /app

# 容器内时区设置
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 从构建阶段拷贝 JAR 包
COPY --from=build /app/target/*.jar app.jar

# 暴露后端端口
EXPOSE 8080

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
