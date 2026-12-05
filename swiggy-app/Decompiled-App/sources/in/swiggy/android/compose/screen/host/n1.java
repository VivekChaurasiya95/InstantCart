package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35300a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[WarmLaunchStrategy.values().length];
        try {
            iArr[WarmLaunchStrategy.REUSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WarmLaunchStrategy.REPLACE_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f35300a = iArr;
        int[] iArr2 = new int[NavigationRoutingOutcome.values().length];
        try {
            iArr2[NavigationRoutingOutcome.CreatedResultEntry.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[NavigationRoutingOutcome.CreatedNonResultEntry.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[NavigationRoutingOutcome.SourceMismatch.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[NavigationRoutingOutcome.Unhandled.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
