package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71656a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[GridAssetPositionUi.values().length];
        try {
            iArr[GridAssetPositionUi.Top.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GridAssetPositionUi.Bottom.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GridAssetPositionUi.Overlay.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f71656a = iArr;
        int[] iArr2 = new int[GridBackgroundScaleUi.values().length];
        try {
            iArr2[GridBackgroundScaleUi.Crop.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[GridBackgroundScaleUi.FillBounds.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
