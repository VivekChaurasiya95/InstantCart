package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50486a;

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
        f50486a = iArr;
    }
}
