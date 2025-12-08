import sbt.*

object Versions {
  val springBoot      = "4.0.0"
  val jacksonScala    = "3.0.3"
  val hibernate       = "6.5.2.Final"
  val h2              = "2.4.240"
  val junit           = "5.4.0"
  val scalatest       = "3.2.19"
  val scalactic       = "3.2.19"
}

object Libs {

  // Jackson
  val jacksonModuleScala =
    "tools.jackson.module" %% "jackson-module-scala" % Versions.jacksonScala

  // Spring Boot
  val springBootWeb =
    "org.springframework.boot" % "spring-boot-starter-web" % Versions.springBoot

  val springBootJdbc =
    "org.springframework.boot" % "spring-boot-starter-jdbc" % Versions.springBoot

  val springBootDataJdbc =
    "org.springframework.boot" % "spring-boot-starter-data-jdbc" % Versions.springBoot

  val springBootDataJpa =
    "org.springframework.boot" % "spring-boot-starter-data-jpa" % Versions.springBoot

  val springBootWebMvcTest =
    "org.springframework.boot" % "spring-boot-starter-webmvc-test" % Versions.springBoot

  val springBootTest =
    "org.springframework.boot" % "spring-boot-starter-test" % Versions.springBoot % Test

  // H2
  val h2 =
    "com.h2database" % "h2" % Versions.h2 % Test

  // JUnit
  val junitApi =
    "org.junit.jupiter" % "junit-jupiter-api" % Versions.junit % Test

  // ScalaTest
  val scalatest =
    "org.scalatest" %% "scalatest" % Versions.scalatest % Test

  val scalactic =
    "org.scalactic" %% "scalactic" % Versions.scalactic

  val springBootAll: Seq[ModuleID] = Seq(
    springBootWeb,
    springBootJdbc,
    springBootDataJdbc,
    springBootDataJpa,
    springBootWebMvcTest
  )

  val testAll: Seq[ModuleID] = Seq(
    springBootTest,
    junitApi,
    scalatest
  )

  val runtimeAll: Seq[ModuleID] = Seq(
    h2
  )
}
