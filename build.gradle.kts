import nu.studer.gradle.jooq.JooqEdition
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jooq.meta.jaxb.Logging


plugins {
    id("org.springframework.boot")
    kotlin("jvm")
//    kotlin("kapt")
    id("nu.studer.jooq") version "7.1.1"
}

repositories {
    mavenCentral()
}

dependencies {
    val spring = "2.7.0"
    val jooq = "3.17.1"
    val kafka = "2.8.6"
    val graphql = "5.4.1"
    val jackson = "2.13.3"
    val kotlin = "1.7.0"
    val postgres = "42.3.3"
    val testcontainers = "1.17.3"

    implementation("org.springframework.boot:spring-boot-starter-actuator:$spring")
    implementation("org.springframework.boot:spring-boot-starter-jooq:$spring")
    testImplementation("org.springframework.boot:spring-boot-starter-test:$spring")
//    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor:$spring")
//    kapt("org.springframework.boot:spring-boot-configuration-processor:$spring")

    //kafka
    implementation("org.springframework.kafka:spring-kafka:$kafka")

    //graphql
    implementation("com.expediagroup:graphql-kotlin-spring-server:$graphql")

    // jackson
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:$jackson")

    //kotlin
    implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlin")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:$kotlin")

    // postgresql
    runtimeOnly("org.postgresql:postgresql:$postgres")
    jooqGenerator("org.postgresql:postgresql:$postgres")

    //tests
    testImplementation("org.testcontainers:junit-jupiter:$testcontainers")
    testImplementation("org.testcontainers:postgresql:$testcontainers")
}


tasks {
    withType<KotlinCompile> {
        kotlinOptions {
            freeCompilerArgs = listOf("-Xjsr305=strict")
            jvmTarget = "16"
        }
    }

    withType<Test> {
        useJUnitPlatform()
    }
}

jooq {
    edition.set(JooqEdition.OSS)

    configurations {
        version.set("3.16.2")
        create("main") {
            jooqConfiguration.apply {
                logging = Logging.WARN
                jdbc.apply {
                    driver = "org.postgresql.Driver"
                    url = "jdbc:postgresql://localhost:5432/core"
                    user = "root"
                    password = "root"
                }
                generator.apply {
                    name = "org.jooq.codegen.KotlinGenerator"
                    strategy.name = "org.jooq.codegen.DefaultGeneratorStrategy"
                    database.apply {
                        name = "org.jooq.meta.postgres.PostgresDatabase"
                        inputSchema = "public"
                        includes = ".*"
                        excludes = "databasechangelog | databasechangeloglock"
                    }
                    generate.apply {
                        isPojos = false
                        isSpringAnnotations = true
                        isGlobalCatalogReferences = true
                        isJavaTimeTypes = true
                        isPojosToString = false
                        isRecords = true
                        isPojosAsKotlinDataClasses = true
                    }
                    target.apply {
                        packageName = "io.toys.generated"
                        directory = "$buildDir/generated"
                    }
                }
            }
        }
    }
}
