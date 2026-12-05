package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50507a;

    static {
        int[] iArr = new int[SearchEntryPoint.values().length];
        try {
            iArr[SearchEntryPoint.FOOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchEntryPoint.DINEOUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchEntryPoint.INSTAMART.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SearchEntryPoint.IRCTC_FOOD_SCREEN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SearchEntryPoint.EVENTS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SearchEntryPoint.GIFTING.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SearchEntryPoint.AIP_SEARCH.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f50507a = iArr;
    }
}
