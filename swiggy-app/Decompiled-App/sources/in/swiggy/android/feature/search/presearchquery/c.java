package in.swiggy.android.feature.search.presearchquery;

import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50473a;

    static {
        int[] iArr = new int[PreSearchQueryWidgetType.values().length];
        try {
            iArr[PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f50473a = iArr;
    }
}
