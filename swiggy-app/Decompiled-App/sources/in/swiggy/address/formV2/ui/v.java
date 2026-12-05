package in.swiggy.address.formV2.ui;

import in.swiggy.address.formV2.data.PoiLabellingXpVariant;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28321a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PoiLabellingXpVariant.values().length];
        try {
            iArr[PoiLabellingXpVariant.CONTROL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PoiLabellingXpVariant.TEST_RECEIVER_LAST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PoiLabellingXpVariant.TEST_PHOTO_LAST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28321a = iArr;
        int[] iArr2 = new int[SlotType.values().length];
        try {
            iArr2[SlotType.RECEIVER_DETAILS.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SlotType.LOCATION_DETAILS.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[SlotType.BUILDING_PHOTO.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[SlotType.DELIVERY_INSTRUCTIONS.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[SlotType.PHOTOS_AND_INSTRUCTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}
