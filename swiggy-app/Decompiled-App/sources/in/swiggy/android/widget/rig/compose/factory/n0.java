package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77554a;

    static {
        int[] iArr = new int[OfferType.values().length];
        try {
            iArr[OfferType.POCKET_HERO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OfferType.CRAZY_DEAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OfferType.EO_OFFER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[OfferType.INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f77554a = iArr;
    }
}
