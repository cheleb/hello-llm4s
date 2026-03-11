import org.llm4s.config.Llm4sConfig
import org.llm4s.llmconnect.LLMConnect
import org.llm4s.llmconnect.model.UserMessage
import org.llm4s.llmconnect.model.Conversation
import org.llm4s.llmconnect.config.ProviderConfig
import org.llm4s.llmconnect.config.TracingSettings
import org.llm4s.llmconnect.config.EmbeddingProviderConfig

@main
def main =
  // Load configuration at the application boundary
  ConfigurationLoader.load()

  // Verify installation by making a test API call
object VerifyInstall {

  def test(
      conf: (ProviderConfig, TracingSettings, (String, EmbeddingProviderConfig))
  ) =
    println("Testing LLM4S installation...")

    val result = for {
      providerConfig <- Llm4sConfig.provider()
      client <- LLMConnect.getClient(providerConfig)
      response <- client.complete(
        conversation = Conversation(List(UserMessage("What is Scala?")))
      )
    } yield response

    result match {
      case Right(completion) =>
        println("✅ Success!")
        println(s"Response: ${completion.content}")
      case Left(error) =>
        println("❌ Error:")
        println(error)
    }
}
