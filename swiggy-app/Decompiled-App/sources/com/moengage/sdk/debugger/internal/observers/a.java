package com.moengage.sdk.debugger.internal.observers;

import com.moengage.core.internal.notifier.state.SdkTrackingState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24873a;

    static {
        int[] iArr = new int[SdkTrackingState.values().length];
        try {
            iArr[SdkTrackingState.SDK_DE_INITIALISED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24873a = iArr;
    }
}
