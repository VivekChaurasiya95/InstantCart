package in.swiggy.android.dls.compose.textview;

import in.swiggy.android.dls.textview.TextDecoration;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44640a;

    static {
        int[] iArr = new int[TextDecoration.values().length];
        try {
            iArr[TextDecoration.STRIKE_THROUGH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextDecoration.UNDERLINE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextDecoration.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f44640a = iArr;
    }
}
