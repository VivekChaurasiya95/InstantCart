package in.swiggy.android.feature.dynamicAppIcon;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48625a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AppIconController$IconChangeOutcome.values().length];
        try {
            iArr[AppIconController$IconChangeOutcome.CHANGED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppIconController$IconChangeOutcome.ALREADY_ACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AppIconController$IconChangeOutcome.TOGGLE_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f48625a = iArr;
        int[] iArr2 = new int[LauncherIcon.values().length];
        try {
            iArr2[LauncherIcon.HomeIcon.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LauncherIcon.HomeIconClone.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
