package band.kessokuteatime.stenographer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;
import java.util.Set;

public final class Stenographer {
	public static final String ID = "stenographer";
	public static final String DEFAULT_LANGUAGE = "en_us";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);
	private static volatile boolean systemLocaleSelectionPending;

	private Stenographer() {
	}

	public static void setSystemLocaleSelectionPending(boolean pending) {
		systemLocaleSelectionPending = pending;
	}

	public static boolean consumeSystemLocaleSelection() {
		boolean pending = systemLocaleSelectionPending;
		systemLocaleSelectionPending = false;
		return pending;
	}

	public static String resolveLanguageCode(Locale locale, Set<String> availableLanguages) {
		String language = locale.getLanguage().toLowerCase(Locale.ROOT);
		String country = locale.getCountry().toLowerCase(Locale.ROOT);

		if (language.isEmpty()) {
			return DEFAULT_LANGUAGE;
		}
		if (country.isEmpty()) {
			return DEFAULT_LANGUAGE;
		}

		if (language.equals("en")) {
			language = switch (country) {
				case "cn", "tw" -> "zh";
				case "fr" -> "fr";
				case "de" -> "de";
				case "it" -> "it";
				case "jp" -> "ja";
				case "kr" -> "ko";
				default -> language;
			};
		}

		String languageCode = language + "_" + country;
		return availableLanguages.contains(languageCode) ? languageCode : DEFAULT_LANGUAGE;
	}
}
