package com.moengage.core.internal.data.device;

import com.moengage.core.internal.model.PushTokenType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24014a;

    static {
        int[] iArr = new int[PushTokenType.values().length];
        try {
            iArr[PushTokenType.FCM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PushTokenType.OEM_TOKEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f24014a = iArr;
    }
}
