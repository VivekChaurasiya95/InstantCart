package in.swiggy.android.feature.landing.utils;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49322a;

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
        f49322a = iArr;
    }
}
