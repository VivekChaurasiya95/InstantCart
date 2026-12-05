package in.swiggy.android.commonsui.view.storyView;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32957a;

    static {
        int[] iArr = new int[BrandPagesView.BrandPagesStates.values().length];
        try {
            iArr[BrandPagesView.BrandPagesStates.PAUSE_ANIMATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BrandPagesView.BrandPagesStates.PLAY_ANIMATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BrandPagesView.BrandPagesStates.RESUME_ANIMATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32957a = iArr;
    }
}
