package dev.kpaths.editor

import dev.knapshots.testing.editor.assertEditor
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test

/** Verifies generated paths and diagnostics in an imported consumer project. */
@Tag("ide-integration")
class KPathsEditorTest {
  @Test fun `generated paths resolve in an imported project`() {
    assertEditor(
      source = """
        import dev.kpaths.annotations.Pathable
        @Pathable data class Person(var name: String)
        @Pathable sealed interface Event { data class Message(val text: String) : Event }
        val namePath = Person.Paths.name
        val messagePath = Event.Paths.Message.text
        val invalid: Int = "wrong"
      """,
    ) {
      diagnostics { error("Int") }
      reference("Person.Paths.name").resolves()
      reference("Event.Paths.Message.text").resolves()
    }
  }
}
