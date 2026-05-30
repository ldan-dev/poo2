/*
 * Decompiled with CFR 0.152.
 */
package org.apache.commons.compress.archivers;

import java.util.Date;

public interface ArchiveEntry {
    public static final long SIZE_UNKNOWN = -1L;

    public Date getLastModifiedDate();

    public String getName();

    public long getSize();

    public boolean isDirectory();
}

