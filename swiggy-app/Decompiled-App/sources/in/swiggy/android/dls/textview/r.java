package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45224a;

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
        f45224a = iArr;
    }
}
