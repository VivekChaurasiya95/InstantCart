package in.swiggy.android.application;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30189a;

    static {
        int[] iArr = new int[SystemThemeTracker$ReportingState.values().length];
        try {
            iArr[SystemThemeTracker$ReportingState.ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SystemThemeTracker$ReportingState.DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SystemThemeTracker$ReportingState.WAITING_FOR_INITIALIZATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f30189a = iArr;
    }
}
