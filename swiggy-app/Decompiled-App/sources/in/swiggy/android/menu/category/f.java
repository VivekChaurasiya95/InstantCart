package in.swiggy.android.menu.category;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55686a;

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
        f55686a = iArr;
    }
}
