package dev.polarclient.impl.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Draws the Supra mark only beside the local player's name on this client. */
@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
	@Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
	private void supra$localMark(PlayerInfo info, CallbackInfoReturnable<Component> cir) {
		Component name = cir.getReturnValue();
		if (name == null || info.getProfile() == null) return;
		var self = Minecraft.getInstance().player;
		if (self == null || !self.getUUID().equals(info.getProfile().id())) return;
		cir.setReturnValue(Component.literal("◈ ").withStyle(ChatFormatting.WHITE).append(name));
	}
}
