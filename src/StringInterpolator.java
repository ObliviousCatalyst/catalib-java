// StringInterpolator.java v1.0.0
// from catalib v1.0.0

import java.lang.reflect.Field;
import java.util.Objects;

public class StringInterpolator {
	Object reflector;
	public StringInterpolator (Object ref) {
		reflector = ref;
	}

	public String process (String format) {
		Class klass = reflector.getClass();
		StringBuilder out = new StringBuilder();
		for (int pt = 0; pt < format.length(); pt++) {
			// System.out.println(pt);
			// System.out.println(format.charAt(pt));
			if (format.charAt(pt) == '\\') {
				pt++;
				out.append(format.charAt(pt));
				continue;
			}
			if (format.charAt(pt) == '$') {
				pt++;
				StringBuilder sb = new StringBuilder();
				while (pt < format.length() && !isEscape(format.charAt(pt))) {
					sb.append(format.charAt(pt));
					pt++;
				}
				pt--;
				String fieldName = sb.toString();
				Field field = null;
				Object actual = new Object(); 
				try {
					field = klass.getDeclaredField(fieldName);
				} catch (NoSuchFieldException err) {
					System.err.println(err);
				}
				if (field != null) {
					field.setAccessible(true);
					try {
					actual = field.get(reflector);
					} catch (IllegalAccessException err) {
						System.err.println(err);
					}
				}
				out.append(Objects.toString(actual));
				continue;
			}
			out.append(format.charAt(pt));
		}
		return out.toString();
	}

	private static final char[] specialChars = {' ', '\n', '\t', '$', '\\'};

	static boolean isEscape (char c) {
		for (int pt = 0; pt < specialChars.length; pt++) {
			if (specialChars[pt] == c) {
				return true;
			}
		}
		return false;
	}
}