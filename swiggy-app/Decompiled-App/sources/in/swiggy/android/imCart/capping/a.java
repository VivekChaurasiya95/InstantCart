package in.swiggy.android.imCart.capping;

import in.swiggy.android.instamart_base.product.LpgCallout;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52018a;

    static {
        int[] iArr = new int[LpgCallout.LpgType.values().length];
        try {
            iArr[LpgCallout.LpgType.LPG_TYPE_NEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LpgCallout.LpgType.LPG_TYPE_REFILL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LpgCallout.LpgType.LPG_TYPE_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f52018a = iArr;
    }
}
