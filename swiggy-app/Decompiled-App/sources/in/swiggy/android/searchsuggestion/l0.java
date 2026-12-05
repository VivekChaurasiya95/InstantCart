package in.swiggy.android.searchsuggestion;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64197a;

    static {
        int[] iArr = new int[SearchEntryPoint.values().length];
        try {
            iArr[SearchEntryPoint.EVENTS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchEntryPoint.DINEOUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f64197a = iArr;
    }
}
