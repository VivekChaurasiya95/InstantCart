package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5715a;

    static {
        int[] iArr = new int[InputPhase.values().length];
        try {
            iArr[InputPhase.Focused.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InputPhase.UnfocusedEmpty.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InputPhase.UnfocusedNotEmpty.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5715a = iArr;
    }
}
