package in.swiggy.android.ondevicellm.food;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61129a;

    static {
        int[] iArr = new int[DietaryPreference.values().length];
        try {
            iArr[DietaryPreference.VEG_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DietaryPreference.NON_VEG_PREFERRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DietaryPreference.NO_PREFERENCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f61129a = iArr;
    }
}
