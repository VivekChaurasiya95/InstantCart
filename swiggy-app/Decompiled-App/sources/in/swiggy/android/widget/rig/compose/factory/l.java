package in.swiggy.android.widget.rig.compose.factory;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77533a;

    static {
        int[] iArr = new int[RigComposeFamily.values().length];
        try {
            iArr[RigComposeFamily.BASE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigComposeFamily.THUMBNAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigComposeFamily.OPTIMISED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RigComposeFamily.RESTAURANT_CARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RigComposeFamily.TOING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[RigComposeFamily.TOING_V2.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f77533a = iArr;
    }
}
