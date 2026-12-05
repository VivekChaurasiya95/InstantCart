package in.swiggy.android.dls.haptics;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45155a;

    static {
        int[] iArr = new int[Haptic.values().length];
        try {
            iArr[Haptic.Weak.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Haptic.Neutral.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Haptic.Strong.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Haptic.LongPress.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Haptic.Error.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Haptic.Warning.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[Haptic.Success.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[Haptic.EdgeSwap.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[Haptic.None.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        f45155a = iArr;
    }
}
