package in.swiggy.android.widget.griddishfirst;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73059a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED_V2.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f73059a = iArr;
    }
}
