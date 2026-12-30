import sbt.*

object Dependencies {

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc" %% "ui-test-runner" % "0.54.0" % Test,
    "com.typesafe" % "config"         % "1.4.10"  % Test
  )

}
