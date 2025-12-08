
name := "scala3-springboot"
version := "1.0"
scalaVersion := "3.7.4"
organization := "io.github.freshmag"

val javaVersion = "21"

libraryDependencies ++=
  Seq(
    Libs.jacksonModuleScala,
    Libs.scalactic
  ) ++
    Libs.springBootAll ++
    Libs.testAll ++
    Libs.runtimeAll


javacOptions ++= Seq(
  "--release", javaVersion,
  "--enable-preview",
  "--add-opens=java.base/java.lang=ALL-UNNAMED",
  "--add-opens=java.base/java.util=ALL-UNNAMED",
)

Compile / mainClass := Some("io.github.springscala.Application")