package in.swiggy.android.feature.explicitSignals.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48686a;

    static {
        int[] iArr = new int[RestaurantState.values().length];
        try {
            iArr[RestaurantState.HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestaurantState.FEEDBACK_RECEIVED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48686a = iArr;
    }
}
