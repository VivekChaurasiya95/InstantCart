package com.moengage.core.internal.state;

import com.moengage.core.internal.model.initialisation.OperationBlocker;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24564a;

    static {
        int[] iArr = new int[OperationBlocker.values().length];
        try {
            iArr[OperationBlocker.ACCOUNT_SUSPENDED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OperationBlocker.SDK_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OperationBlocker.USER_STATE_CONTEXT_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f24564a = iArr;
    }
}
