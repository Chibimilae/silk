package net.silkmc.silk.commands.mixin;

import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.commands.CommandBox;
import net.minecraft.server.permissions.PermissionSetSupplier;
import net.silkmc.silk.commands.internal.SilkRequirement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(CommandBox.class)
public class MixinCommandBox {

    @SuppressWarnings("unchecked")
    @Inject(method = "canNodeRun", at = @At(value = "INVOKE", target = "Ljava/lang/UnsupportedOperationException;<init>(Ljava/lang/String;)V"), cancellable = true)
    private static void silk$runRequirement(CommandNode<? extends PermissionSetSupplier> node, PermissionSetSupplier context, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) node.getRequirement() instanceof SilkRequirement<?> requirement) {
            cir.setReturnValue(((SilkRequirement<PermissionSetSupplier>) requirement).test(context));
        }
    }

    @SuppressWarnings("unchecked")
    @Inject(method = "convertNodePermissionCheck", at = @At(value = "INVOKE", target = "Ljava/lang/UnsupportedOperationException;<init>(Ljava/lang/String;)V"), cancellable = true)
    private static void silk$acceptRequirement(Predicate<? extends PermissionSetSupplier> original, CallbackInfoReturnable<Predicate<PermissionSetSupplier>> cir) {
        if ((Object) original instanceof SilkRequirement<?> requirement) {
            cir.setReturnValue((SilkRequirement<PermissionSetSupplier>) requirement);
        }
    }
}
