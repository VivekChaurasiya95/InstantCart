package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68711a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_SWIGGY_ONE_BRANDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_ALL_GOURMET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f68711a = iArr;
    }
}
