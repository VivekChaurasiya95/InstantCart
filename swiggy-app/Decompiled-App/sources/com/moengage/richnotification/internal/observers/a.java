package com.moengage.richnotification.internal.observers;

import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24847a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[UserState.values().length];
        try {
            iArr[UserState.LOGOUT_STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f24847a = iArr;
        int[] iArr2 = new int[SdkTrackingState.values().length];
        try {
            iArr2[SdkTrackingState.SDK_DE_INITIALISED.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}
