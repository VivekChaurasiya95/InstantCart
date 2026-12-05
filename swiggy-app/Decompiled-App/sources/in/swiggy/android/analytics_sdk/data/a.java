package in.swiggy.android.analytics_sdk.data;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30148a;

    static {
        int[] iArr = new int[RefundsState.values().length];
        try {
            iArr[RefundsState.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RefundsState.PROCESSING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RefundsState.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f30148a = iArr;
    }
}
