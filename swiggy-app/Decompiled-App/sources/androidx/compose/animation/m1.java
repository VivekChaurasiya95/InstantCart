package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2809a;

    static {
        int[] iArr = new int[StateChangeRequest.values().length];
        try {
            iArr[StateChangeRequest.NoMatchFound.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StateChangeRequest.NoRequest.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StateChangeRequest.MatchFound.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[StateChangeRequest.VisibleContentAbsentDuringTransition.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2809a = iArr;
    }
}
