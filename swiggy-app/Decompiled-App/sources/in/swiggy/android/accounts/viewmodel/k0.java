package in.swiggy.android.accounts.viewmodel;

import in.swiggy.android.analytics_sdk.data.RefundsState;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29732a;

    static {
        int[] iArr = new int[RefundsState.values().length];
        try {
            iArr[RefundsState.PROCESSING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RefundsState.COMPLETED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RefundsState.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29732a = iArr;
    }
}
