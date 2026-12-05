package in.swiggy.android.searchlanding.recents;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63740a;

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
        f63740a = iArr;
    }
}
