package band.kessokuteatime.stenographer.mixin;

import band.kessokuteatime.stenographer.Stenographer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.util.Locale;

@Mixin(Options.class)
public abstract class OptionsMixin {
	@Shadow
	public String languageCode;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void stenographer$selectLocale(Minecraft client, File optionsFile, CallbackInfo ci) {
		if (!Stenographer.DEFAULT_LANGUAGE.equals(languageCode)) {
			return;
		}

		Locale locale = Locale.getDefault();
		String resolvedLanguage = Stenographer.resolveLanguageCode(locale);
		if (!Stenographer.DEFAULT_LANGUAGE.equals(resolvedLanguage)) {
			Stenographer.LOGGER.info("Switching language to {} for locale {}", resolvedLanguage, locale);
			languageCode = resolvedLanguage;
		}
	}
}
