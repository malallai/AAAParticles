package mod.chloeprime.aaaparticles.client.render.fabric;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;

@SuppressWarnings("unused")
public class ItemTransformHooksImpl {
    public static void applyItemTransform(PoseStack poseStack, ItemStackRenderState model, ItemDisplayContext context, boolean applyLeftHandTransform) {
        model.transform().apply(applyLeftHandTransform, poseStack);
    }
}
