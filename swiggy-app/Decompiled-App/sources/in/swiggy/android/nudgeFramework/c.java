package in.swiggy.android.nudgeFramework;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60508a;

    static {
        int[] iArr = new int[NudgeTargetScreen.values().length];
        try {
            iArr[NudgeTargetScreen.MENU_SCREEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NudgeTargetScreen.HOME_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NudgeTargetScreen.POST_ORDER_SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f60508a = iArr;
    }
}
