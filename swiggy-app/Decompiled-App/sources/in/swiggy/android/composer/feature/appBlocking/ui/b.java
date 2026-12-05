package in.swiggy.android.composer.feature.appBlocking.ui;

import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37808a;

    static {
        int[] iArr = new int[ClonedAppScreenState.values().length];
        try {
            iArr[ClonedAppScreenState.SCREEN_LANDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ClonedAppScreenState.SCREEN_SUBMIT_RESPONSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ClonedAppScreenState.SCREEN_RESPONSE_SUBMITTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ClonedAppScreenState.SCREEN_RESPONSE_REJECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ClonedAppScreenState.SCREEN_RESPONSE_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f37808a = iArr;
    }
}
