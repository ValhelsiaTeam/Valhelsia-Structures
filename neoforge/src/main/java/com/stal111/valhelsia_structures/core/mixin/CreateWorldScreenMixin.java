package com.stal111.valhelsia_structures.core.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import com.stal111.valhelsia_structures.core.config.ClientConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.FocusableTextWidget;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

/**
 * @author Valhelsia Team
 */
@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldScreenMixin extends Screen {

    @Unique
    private static final Component VALHELSIA_FURNITURE_WARNING_1 = Component.translatable("gui.valhelsia_structures.furniture_warning_1").withStyle(ChatFormatting.RED);
    @Unique
    private static final Component VALHELSIA_FURNITURE_WARNING_2 = Component.translatable("gui.valhelsia_structures.furniture_warning_2").withStyle(ChatFormatting.RED);
    @Unique
    private static final Component VALHELSIA_FURNITURE_WARNING = ComponentUtils.formatList(List.of(VALHELSIA_FURNITURE_WARNING_1, VALHELSIA_FURNITURE_WARNING_2), Component.literal("\n"));
    @Unique
    private static final int VALHELSIA_WARNING_PADDING = 6;
    @Unique
    private static final int VALHELSIA_WARNING_SPACING = 6;

    protected CreateWorldScreenMixin(Component title) {
        super(title);
    }

    @WrapOperation(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/layouts/HeaderAndFooterLayout;addToFooter(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
            )
    )
    private <T extends LayoutElement> T valhelsia_addFurnitureWarningToFooter(HeaderAndFooterLayout instance, T child, Operation<T> original) {
        if (ValhelsiaStructures.isFurnitureInstalled() || !ClientConfig.FURNITURE_WARNING_ENABLED.get()) {
            return original.call(instance, child);
        }

        int textWidth = Math.max(this.font.width(VALHELSIA_FURNITURE_WARNING_1), this.font.width(VALHELSIA_FURNITURE_WARNING_2));
        int maxWidth = Math.min(textWidth + VALHELSIA_WARNING_PADDING * 2 + 2, this.width - 20);

        FocusableTextWidget warning = FocusableTextWidget.builder(VALHELSIA_FURNITURE_WARNING, this.font, VALHELSIA_WARNING_PADDING)
                .maxWidth(maxWidth)
                .build();

        LinearLayout footer = LinearLayout.vertical().spacing(VALHELSIA_WARNING_SPACING);
        footer.defaultCellSetting().alignHorizontallyCenter();
        footer.addChild(warning);
        footer.addChild(child);

        original.call(instance, footer);
        instance.setFooterHeight(HeaderAndFooterLayout.DEFAULT_HEADER_AND_FOOTER_HEIGHT + warning.getHeight() + VALHELSIA_WARNING_SPACING);

        return child;
    }
}
