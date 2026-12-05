package com.moengage.sdk.debugger;

import com.moengage.sdk.debugger.internal.model.DebuggerStatus;
import com.moengage.sdk.debugger.internal.model.MessageType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24860a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DebuggerStatus.values().length];
        try {
            iArr[DebuggerStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DebuggerStatus.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24860a = iArr;
        int[] iArr2 = new int[MessageType.values().length];
        try {
            iArr2[MessageType.TOAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[MessageType.EMBEDDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
