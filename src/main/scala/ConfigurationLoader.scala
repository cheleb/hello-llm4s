import org.llm4s.config.Llm4sConfig

object ConfigurationLoader {
  def load(): Unit = {
    // 1. Load configuration at the application boundary
    val configResult = for {
      providerConfig <- Llm4sConfig.provider()
      tracingConfig <- Llm4sConfig.tracing()
      embeddingsConfig <- Llm4sConfig.embeddings()
    } yield (providerConfig, tracingConfig, embeddingsConfig)

    // 2. Pass configuration to your application components
    configResult match {
      case Right((provider, tracing, embeddings)) =>
        // Initialize your application with loaded config
        // val app = new MyApplication(provider, tracing, embeddings)
        // app.start()
        println("Configuration loaded successfully")
        VerifyInstall.test((provider, tracing, embeddings))

      case Left(error) =>
        Console.err.println(s"Failed to load configuration: $error")
        System.exit(1)
    }
  }
}
