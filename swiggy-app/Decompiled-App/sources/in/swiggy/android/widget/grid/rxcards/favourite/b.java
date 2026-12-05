package in.swiggy.android.widget.grid.rxcards.favourite;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72958a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_SWIGGY_ONE_BRANDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_FAVOURITES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_TRENDING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_POPULAR_BRANDS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_POPULAR_BRANDS_TOING.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f72958a = iArr;
    }
}
