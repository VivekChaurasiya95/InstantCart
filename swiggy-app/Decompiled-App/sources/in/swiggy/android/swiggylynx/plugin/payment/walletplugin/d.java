package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f65665a;

    static {
        int[] iArr = new int[WalletPlugin$WalletCodes.values().length];
        try {
            iArr[WalletPlugin$WalletCodes.PayTM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.Mobikwik.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.PhonePe.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.AmazonPay.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.PayTM_PostPaid.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.PayLater_Simpl.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[WalletPlugin$WalletCodes.mmt.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f65665a = iArr;
    }
}
