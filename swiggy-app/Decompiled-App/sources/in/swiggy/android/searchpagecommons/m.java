package in.swiggy.android.searchpagecommons;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63854a;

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
            iArr[SearchEntryPoint.EVENTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SearchEntryPoint.INSTAMART.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SearchEntryPoint.IRCTC_FOOD_SCREEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SearchEntryPoint.GIFTING.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f63854a = iArr;
    }
}
