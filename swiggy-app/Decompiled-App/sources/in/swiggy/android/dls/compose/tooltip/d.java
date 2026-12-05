package in.swiggy.android.dls.compose.tooltip;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44912a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ArrowDirection.values().length];
        try {
            iArr[ArrowDirection.NORTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ArrowDirection.SOUTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ArrowDirection.EAST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ArrowDirection.WEST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f44912a = iArr;
        int[] iArr2 = new int[ArrowPosition.values().length];
        try {
            iArr2[ArrowPosition.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ArrowPosition.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ArrowPosition.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
