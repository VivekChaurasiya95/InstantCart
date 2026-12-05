package in.swiggy.android.categoryTab;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31061a;

    static {
        int[] iArr = new int[DimensionType.values().length];
        try {
            iArr[DimensionType.TYPE_RELATIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DimensionType.TYPE_ABSOLUTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31061a = iArr;
    }
}
