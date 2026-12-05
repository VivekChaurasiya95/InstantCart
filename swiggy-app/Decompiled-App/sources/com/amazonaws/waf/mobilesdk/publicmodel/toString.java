package com.amazonaws.waf.mobilesdk.publicmodel;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public class toString {
    public static int e1;
    public static int values;
    isTokenNullOrEmpty.findFromException SDKError;
    isTokenNullOrEmpty.SDKError findFromException;
    double valueOf;

    public toString(isTokenNullOrEmpty.findFromException findfromexception, double d2, isTokenNullOrEmpty.SDKError sDKError) {
        this.SDKError = findfromexception;
        this.valueOf = d2;
        this.findFromException = sDKError;
    }

    public static int findFromException() {
        int i2 = e1;
        int i3 = i2 % 7107508;
        e1 = i2 + 1;
        if (i3 != 0) {
            return values;
        }
        int iMyUid = Process.myUid();
        values = iMyUid;
        return iMyUid;
    }

    public toString() {
    }
}
