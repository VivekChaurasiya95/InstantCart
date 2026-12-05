package in.swiggy.dls.componentkit.srp;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82085a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RatingLayout.values().length];
        try {
            iArr[RatingLayout.NORMAL_HORIZONTAL_RATING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RatingLayout.GRADIENT_HORIZONTAL_RATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f82085a = iArr;
        int[] iArr2 = new int[RatingPosition.values().length];
        try {
            iArr2[RatingPosition.RATING_BELOW_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RatingPosition.RATING_BELOW_PRICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
