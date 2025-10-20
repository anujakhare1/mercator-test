ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.3.7"

lazy val root = (project in file("."))
  .settings(
    name := "mercator-test",

    libraryDependencies ++= Seq(
      "org.seleniumhq.selenium" % "selenium-java" % "4.37.0",
      "io.cucumber" %% "cucumber-scala" % "8.35.0",
      "io.cucumber" % "cucumber-junit" % "7.14.0" % Test,
      "junit" % "junit" % "4.13.2" % Test,
      "com.novocode" % "junit-interface" % "0.11" % Test
    ),

    testFrameworks += new TestFramework("junit.framework.JUnit4"),

    testOptions += Tests.Argument(TestFrameworks.JUnit, "-v", "-a"),

    scalacOptions ++= Seq(
      "-deprecation",
      "-feature",
      "-unchecked"
    )
  )
