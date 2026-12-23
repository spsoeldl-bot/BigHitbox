package bighitbox.mixin;

import bighitbox.client.BigHitboxClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "getTargetingMargin", at = @At("RETURN"), cancellable = true)
    private void bighitbox$expandTarget(CallbackInfoReturnable<Float> cir) {
        if (!BigHitboxClient.enabled) return;

        Entity entity = (Entity)(Object)this;

        if (entity instanceof LivingEntity) {
            cir.setReturnValue(5.0F);
        }
    }
}
