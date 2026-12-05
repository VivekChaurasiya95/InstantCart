package in.swiggy.android.dls.compose.filterchip;

import in.swiggy.android.dls.filterchip.inline.UIType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44256a;

    static {
        int[] iArr = new int[UIType.values().length];
        try {
            iArr[UIType.SWIGGY_AI.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UIType.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f44256a = iArr;
    }
}
