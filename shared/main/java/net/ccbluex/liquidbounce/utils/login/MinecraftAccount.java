/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.login;

public final class MinecraftAccount {
    public final String username;
    public String password;
    public String inGameName;

    public MinecraftAccount(String string) {
        this.username = string;
    }

    public MinecraftAccount(String string, String string2) {
        this.username = string;
        this.password = string2;
    }

    public MinecraftAccount(String string, String string2, String string3) {
        this.username = string;
        this.password = string2;
        this.inGameName = string3;
    }

    public boolean isCracked() {
        boolean bl;
        if (this.password == null || this.password.isEmpty()) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public String getName() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getAccountName() {
        return this.inGameName;
    }

    public void setAccountName(String string) {
        this.inGameName = string;
    }
}

