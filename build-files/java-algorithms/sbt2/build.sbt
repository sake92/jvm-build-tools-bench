lazy val root = (project in file("."))
  .settings(
    organization := "com.thealgorithms",
    version      := "0.0.1-SNAPSHOT",
    // Pure Java project — no Scala library on the classpath
    crossPaths         := false,
    autoScalaLibrary   := false,
    libraryDependencies ++= Seq(
      "org.apache.commons" % "commons-lang3"        % "3.20.0",
      "org.apache.commons" % "commons-collections4" % "4.5.0",
      // JUnit adapter for sbt — registers the test framework automatically
      "com.github.sbt.junit" % "jupiter-interface" % "0.19.0" % Test,
      "org.junit.jupiter"    % "junit-jupiter"     % "6.0.3" % Test,
      "org.assertj"          % "assertj-core"      % "3.27.7" % Test,
      "org.mockito"          % "mockito-core"      % "5.23.0" % Test,
    ),
    // Fork the JVM for tests — required for JUnit class-loader isolation
    Test / fork := true,
    // One test JVM, one class at a time, same as the other tools (sbt 2 runs them in parallel by default)
    Test / testForkedParallel := false,
  )
