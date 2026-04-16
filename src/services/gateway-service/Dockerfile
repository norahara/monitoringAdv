FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Maven wrapper va configlar
COPY .mvn .mvn
COPY mvnw ./
COPY pom.xml ./

# Dependency cache (tezroq build uchun)
RUN chmod +x mvnw 
# && ./mvnw dependency:go-offline -B

# Source code
COPY src src

# Build (testlarsiz, chunki env talab qiladi)
RUN mvn clean package -DskipTests


# ===============================
# 2️⃣ RUNTIME STAGE
# ===============================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Jar faylni ko‘chiramiz
COPY --from=build /app/target/*.jar app.jar

# wait-for-it script (agar DB yoki boshqa service kutsa)
COPY wait-for-it.sh wait-for-it.sh
RUN chmod +x wait-for-it.sh

# Spring Boot default port
EXPOSE 8087

# Appni ishga tushirish     
CMD ["java", "-jar", "app.jar"]