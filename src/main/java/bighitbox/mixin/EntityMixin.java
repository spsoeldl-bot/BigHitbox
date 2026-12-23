package bighitbox.mixin;

import bighitbox.client.BigHitboxClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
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

        Entity entity = (Entity)(Object)this;

        if (!(entity instanceof LivingEntity)) return;

        if (entity == MinecraftClient.getInstance().player) return;

        Box box = cir.getReturnValue();

        double x = (box.minX + box.maxX) / 2.0;
        double z = (box.minZ + box.maxZ) / 2.0;

        cir.setReturnValue(new Box(
            x - 5.0, box.minY, z - 5.0,
            x + 5.0, box.minY + 7.0, z + 5.0
        ));
    }
}
