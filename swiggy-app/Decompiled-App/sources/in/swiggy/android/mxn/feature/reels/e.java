package in.swiggy.android.mxn.feature.reels;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59131a;

    static {
        int[] iArr = new int[PlayTimeCalculator$State.values().length];
        try {
            iArr[PlayTimeCalculator$State.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlayTimeCalculator$State.PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PlayTimeCalculator$State.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f59131a = iArr;
    }
}
