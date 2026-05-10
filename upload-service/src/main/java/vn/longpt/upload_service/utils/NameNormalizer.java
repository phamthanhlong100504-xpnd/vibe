package vn.longpt.upload_service.utils;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public class NameNormalizer {

	private static final Pattern WHITESPACE = Pattern.compile("\\s+");

	private NameNormalizer() {
	}

	/**
	 * Normalizes input for name spell-check:
	 * lowercase + trim + collapse whitespace + remove Vietnamese accents.
	 */
	public static String normalizeForSearch(String input) {
		if (input == null) {
			return "";
		}

		var s = input.trim().toLowerCase(Locale.ROOT);
		s = WHITESPACE.matcher(s).replaceAll(" ");
		// Strip combining marks after NFD to remove accents.
		s = Normalizer.normalize(s, Normalizer.Form.NFD)
				.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
		// Handle Vietnamese-specific letter.
		s = s.replace('đ', 'd');
		return s;
	}
}
