package com.moengage.campaigns.core.internal.observers;

import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23887a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f23888c;

    static {
        int[] iArr = new int[AppState.values().length];
        try {
            iArr[AppState.ON_BACKGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppState.ON_FOREGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f23887a = iArr;
        int[] iArr2 = new int[SdkTrackingState.values().length];
        try {
            iArr2[SdkTrackingState.SDK_DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[SdkTrackingState.DATA_TRACKING_OPTED_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SdkTrackingState.SDK_DE_INITIALISED.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[UserState.values().length];
        try {
            iArr3[UserState.USER_UN_REGISTERED.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        f23888c = iArr3;
    }
}
