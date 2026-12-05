package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.OfferCalloutType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74246a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OfferCalloutType.values().length];
        try {
            iArr[OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f74246a = iArr;
        int[] iArr2 = new int[ListingVariantDisplayStyle.values().length];
        try {
            iArr2[ListingVariantDisplayStyle.DISPLAY_STYLE_WITH_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[ListingVariantDisplayStyle.DISPLAY_STYLE_SWATCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}
