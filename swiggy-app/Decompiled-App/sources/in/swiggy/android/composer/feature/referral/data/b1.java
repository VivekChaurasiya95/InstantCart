package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f38159a;

    static {
        int[] iArr = new int[ReferralState.values().length];
        try {
            iArr[ReferralState.ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReferralState.DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f38159a = iArr;
    }
}
