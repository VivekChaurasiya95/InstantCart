package in.swiggy.dls.im.componentkit.items;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83841a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CreativeAssetType.values().length];
        try {
            iArr[CreativeAssetType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CreativeAssetType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CreativeAssetType.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f83841a = iArr;
        int[] iArr2 = new int[CreativeLottieRepeatMode.values().length];
        try {
            iArr2[CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
