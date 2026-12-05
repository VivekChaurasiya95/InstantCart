package com.amazonaws.waf.mobilesdk.publicmodel;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WAFToken {
    public static int e1;
    public static int findFromException;
    private String token;

    public WAFToken() {
        this.token = "";
    }

    public static int e1() {
        int i2 = findFromException;
        int i3 = i2 % 9826451;
        findFromException = i2 + 1;
        if (i3 != 0) {
            return e1;
        }
        int iNextInt = new Random().nextInt(396622635);
        e1 = iNextInt;
        return iNextInt;
    }

    public String getValue() {
        return this.token;
    }

    public boolean isTokenNullOrEmpty() {
        String str = this.token;
        return str == null || str.isEmpty();
    }

    public WAFToken(String str) {
        this.token = str;
    }
}
