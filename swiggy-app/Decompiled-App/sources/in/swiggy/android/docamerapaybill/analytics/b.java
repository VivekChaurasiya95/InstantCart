package in.swiggy.android.docamerapaybill.analytics;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45380a;

    static {
        int[] iArr = new int[BillGenerationAnalyticsHelper$ClickAction.values().length];
        try {
            iArr[BillGenerationAnalyticsHelper$ClickAction.Generate.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BillGenerationAnalyticsHelper$ClickAction.Cancel.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BillGenerationAnalyticsHelper$ClickAction.Retry.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f45380a = iArr;
    }
}
