/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;

public class IOUtil {
    private static final Path tmpdir = Paths.get(System.getProperty("java.io.tmpdir"), new String[0]);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    public static void copyCompletely(InputStream input, OutputStream output) throws IOException {
        try {
            if (!(output instanceof FileOutputStream) || !(input instanceof FileInputStream)) ** GOTO lbl-1000
            try {
                target = ((FileOutputStream)output).getChannel();
                source = ((FileInputStream)input).getChannel();
                source.transferTo(0L, 0x7FFFFFFFL, target);
                source.close();
                target.close();
                return;
            }
            catch (Exception target) {
                buf = new byte[8192];
                while (true) {
                    if ((length = input.read(buf)) < 0) {
                        break;
                    }
                    output.write(buf, 0, length);
                }
            }
        }
        finally {
            try {
                input.close();
            }
            catch (IOException var4_9) {}
            try {
                output.close();
            }
            catch (IOException var4_10) {}
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void copyCompletely(Reader input, Writer output) throws IOException {
        try {
            int length;
            char[] buf = new char[8192];
            while ((length = input.read(buf)) >= 0) {
                output.write(buf, 0, length);
            }
        }
        finally {
            try {
                input.close();
            }
            catch (IOException iOException) {}
            try {
                output.close();
            }
            catch (IOException iOException) {}
        }
    }

    public static void copyCompletely(URI input, URI output) throws IOException {
        File out = new File(output);
        File dir = out.getParentFile();
        dir.mkdirs();
        try (InputStream in = IOUtil.urlToStream(input);
             OutputStream os = Files.newOutputStream(out.toPath(), new OpenOption[0]);){
            IOUtil.copyCompletely(in, os);
        }
        catch (IllegalArgumentException e) {
            throw new IOException("Cannot copy to " + output);
        }
    }

    private static InputStream urlToStream(URI input) throws IOException {
        try {
            File f = new File(input);
            if (f.exists()) {
                return Files.newInputStream(f.toPath(), new OpenOption[0]);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return input.toURL().openStream();
    }

    public static File createDir(File rootdir, String subdir) {
        boolean created;
        File newdir = subdir == null ? rootdir : new File(rootdir, subdir);
        boolean bl = created = newdir.exists() && newdir.isDirectory() || newdir.mkdirs();
        assert (created) : "Could not create " + newdir.getAbsolutePath();
        return newdir;
    }

    public static Path getTempDir() {
        return tmpdir;
    }
}

