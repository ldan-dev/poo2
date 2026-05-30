/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.util.Iterator;
import java.util.PrimitiveIterator;
import org.apache.poi.util.Internal;

@Internal
public class CodepointsUtil {
    public static Iterator<String> iteratorFor(String text) {
        return text.codePoints().mapToObj(codePoint -> new String(Character.toChars(codePoint))).iterator();
    }

    public static PrimitiveIterator.OfInt primitiveIterator(String text) {
        return text.codePoints().iterator();
    }
}

