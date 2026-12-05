package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59228a;
    public static final /* synthetic */ int[] b;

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
        f59228a = iArr;
        int[] iArr2 = new int[DimensionReference.values().length];
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}
