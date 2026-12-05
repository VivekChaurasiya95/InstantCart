package in.swiggy.android.widget.stackedDiscovery.animation;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78561a;

    static {
        int[] iArr = new int[StackedDiscoveryAnimationCommand.values().length];
        try {
            iArr[StackedDiscoveryAnimationCommand.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StackedDiscoveryAnimationCommand.PLAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StackedDiscoveryAnimationCommand.APPLY_END_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f78561a = iArr;
    }
}
