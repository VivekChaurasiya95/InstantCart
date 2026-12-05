package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50228a;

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
            iArr[SearchEntryPoint.FOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SearchEntryPoint.GIFTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f50228a = iArr;
    }
}
