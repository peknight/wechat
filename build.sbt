import com.peknight.build.gav.*
import com.peknight.build.sbt.*

commonSettings

lazy val wechat = (project in file("."))
  .settings(name := "wechat")
  .aggregate(wechatCore.projectRefs *)

lazy val wechatCore = (projectMatrix in file("wechat-core"))
  .settings(name := "wechat-core")
  .jvmPlatform(scalaVersions = Seq(scala.scala3.version))
  .jsPlatform(scalaVersions = Seq(scala.scala3.version))
