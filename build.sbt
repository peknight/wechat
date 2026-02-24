import com.peknight.build.gav.*
import com.peknight.build.sbt.*

commonSettings

lazy val wechat = (project in file("."))
  .settings(name := "wechat")
  .aggregate(
    wechatCore.jvm,
    wechatCore.js,
  )

lazy val wechatCore = (crossProject(JVMPlatform, JSPlatform) in file("wechat-core"))
  .settings(name := "wechat-core")


