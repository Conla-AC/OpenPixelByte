/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.file;

import java.io.File;
import java.io.IOException;

public abstract class FileConfig {
    public final File file;

    public FileConfig(File file) {
        this.file = file;
    }

    public abstract void loadConfig() throws IOException;

    public abstract void saveConfig() throws IOException;

    public void createConfig() throws IOException {
        this.file.createNewFile();
    }

    public boolean hasConfig() {
        return this.file.exists();
    }

    public File getFile() {
        return this.file;
    }
}

