package in.swiggy.android.composer.feature.appBlocking.ui;

import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37810a;

    static {
        int[] iArr = new int[ClonedAppScreenState.values().length];
        try {
            iArr[ClonedAppScreenState.SCREEN_RESPONSE_SUBMITTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ClonedAppScreenState.SCREEN_RESPONSE_REJECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f37810a = iArr;
    }
}
