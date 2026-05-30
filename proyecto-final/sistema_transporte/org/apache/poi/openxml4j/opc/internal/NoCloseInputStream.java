/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc.internal;

import java.io.FilterInputStream;
import java.io.InputStream;
import org.apache.poi.util.Internal;

@Internal
final class NoCloseInputStream
extends FilterInputStream {
    NoCloseInputStream(InputStream stream) {
        super(stream);
    }

    @Override
    public void close() {
    }
}

