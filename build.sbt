ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.8"

lazy val root = (project in file("."))
  .settings(
    name := "ScalaTestWorking"
  )

libraryDependencies += "org.scalatest" % "scalatest_2.13" % "3.1.0" % "test"
