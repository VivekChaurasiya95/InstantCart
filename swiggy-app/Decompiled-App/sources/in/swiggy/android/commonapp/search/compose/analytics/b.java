package in.swiggy.android.commonapp.search.compose.analytics;

import in.swiggy.android.compose.search.contract.SearchAnalyticsScreen;
import in.swiggy.android.compose.search.contract.SearchBackSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31379a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SearchBackSource.values().length];
        try {
            iArr[SearchBackSource.Toolbar.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchBackSource.Hardware.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchBackSource.Backdrop.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31379a = iArr;
        int[] iArr2 = new int[SearchAnalyticsScreen.values().length];
        try {
            iArr2[SearchAnalyticsScreen.PreSearch.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SearchAnalyticsScreen.Explore.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
