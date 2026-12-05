package in.swiggy.android.widget.presearchquery.compose.factory;

import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76194a;

    static {
        int[] iArr = new int[PreSearchQueryWidgetType.values().length];
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_FREQUENT_SEARCHES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES_V2.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_INVALID.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f76194a = iArr;
    }
}
