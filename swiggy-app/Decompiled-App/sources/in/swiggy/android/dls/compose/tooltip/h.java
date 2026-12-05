package in.swiggy.android.dls.compose.tooltip;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44921a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ArrowPosition.values().length];
        try {
            iArr[ArrowPosition.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ArrowPosition.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ArrowPosition.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f44921a = iArr;
        int[] iArr2 = new int[ArrowDirection.values().length];
        try {
            iArr2[ArrowDirection.EAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ArrowDirection.WEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ArrowDirection.NORTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ArrowDirection.SOUTH.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
