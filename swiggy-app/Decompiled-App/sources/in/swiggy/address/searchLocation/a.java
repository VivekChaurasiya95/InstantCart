package in.swiggy.address.searchLocation;

import in.swiggy.address.searchLocation.sources.common.AddressType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28471a;

    static {
        int[] iArr = new int[AddressType.values().length];
        try {
            iArr[AddressType.SAVED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressType.SAVED_SEARCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f28471a = iArr;
    }
}
