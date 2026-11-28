/*
 * Medium: Validate three-part version tags with an optional v prefix and
 * prerelease label. Reject numeric components with leading zeroes.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class VersionTagValidator {
    private static final String NUMBER = "(0|[1-9]\\d*)";
    private static final Pattern TAG = Pattern.compile(
            "v?" + NUMBER + "\\." + NUMBER + "\\." + NUMBER
                    + "(?:-[A-Za-z0-9]+(?:[.-][A-Za-z0-9]+)*)?");

    static boolean valid(String tag) {
        // matches() anchors validation to the whole tag.
        return TAG.matcher(tag).matches();
    }

    public static void main(String[] args) {
        assert valid("v2.10.0-rc.1");
        assert valid("0.0.0");
        assert !valid("v02.10.0") && !valid("1.2.3-");
        System.out.println(valid("v2.10.0-rc.1"));
    }
}
