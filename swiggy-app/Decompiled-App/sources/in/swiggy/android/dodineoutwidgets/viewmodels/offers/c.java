package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46815a;

    static {
        int[] iArr = new int[OfferType.values().length];
        try {
            iArr[OfferType.TYPE_PILL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OfferType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f46815a = iArr;
    }
}
