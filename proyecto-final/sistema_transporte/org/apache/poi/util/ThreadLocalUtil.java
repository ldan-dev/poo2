/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.util.ArrayList;
import java.util.List;
import org.apache.poi.util.Internal;

public class ThreadLocalUtil {
    private static final List<Runnable> registeredCleaners = new ArrayList<Runnable>();

    private ThreadLocalUtil() {
    }

    public static void clearAllThreadLocals() {
        registeredCleaners.forEach(Runnable::run);
    }

    @Internal
    public static void registerCleaner(Runnable cleaner) {
        registeredCleaners.add(cleaner);
    }
}

