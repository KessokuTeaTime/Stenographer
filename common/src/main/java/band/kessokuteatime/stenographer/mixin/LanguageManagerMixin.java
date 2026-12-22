package band.kessokuteatime.stenographer.mixin;

import band.kessokuteatime.stenographer.Stenographer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.server.packs.resources.ResourceManager;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Locale;
import java.util.Map;

@Mixin(LanguageManager.class)
public abstract class LanguageManagerMixin {
	@Shadow
	private Map<String, LanguageInfo> languages;

	@Shadow
	private String currentCode;

	@Inject(
		method = "onResourceManagerReload",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/client/resources/language/LanguageManager;languages:Ljava/util/Map;",
			opcode = Opcodes.PUTFIELD,
			shift = At.Shift.AFTER
		)
	)
	private void stenographer$selectSystemLocale(ResourceManager resourceManager, CallbackInfo ci) {
		if (!Stenographer.consumeSystemLocaleSelection()) {
			return;
		}

		Locale locale = Locale.getDefault();
		String languageCode = Stenographer.resolveLanguageCode(locale, languages.keySet());
		if (Stenographer.DEFAULT_LANGUAGE.equals(languageCode)) {
			return;
		}

		Stenographer.LOGGER.info("Selecting language {} for system locale {}", languageCode, locale);
		currentCode = languageCode;
		Minecraft minecraft = Minecraft.getInstance();
		minecraft.options.languageCode = languageCode;
		minecraft.options.save();
	}
}
