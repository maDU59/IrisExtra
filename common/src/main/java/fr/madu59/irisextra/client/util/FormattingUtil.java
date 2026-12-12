package fr.madu59.irisextra.client.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FormattingUtil {

    private static final Pattern SEMVER_PATTERN = Pattern.compile("(?<major>\\d+)\\.(?<minor>\\d+)(?:\\.(?<bugfix>\\d+))?.*");

    /**
     * Formats a version string into 122 format to follow Iris versioning format
     * @param version a version String
     * @return the formated version string
     */
    public static String formatVersionNumber(String version){

        Matcher matcher = SEMVER_PATTERN.matcher(version);
        if (!matcher.matches()) {
            return "-1";
        }

        String major = matcher.group("major");
        String minor = matcher.group("minor");
        String bugFix = matcher.group("bugfix");

        if (bugFix == null) {
            bugFix = "00";
        }

        if (major == null || minor == null) {
            return "-1";
        }

        minor = minor.length() == 1 ? "0" + minor : minor;
        bugFix = bugFix.length() == 1 ? "0" + bugFix : bugFix;

        return String.valueOf(Integer.parseInt(major + minor + bugFix));
    }
}