package in.swiggy.address.formV2.ui;

import in.swiggy.android.addresskit.models.AddressFormFocusField;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28257a;

    static {
        int[] iArr = new int[AddressFormFocusField.values().length];
        try {
            iArr[AddressFormFocusField.RECEIVER_DETAILS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressFormFocusField.LOCATION_DETAILS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddressFormFocusField.ADDRESS_LINE_1.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AddressFormFocusField.BUILDING_PHOTO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AddressFormFocusField.DELIVERY_INSTRUCTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f28257a = iArr;
    }
}
