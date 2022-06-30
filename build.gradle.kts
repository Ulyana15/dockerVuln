import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("org.springframework.boot") version "2.6.1"
    id("io.spring.dependency-management") version "1.0.11.RELEASE"
    kotlin("jvm") version "1.6.21"
    kotlin("plugin.spring") version "1.6.21"
    kotlin("plugin.jpa") version "1.6.21"
}

group = "io.toys"
version = "0.0.1-SNAPSHOT"
java.sourceCompatibility = JavaVersion.VERSION_17

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}


dependencies {
    val springBootVersion = "2.7.0"
    implementation("org.springframework.boot:spring-boot-starter-actuator:$springBootVersion")
//    implementation("org.springframework.boot:spring-boot-starter-data-jpa:$springBootVersion")
//    implementation("org.springframework.boot:spring-boot-starter-security:$springBootVersion")
//    implementation("org.keycloak:keycloak-spring-boot-starter:18.0.0")
    //ibatis
    implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:2.2.2")


    //kafka
    implementation("org.springframework.kafka:spring-kafka:2.8.6")

    implementation("com.expediagroup:graphql-kotlin-spring-server:5.4.1")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    implementation("org.liquibase:liquibase-core")
    runtimeOnly("org.postgresql:postgresql")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
    testImplementation("org.springframework.boot:spring-boot-starter-test:$springBootVersion")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation("org.testcontainers:postgresql")


    implementation("com.google.guava:guava:31.1-jre")

}

dependencyManagement {
    imports {
        mavenBom("org.testcontainers:testcontainers-bom:1.17.2")
    }
}

tasks.withType<KotlinCompile> {
    kotlinOptions {
        freeCompilerArgs = listOf("-Xjsr305=strict")
        jvmTarget = "17"
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
