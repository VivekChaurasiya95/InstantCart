package in.swiggy.android.imCart.models.discount;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52397a;

    static {
        int[] iArr = new int[BxGyOfferStatus.values().length];
        try {
            iArr[BxGyOfferStatus.UNLOCKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BxGyOfferStatus.CLAIMED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BxGyOfferStatus.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f52397a = iArr;
    }
}
