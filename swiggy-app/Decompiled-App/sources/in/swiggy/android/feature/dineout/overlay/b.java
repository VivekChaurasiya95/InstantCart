package in.swiggy.android.feature.dineout.overlay;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48569a;

    static {
        int[] iArr = new int[FullScreenOverlayUseCase$WelcomeLottiePreloadState.values().length];
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.ReadyToShow.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.OnScreen.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.Skipped.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.Completed.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.Downloading.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FullScreenOverlayUseCase$WelcomeLottiePreloadState.Idle.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f48569a = iArr;
    }
}
