package in.swiggy.android.feature.landing;

import in.swiggy.dls.componentkit.basecrouton.ui.CroutonType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49246a;

    static {
        int[] iArr = new int[CroutonType.values().length];
        try {
            iArr[CroutonType.FOOD_CART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CroutonType.FOOD_RATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CroutonType.REFUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CroutonType.PAYMENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CroutonType.GROUP_ORDER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[CroutonType.BAD_FOOD_ORDER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[CroutonType.DO_PAYMENT_SUCCESS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[CroutonType.MRO_MULTI_CART_CROUTON.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f49246a = iArr;
    }
}
