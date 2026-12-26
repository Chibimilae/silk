import net.minecraft.SharedConstants
import net.minecraft.commands.Commands
import net.minecraft.server.Bootstrap
import net.minecraft.world.item.ItemStack
import net.silkmc.silk.commands.command
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

/** Builds Minecraft's real command tree with Silk commands in it. */
class CommandSmokeTest {
    @Test
    fun silkCommandsRegister() {
        SharedConstants.tryDetectVersion()
        Bootstrap.bootStrap()

        command("silksmoke") {
            requiresPermissionLevel(2)
            requires { true }
            argument<String>("word") {
                suggestList { listOf("a", "b") }
                runs { }
            }
            literal("number") {
                argument<Int>("value") { runs { } }
            }
        }

        val commands = Commands.createVanilla(Commands.CommandSelection.ALL, Commands.createValidationContext())
        assertNotNull(commands.suggestionBox())
    }
}
