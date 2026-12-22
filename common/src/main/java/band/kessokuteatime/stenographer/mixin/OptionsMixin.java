package band.kessokuteatime.stenographer.mixin;

import band.kessokuteatime.stenographer.Stenographer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.File;

@Mixin(Options.class)
public abstract class OptionsMixin {
	@Unique
	private boolean stenographer$missingLanguage;

	// Launchers can pre-create options.txt with only window or accessibility settings.
	@Inject(method = "dataFix", at = @At("HEAD"))
	private void stenographer$readLanguage(CompoundTag options, CallbackInfoReturnable<CompoundTag> ci) {
		stenographer$missingLanguage = !options.contains("lang");
	}
	@Inject(method = "<init>", at = @At("TAIL"))
	private void stenographer$recordConfigurationState(Minecraft client, File gameDirectory, CallbackInfo ci) {
		Stenographer.setSystemLocaleSelectionPending(
				stenographer$missingLanguage || !new File(gameDirectory, "options.txt").exists()
		);
	}
}
