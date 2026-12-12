package fr.madu59.irisextra.mixin.compat.iris.shadowcaching;

import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.shadowcaching.ShadowCacheAccess;
import net.irisshaders.iris.mixin.LevelRendererAccessor;
import net.irisshaders.iris.shadows.ShadowRenderTargets;
import net.irisshaders.iris.shadows.ShadowRenderer;
import net.irisshaders.iris.uniforms.CameraUniforms;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ShadowRenderer.class, remap = false)
public abstract class ShadowRendererMixin implements ShadowCacheAccess {
    @Shadow
    @Final
    private float intervalSize;

    @Shadow
    @Final
    private ShadowRenderTargets targets;

    @Shadow
    private static float getShadowAngle() { throw new AssertionError(); }

    @Unique
    private int cache$frames = Integer.MAX_VALUE;

    @Unique
    private float cache$angle, cache$bx, cache$by, cache$bz;

    @Unique
    private boolean cache$update = true;

    @Override
    public boolean cache$shouldUpdate() {
        Vector3d cam = CameraUniforms.getUnshiftedCameraPosition();
        float bx = 0;
        float by = 0;
        float bz = 0;
        if (this.intervalSize != 0.0f) {
            bx = (float) cam.x - ((float) cam.x % this.intervalSize);
            by = (float) cam.y - ((float) cam.y % this.intervalSize);
            bz = (float) cam.z - ((float) cam.z % this.intervalSize);
        }
        float angle = getShadowAngle();
        float dAngle = Math.abs(angle - cache$angle);

        boolean shoudUpdateShadow = this.intervalSize == 0.0f || cache$frames >= SettingsManager.SHADOW_CACHING_FRAMES.getValue() || bx != cache$bx || by != cache$by || bz != cache$bz || dAngle > 0.001f || this.targets.isFullClearRequired();

        if (shoudUpdateShadow) {
            cache$frames = 0;
            cache$angle = angle;
            cache$bx = bx;
            cache$by = by;
            cache$bz = bz;
        }
        else cache$frames++;

        cache$update = shoudUpdateShadow;

        return cache$update;
    }

    @Inject(method = "renderShadows", at = @At("HEAD"), cancellable = true)
    private void cache$skip(LevelRendererAccessor levelRenderer, Camera playerCamera, CameraRenderState renderState, CallbackInfo ci) {
        if (!cache$update) ci.cancel();
    }
}