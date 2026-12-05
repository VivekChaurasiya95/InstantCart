package com.moengage.pushbase.internal.observers;

import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.state.SdkTrackingState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24706a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AppState.values().length];
        try {
            iArr[AppState.ON_FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24706a = iArr;
        int[] iArr2 = new int[SdkTrackingState.values().length];
        try {
            iArr2[SdkTrackingState.SDK_DE_INITIALISED.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}
