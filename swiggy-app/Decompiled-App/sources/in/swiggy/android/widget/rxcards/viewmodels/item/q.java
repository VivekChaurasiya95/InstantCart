package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77973a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_SWIGGY_ONE_BRANDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_ALL_GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_BYO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_BYO_FAVOURITES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f77973a = iArr;
    }
}
