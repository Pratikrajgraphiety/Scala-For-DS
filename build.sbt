ThisBuild / scalaVersion := "3.8.4"

lazy val root = (project in file("."))
  .settings(
    name := "Practical2",
    libraryDependencies += "org.scalanlp" %% "breeze" % "2.1.0"
  )