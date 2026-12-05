package com.mixpanel.android.util;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteService$ServiceUnavailableException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23834a;

    public RemoteService$ServiceUnavailableException(String str, String str2) {
        int i2;
        super(str);
        try {
            i2 = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            i2 = 0;
        }
        this.f23834a = i2;
    }
}
