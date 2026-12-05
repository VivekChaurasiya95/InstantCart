package com.amazonaws.waf.mobilesdk.d;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class SDKError extends RuntimeException {
    private static int e1 = 1;
    private static int findFromException;
    public static int valueOf;
    public static int values;
    private com.amazonaws.waf.mobilesdk.publicmodel.SDKError SDKError;

    public SDKError(com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKError) {
        super(sDKError.getValue());
        this.SDKError = sDKError;
    }

    public static int SDKError() {
        int i2 = values;
        int i3 = i2 % 7021831;
        values = i2 + 1;
        if (i3 != 0) {
            return valueOf;
        }
        int iMyPid = Process.myPid();
        valueOf = iMyPid;
        return iMyPid;
    }

    public final com.amazonaws.waf.mobilesdk.publicmodel.SDKError values() {
        int i2 = e1;
        int i3 = ((i2 | 57) << 1) - (i2 ^ 57);
        int i4 = i3 % 128;
        findFromException = i4;
        int i5 = i3 % 2;
        com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKError = this.SDKError;
        if (i5 != 0) {
            throw null;
        }
        e1 = (i4 + 57) % 128;
        return sDKError;
    }

    public SDKError(com.amazonaws.waf.mobilesdk.publicmodel.SDKError sDKError, Throwable th) {
        super(sDKError.getValue(), th);
        this.SDKError = sDKError;
    }
}
