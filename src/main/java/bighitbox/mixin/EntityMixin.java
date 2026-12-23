package bighitbox.mixin;

import bighitbox.client.BigHitboxClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void bighitbox$resize(CallbackInfoReturnable<Box> cir) {
        if (!BigHitboxClient.enabled) return;

        Box box = cir.getReturnValue();

        double centerX = (box.minX + box.maxX) / 2.0;
        double centerZ = (box.minZ + box.maxZ) / 2.0;

        cir.setReturnValue(new Box(
            centerX - 5.0,
            box.minY,
            centerZ - 5.0,
            centerX + 5.0,
            box.minY + 7.0,
            centerZ + 5.0
        ));
    }
}
