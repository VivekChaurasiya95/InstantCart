package in.swiggy.android.addresskit.utils;

import in.swiggy.android.swiggylynx.model.address.edit.AddressFormComponent;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29947a;

    static {
        int[] iArr = new int[AddressFormComponent.values().length];
        try {
            iArr[AddressFormComponent.RECEIVER_DETAILS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressFormComponent.LOCATION_DETAILS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddressFormComponent.BUILDING_PHOTO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AddressFormComponent.DELIVERY_INSTRUCTIONS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f29947a = iArr;
    }
}
