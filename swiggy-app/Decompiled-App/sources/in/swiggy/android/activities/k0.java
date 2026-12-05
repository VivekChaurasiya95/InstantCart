package in.swiggy.android.activities;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29851a;

    static {
        int[] iArr = new int[PDPLaunchType.values().length];
        try {
            iArr[PDPLaunchType.HALFCARD_WITH_TRANSITION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PDPLaunchType.HALFCARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PDPLaunchType.FULL_SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29851a = iArr;
    }
}
