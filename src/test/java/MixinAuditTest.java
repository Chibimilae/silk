import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.Test;
import org.spongepowered.asm.mixin.MixinEnvironment;

/** Loads every class that a mixin targets, so a hook that no longer matches fails here. */
public class MixinAuditTest {
    @Test
    void allMixinsApply() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        MixinEnvironment.getCurrentEnvironment().audit();
    }
}
