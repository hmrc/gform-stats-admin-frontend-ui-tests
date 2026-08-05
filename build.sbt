lazy val root = (project in file("."))
  .disablePlugins(JUnitXmlReportPlugin) // Required to prevent duplicate ScalaTest/sbt JUnit XML reports
  .settings(
      name := "gform-stats-admin-frontend-ui-tests",
      version := "0.1.0",
      scalaVersion := "3.3.4",
      libraryDependencies ++= Dependencies.test,
      scalafmtOnCompile := true,
      (Compile / compile) := ((Compile / compile) dependsOn(Compile / scalafmtSbtCheck, Compile / scalafmtCheckAll)).value
  )
