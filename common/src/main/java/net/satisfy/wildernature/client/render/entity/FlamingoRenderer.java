package net.satisfy.wildernature.client.render.entity;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.satisfy.wildernature.WilderNature;
import net.satisfy.wildernature.client.model.entity.FlamingoModel;
import net.satisfy.wildernature.core.entity.FlamingoEntity;
import net.satisfy.wildernature.core.entity.FlamingoEntity.Variant;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Map;

@Environment(value = EnvType.CLIENT)
public class FlamingoRenderer extends MobRenderer<FlamingoEntity, FlamingoModel<FlamingoEntity>> {
    private static final Map<Variant, ResourceLocation> TEXTURE_BY_TYPE = Util.make(
            Maps.newHashMap(),
            hashMap -> {
                for (Variant variant : Variant.values()) {
                    hashMap.put(
                            variant,
                            WilderNature.identifier(String.format(Locale.ROOT, "textures/entity/flamingo_%s.png", variant.getName()))
                    );
                }
            }
    );

    public FlamingoRenderer(EntityRendererProvider.Context context) {
        super(context, new FlamingoModel<>(context.bakeLayer(FlamingoModel.LAYER_LOCATION)), 0.7f);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(FlamingoEntity entity) {
        return TEXTURE_BY_TYPE.get(entity.getVariant());
    }

    @Override
    public void render(FlamingoEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if (pEntity.isBaby()) {
            pMatrixStack.scale(0.4f, 0.4f, 0.4f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}
