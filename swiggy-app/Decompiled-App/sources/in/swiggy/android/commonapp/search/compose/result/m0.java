package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.searchcommons.SearchStackBehaviour;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31593a;

    static {
        int[] iArr = new int[SearchStackBehaviour.values().length];
        try {
            iArr[SearchStackBehaviour.Default.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchStackBehaviour.Requery.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31593a = iArr;
    }
}
