package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35600a;

    static {
        int[] iArr = new int[NavigationCompletionOutcome.values().length];
        try {
            iArr[NavigationCompletionOutcome.Completed.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NavigationCompletionOutcome.FinishActivity.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NavigationCompletionOutcome.Rejected.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f35600a = iArr;
    }
}
