package in.swiggy.address.formV2.statemanagers;

import in.swiggy.android.addresskit.models.AddressTag;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28056a;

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
        f28056a = iArr;
    }
}
