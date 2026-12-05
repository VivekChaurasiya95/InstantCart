package in.swiggy.address.formV2.statemanagers;

import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.addresskit.models.POIType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28018a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AddressTag.values().length];
        try {
            iArr[AddressTag.HOUSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressTag.OFFICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddressTag.OTHER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28018a = iArr;
        int[] iArr2 = new int[POIType.values().length];
        try {
            iArr2[POIType.HOME.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[POIType.OFFICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[POIType.OTHER.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
