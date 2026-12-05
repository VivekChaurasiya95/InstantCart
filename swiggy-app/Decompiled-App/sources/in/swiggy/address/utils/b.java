package in.swiggy.address.utils;

import in.swiggy.android.swiggylocation.base.AddressIconSize;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28927a;

    static {
        int[] iArr = new int[AddressIconSize.values().length];
        try {
            iArr[AddressIconSize.size12.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressIconSize.size16.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddressIconSize.size20.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AddressIconSize.size24.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f28927a = iArr;
    }
}
