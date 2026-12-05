package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74209a;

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
        f74209a = iArr;
    }
}
