package com.moengage.core.internal.logger;

import com.moengage.core.internal.model.logging.RemoteLogSource;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24193a;

    static {
        int[] iArr = new int[RemoteLogSource.values().length];
        try {
            iArr[RemoteLogSource.SDK_DEBUGGER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RemoteLogSource.REMOTE_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24193a = iArr;
    }
}
