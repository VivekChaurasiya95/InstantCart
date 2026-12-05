package in.swiggy.android.widget.restaurant.commons;

import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77206a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OfferType.values().length];
        try {
            iArr[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f77206a = iArr;
        int[] iArr2 = new int[SRPOfferVariantType.values().length];
        try {
            iArr2[SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_V2.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_V3.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}
