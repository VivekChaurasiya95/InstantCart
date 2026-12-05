package in.swiggy.android.feature.collection.titleBar;

import in.swiggy.android.feature.collection.titleBar.models.CollectionTitleBarUiState$Ready$Variant;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48200a;

    static {
        int[] iArr = new int[CollectionTitleBarUiState$Ready$Variant.values().length];
        try {
            iArr[CollectionTitleBarUiState$Ready$Variant.MASTHEAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CollectionTitleBarUiState$Ready$Variant.SCROLLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48200a = iArr;
    }
}
