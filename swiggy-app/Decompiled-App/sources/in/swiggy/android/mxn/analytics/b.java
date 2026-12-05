package in.swiggy.android.mxn.analytics;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58277a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_BYO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_BYO_FAVOURITES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_ALL_GOURMET.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_RECOMMENDED_CARTS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f58277a = iArr;
    }
}
