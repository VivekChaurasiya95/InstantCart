package in.swiggy.android.payment.utility.placeorder;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.payment.PaymentSource;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61806a;

    static {
        int[] iArr = new int[PaymentSource.values().length];
        try {
            iArr[PaymentSource.GENERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PaymentSource.DASH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PaymentSource.DAILY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[AppType.values().length];
        try {
            iArr2[AppType.Swiggy.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        f61806a = iArr2;
    }
}
