package in.swiggy.dls.componentkit.util;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82244a;

    static {
        int[] iArr = new int[SlideDirection.values().length];
        try {
            iArr[SlideDirection.UP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SlideDirection.DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SlideDirection.LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SlideDirection.RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f82244a = iArr;
    }
}
