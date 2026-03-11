val scala3Version = "3.8.2"

lazy val root = project
  .in(file("."))
  .settings(
    name := "Hello LLM4S",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      "org.llm4s" %% "core" % "0.2.9"
    ),

    libraryDependencies += "org.scalameta" %% "munit" % "1.2.4" % Test
  )
