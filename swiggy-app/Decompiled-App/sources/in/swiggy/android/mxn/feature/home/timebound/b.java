package in.swiggy.android.mxn.feature.home.timebound;

import in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.OfferBannerType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59053a;

    static {
        int[] iArr = new int[OfferBannerType.values().length];
        try {
            iArr[OfferBannerType.OFFER_BANNER_TYPE_SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OfferBannerType.OFFER_BANNER_TYPE_BIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f59053a = iArr;
    }
}
