package in.swiggy.dls.componentkit.overlay.v2;

import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81495a;

    static {
        int[] iArr = new int[OfferType.values().length];
        try {
            iArr[OfferType.CRAZY_DEAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OfferType.EO_OFFER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f81495a = iArr;
    }
}
