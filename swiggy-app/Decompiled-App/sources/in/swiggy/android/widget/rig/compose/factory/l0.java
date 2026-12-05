package in.swiggy.android.widget.rig.compose.factory;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77534a;

    static {
        int[] iArr = new int[RigGroupPosition.values().length];
        try {
            iArr[RigGroupPosition.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigGroupPosition.ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigGroupPosition.FIRST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RigGroupPosition.MIDDLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RigGroupPosition.LAST.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f77534a = iArr;
    }
}
