plugins {
	kotlin("jvm") version "2.2.21"
	kotlin("plugin.spring") version "2.2.21"
	id("org.springframework.boot") version "4.0.6"
	id("io.spring.dependency-management") version "1.1.7"
	kotlin("plugin.jpa") version "2.2.21"
}

group = "cat.iundarigun.boaleitura"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

val datafakerVersion = "2.5.4"
val openCsvVersion = "5.12.0"
val springdocOpenapiStarterWebmvcUIVersion = "3.0.3"
val jobrunrVersion = "8.6.1"
val archUnitVersion = "1.4.2"
val hypersistenceUtilHibernateVersion = "3.15.3"
val restAssuredVersion = "5.5.7"
val groovyVersion = "4.0.28"

dependencies {
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	implementation("org.springframework.boot:spring-boot-starter-restclient")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
	implementation("org.springframework.boot:spring-boot-starter-aspectj")

	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	runtimeOnly("org.postgresql:postgresql")
	implementation("io.hypersistence:hypersistence-utils-hibernate-71:$hypersistenceUtilHibernateVersion")

	implementation("org.flywaydb:flyway-database-postgresql")
	implementation("org.springframework.boot:spring-boot-starter-flyway")

	implementation("org.jobrunr:jobrunr-spring-boot-4-starter:$jobrunrVersion")

	implementation("com.opencsv:opencsv:$openCsvVersion")

	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:$springdocOpenapiStarterWebmvcUIVersion")

	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testImplementation("net.datafaker:datafaker:$datafakerVersion")

	testImplementation("org.springframework.boot:spring-boot-testcontainers")
	testImplementation("org.testcontainers:testcontainers-junit-jupiter")
	testImplementation("org.testcontainers:testcontainers-postgresql")

	testImplementation("io.rest-assured:rest-assured:$restAssuredVersion")
	testImplementation("org.apache.groovy:groovy:${groovyVersion}")
	testImplementation("org.apache.groovy:groovy-json:${groovyVersion}")
	testImplementation("org.apache.groovy:groovy-xml:${groovyVersion}")
	testImplementation("com.tngtech.archunit:archunit:$archUnitVersion")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
	}
}

allOpen {
	annotation("jakarta.persistence.Entity")
	annotation("jakarta.persistence.MappedSuperclass")
	annotation("jakarta.persistence.Embeddable")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
