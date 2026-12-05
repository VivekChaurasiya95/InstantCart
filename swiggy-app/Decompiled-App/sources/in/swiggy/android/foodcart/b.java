package in.swiggy.android.foodcart;

import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51132a;

    static {
        int[] iArr = new int[ChangeWebViewHeightType.values().length];
        try {
            iArr[ChangeWebViewHeightType.DP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ChangeWebViewHeightType.PERCENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51132a = iArr;
    }
}
