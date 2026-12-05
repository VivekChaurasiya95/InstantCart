package in.swiggy.android.searchresults.analytics;

import in.swiggy.android.tejas.feature.listing.removefilter.model.RemoveFilterType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63946a;

    static {
        int[] iArr = new int[RemoveFilterType.values().length];
        try {
            iArr[RemoveFilterType.FILTER_TYPE_WIDGETIZATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f63946a = iArr;
    }
}
