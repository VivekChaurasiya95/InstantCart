package in.swiggy.android.widget.commons.mediapolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69596a;

    static {
        int[] iArr = new int[VideoAutoplayPolicyFeatureConfig$Surface.values().length];
        try {
            iArr[VideoAutoplayPolicyFeatureConfig$Surface.IM_HOME_INLINE_REELS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VideoAutoplayPolicyFeatureConfig$Surface.IM_PDP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VideoAutoplayPolicyFeatureConfig$Surface.OIC_LISTING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[VideoAutoplayPolicyFeatureConfig$Surface.MXN_HOME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f69596a = iArr;
    }
}
