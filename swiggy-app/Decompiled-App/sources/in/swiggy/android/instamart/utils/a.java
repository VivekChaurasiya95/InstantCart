package in.swiggy.android.instamart.utils;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54185a;

    static {
        int[] iArr = new int[DimensionType.values().length];
        try {
            iArr[DimensionType.TYPE_ABSOLUTE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DimensionType.TYPE_RELATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f54185a = iArr;
    }
}
