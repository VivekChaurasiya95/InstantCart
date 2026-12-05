package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72890a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f72891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f72892d;

    static {
        int[] iArr = new int[DimensionReference.values().length];
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f72890a = iArr;
        int[] iArr2 = new int[DimensionType.values().length];
        try {
            iArr2[DimensionType.TYPE_ABSOLUTE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[DimensionType.TYPE_RELATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[HeaderTypeV2.values().length];
        try {
            iArr3[HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        f72891c = iArr3;
        int[] iArr4 = new int[OfferType.values().length];
        try {
            iArr4[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        f72892d = iArr4;
    }
}
