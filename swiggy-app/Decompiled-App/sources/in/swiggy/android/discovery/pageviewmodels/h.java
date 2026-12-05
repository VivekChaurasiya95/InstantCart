package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.discovery.DiscoveryType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42221a;

    static {
        int[] iArr = new int[DiscoveryType.values().length];
        try {
            iArr[DiscoveryType.COLLECTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryType.LANDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42221a = iArr;
    }
}
