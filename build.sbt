
name := "scala3-springboot"
version := "1.0"
scalaVersion := "3.7.4"
organization := "io.github.freshmag"

val springBootVersion = "4.0.0"
val javaVersion = "21"

libraryDependencies ++= Seq(
  "tools.jackson.module" %% "jackson-module-scala" % "3.0.3",
  "org.springframework.boot" % "spring-boot-starter-web" % springBootVersion,
  "org.springframework.boot" % "spring-boot-starter-jdbc" % springBootVersion,
  "org.springframework.boot" % "spring-boot-starter-data-jdbc" % springBootVersion,
  "org.springframework.boot" % "spring-boot-starter-data-jpa" % springBootVersion,
  "org.springframework.boot" % "spring-boot-starter-webmvc" % springBootVersion,
  "org.springframework.boot" % "spring-boot-starter-webmvc-test" % springBootVersion,
  "org.hibernate" % "hibernate-core" % "6.5.2.Final",
  "org.springframework.boot" % "spring-boot-starter-test" % springBootVersion % Test,
  "org.junit.jupiter" % "junit-jupiter-api" % "5.4.0" % Test,
  "com.h2database" % "h2" % "2.4.240" % Runtime,
  "org.scalactic" %% "scalactic" % "3.2.19",
  "org.scalatest" %% "scalatest" % "3.2.19" % "test"
)

javacOptions ++= Seq(
  "--release", javaVersion,
  "--enable-preview",
  "--add-opens=java.base/java.lang=ALL-UNNAMED",
  "--add-opens=java.base/java.util=ALL-UNNAMED",
)

Compile / mainClass := Some("io.github.springscala.Application")