package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Status;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47525a;

    static {
        int[] iArr = new int[Status.values().length];
        try {
            iArr[Status.STATUS_REDEEMED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Status.STATUS_EXPIRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Status.STATUS_OOS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f47525a = iArr;
    }
}
