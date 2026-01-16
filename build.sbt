name := """pulmonary-play"""

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayJava)

scalaVersion := "2.13.12"

libraryDependencies ++= Seq(
  guice,

  // Drools
  "org.drools" % "drools-core" % "7.74.1.Final",
  "org.drools" % "drools-compiler" % "7.74.1.Final",
  "org.kie"    % "kie-api" % "7.74.1.Final",
  "org.kie"    % "kie-ci"  % "7.74.1.Final"
)



