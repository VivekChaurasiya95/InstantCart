package in.swiggy.android.splashrevamped;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64617a;

    static {
        int[] iArr = new int[SplashInstrumentationEvent.values().length];
        try {
            iArr[SplashInstrumentationEvent.Inflation.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SplashInstrumentationEvent.TransitionFromStartToMiddle.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SplashInstrumentationEvent.InflatingPreviousFragment.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SplashInstrumentationEvent.MiddleToEndState.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SplashInstrumentationEvent.MiddleToShimmerState.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SplashInstrumentationEvent.ShimmeringState.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SplashInstrumentationEvent.OverallTime.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[SplashInstrumentationEvent.ReverseGeocodingTime.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[SplashInstrumentationEvent.IMHomeItemVisibleTime.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        f64617a = iArr;
    }
}
