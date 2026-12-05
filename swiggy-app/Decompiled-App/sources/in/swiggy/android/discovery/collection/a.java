package in.swiggy.android.discovery.collection;

import in.swiggy.android.discovery_kit.CollectionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41694a;

    static {
        int[] iArr = new int[CollectionType.values().length];
        try {
            iArr[CollectionType.QUICKS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CollectionType.QUICKS_OFFERZONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f41694a = iArr;
    }
}
