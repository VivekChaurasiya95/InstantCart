package in.swiggy.android.dls.titleBar.delegate;

import in.swiggy.android.dls.titleBar.state.TextAlignment;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45293a;

    static {
        int[] iArr = new int[TextAlignment.values().length];
        try {
            iArr[TextAlignment.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextAlignment.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextAlignment.END.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f45293a = iArr;
    }
}
