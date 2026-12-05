package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74267a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f74268c;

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
        f74267a = iArr;
        int[] iArr2 = new int[WidgetVariant.values().length];
        try {
            iArr2[WidgetVariant.VARIANT_INSTAMART_SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[WidgetVariant.VARIANT_SPLIT_CARD_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[VegClassifier.values().length];
        try {
            iArr3[VegClassifier.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[VegClassifier.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[VegClassifier.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        f74268c = iArr3;
    }
}
