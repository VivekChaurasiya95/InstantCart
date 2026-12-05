package in.swiggy.android.dagger;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f40657a;

    static {
        int[] iArr = new int[SearchEntryPoint.values().length];
        try {
            iArr[SearchEntryPoint.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchEntryPoint.EVENTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchEntryPoint.INSTAMART.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SearchEntryPoint.GIFTING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f40657a = iArr;
    }
}
