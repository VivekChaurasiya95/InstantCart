package in.swiggy.android.widget.rig.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77928a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RigToingVisibilityPhase.values().length];
        try {
            iArr[RigToingVisibilityPhase.INITIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigToingVisibilityPhase.SCROLLING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigToingVisibilityPhase.IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f77928a = iArr;
        int[] iArr2 = new int[RigToingScrollDirection.values().length];
        try {
            iArr2[RigToingScrollDirection.TOWARD_END.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RigToingScrollDirection.TOWARD_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
