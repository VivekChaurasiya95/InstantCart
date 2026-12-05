package in.swiggy.android.dls.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43968a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AddItemButtonV2Variant.values().length];
        try {
            iArr[AddItemButtonV2Variant.PRIMARY_BACKGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddItemButtonV2Variant.PRIMARY_STROKE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT_V2.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AddItemButtonV2Variant.NO_STROKE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[AddItemButtonV2Variant.DEFAULT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[AddItemButtonV2Variant.DROP_SHADOW.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f43968a = iArr;
        int[] iArr2 = new int[ItemEmphasis.values().length];
        try {
            iArr2[ItemEmphasis.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[ItemEmphasis.HIGH.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}
