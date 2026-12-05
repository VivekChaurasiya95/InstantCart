package com.moengage.pushamp.internal.observers;

import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24645a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f24646c;

    static {
        int[] iArr = new int[AppState.values().length];
        try {
            iArr[AppState.ON_FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24645a = iArr;
        int[] iArr2 = new int[UserState.values().length];
        try {
            iArr2[UserState.LOGOUT_STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
        int[] iArr3 = new int[SdkTrackingState.values().length];
        try {
            iArr3[SdkTrackingState.SDK_DE_INITIALISED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        f24646c = iArr3;
    }
}
