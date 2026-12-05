package in.swiggy.android.imCart;

import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52454a;

    static {
        int[] iArr = new int[BxGyOfferStatus.values().length];
        try {
            iArr[BxGyOfferStatus.UNLOCKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BxGyOfferStatus.CLAIMED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f52454a = iArr;
    }
}
