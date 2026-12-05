package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74165a;

    static {
        int[] iArr = new int[ListingVariantDisplayStyle.values().length];
        try {
            iArr[ListingVariantDisplayStyle.DISPLAY_STYLE_WITH_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ListingVariantDisplayStyle.DISPLAY_STYLE_SWATCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74165a = iArr;
    }
}
