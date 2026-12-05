package in.swiggy.android.widgetitem.dishfirst.analytics;

import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79432a;

    static {
        int[] iArr = new int[WidgetType.values().length];
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_TOING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f79432a = iArr;
    }
}
