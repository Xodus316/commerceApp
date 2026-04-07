plugins {
	java
	id("org.springframework.boot") version "4.0.5"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.commerceTool"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(26)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.springframework.boot:spring-boot-starter-mongodb")
	implementation("org.springframework.boot:spring-boot-starter-restclient")
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	developmentOnly("org.springframework.boot:spring-boot-docker-compose")
	runtimeOnly("org.postgresql:postgresql")
	testImplementation("org.springframework.boot:spring-boot-starter-jdbc-test")
	testImplementation("org.springframework.boot:spring-boot-starter-mongodb-test")
	testImplementation("org.springframework.boot:spring-boot-starter-restclient-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

// Frontend build integration
val nodeModulesDir = "${projectDir}/frontend/node_modules"
val frontendBuildDir = "${projectDir}/frontend/build"
val resourcesDir = "${projectDir}/src/main/resources/static"

tasks.register<Exec>("npmInstall") {
	description = "Install npm dependencies for frontend"
	group = "frontend"
	workingDir = file("${projectDir}/frontend")
	commandLine = listOf("npm", "install")
	outputs.dir(nodeModulesDir)
}

tasks.register<Exec>("npmBuild") {
	description = "Build React frontend"
	group = "frontend"
	workingDir = file("${projectDir}/frontend")
	commandLine = listOf("npm", "run", "build")
	dependsOn("npmInstall")
	inputs.dir("${projectDir}/frontend/src")
	inputs.file("${projectDir}/frontend/package.json")
	outputs.dir(frontendBuildDir)
}

tasks.register<Copy>("copyFrontendBuild") {
	description = "Copy built React app to Spring Boot static resources"
	group = "frontend"
	dependsOn("npmBuild")
	from("${frontendBuildDir}/")
	into("${resourcesDir}/")
}

// Hook frontend build into the main build process
tasks.named("processResources").configure {
	dependsOn("copyFrontendBuild")
}
