package in.swiggy.android.payment.utility;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61774a;

    static {
        int[] iArr = new int[PaymentUtils$LogType.values().length];
        try {
            iArr[PaymentUtils$LogType.REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PaymentUtils$LogType.RESPONSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f61774a = iArr;
    }
}
