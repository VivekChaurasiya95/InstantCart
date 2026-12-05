package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.addbutton.ItemButtonSize;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44126a;

    static {
        int[] iArr = new int[ItemButtonSize.values().length];
        try {
            iArr[ItemButtonSize.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemButtonSize.SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemButtonSize.XSMALL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f44126a = iArr;
    }
}
