package in.swiggy.android.imCart.quantity;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52444a;

    static {
        int[] iArr = new int[ItemType.values().length];
        try {
            iArr[ItemType.BXGY_FREEBIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemType.STEAL_DEAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemType.SPIN_COLLECTION_ITEM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f52444a = iArr;
    }
}
