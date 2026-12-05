package in.swiggy.android.widget.rxcards.kit.utils;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77947a;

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
        f77947a = iArr;
    }
}
