package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69909a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DimensionReference.values().length];
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f69909a = iArr;
        int[] iArr2 = new int[DimensionType.values().length];
        try {
            iArr2[DimensionType.TYPE_RELATIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[DimensionType.TYPE_ABSOLUTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}
