/*
 * Decompiled with CFR 0.152.
 */
package net.mcleaks;

public class RedeemResponse {
    public final String username;
    public final String token;

    public RedeemResponse(String string, String string2) {
        this.username = string;
        this.token = string2;
    }

    public String getUsername() {
        return this.username;
    }

    public String getToken() {
        return this.token;
    }
}

