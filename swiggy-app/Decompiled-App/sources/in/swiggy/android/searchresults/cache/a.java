package in.swiggy.android.searchresults.cache;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63959a;

    static {
        int[] iArr = new int[SearchEntryPoint.values().length];
        try {
            iArr[SearchEntryPoint.INSTAMART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f63959a = iArr;
    }
}
