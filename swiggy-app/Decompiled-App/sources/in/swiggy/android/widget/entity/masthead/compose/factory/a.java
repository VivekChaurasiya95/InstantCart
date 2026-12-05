package in.swiggy.android.widget.entity.masthead.compose.factory;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShapeEnum;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71277a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ShapeEnum.values().length];
        try {
            iArr[ShapeEnum.SHAPE_CIRCLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShapeEnum.SHAPE_HEXAGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f71277a = iArr;
        int[] iArr2 = new int[DimensionReference.values().length];
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
