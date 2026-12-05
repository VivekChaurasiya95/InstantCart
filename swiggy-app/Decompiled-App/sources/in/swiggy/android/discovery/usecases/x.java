package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.discovery.LayoutType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43010a;

    static {
        int[] iArr = new int[LayoutType.values().length];
        try {
            iArr[LayoutType.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LayoutType.INSTAMART.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LayoutType.EVENTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LayoutType.GIFTING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f43010a = iArr;
    }
}
