package in.swiggy.android.widget.primary.filters.compose.factory;

import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterFacetBehavior;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76308a;

    static {
        int[] iArr = new int[PrimaryFilterFacetBehavior.values().length];
        try {
            iArr[PrimaryFilterFacetBehavior.Filter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PrimaryFilterFacetBehavior.HalfCard.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PrimaryFilterFacetBehavior.NewPage.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f76308a = iArr;
    }
}
