package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42187a;

    static {
        int[] iArr = new int[AppUpdatePopupState.values().length];
        try {
            iArr[AppUpdatePopupState.VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppUpdatePopupState.DISMISSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42187a = iArr;
    }
}
