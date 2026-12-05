package in.swiggy.dls.componentkit.srp;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82098a;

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
        f82098a = iArr;
    }
}
