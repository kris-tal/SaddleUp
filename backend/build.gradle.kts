plugins {
	java
	alias(libs.plugins.spring.boot)
	alias(libs.plugins.spring.dependency.management)
	alias(libs.plugins.kotlin.jvm)
}

group = "app"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(
			libs.versions.java.get().toInt()
		)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation(libs.spring.boot.starter.webmvc)
	implementation(libs.spring.boot.starter.data.jpa)
	implementation(libs.spring.boot.starter.flyway)
	implementation(libs.flyway.database.postgresql)

	runtimeOnly(libs.postgresql)

	testImplementation(kotlin("stdlib"))
	testImplementation(libs.archunit.junit5)
	testImplementation(libs.spring.boot.starter.webmvc.test)
	testImplementation(libs.spring.boot.testcontainers)
	testImplementation(libs.spring.boot.starter.data.jpa.test)
	testImplementation(libs.testcontainers.postgresql)

	testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.withType<Test>().configureEach {
	useJUnitPlatform()
}