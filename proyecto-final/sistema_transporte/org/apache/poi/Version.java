/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi;

public class Version {
    private static final String VERSION_STRING = "5.2.5";

    public static String getVersion() {
        return VERSION_STRING;
    }

    public static String getProduct() {
        return "POI";
    }

    public static String getImplementationLanguage() {
        return "Java";
    }

    public static void main(String[] args) {
        System.out.println("Apache " + Version.getProduct() + " " + Version.getVersion());
    }
}

