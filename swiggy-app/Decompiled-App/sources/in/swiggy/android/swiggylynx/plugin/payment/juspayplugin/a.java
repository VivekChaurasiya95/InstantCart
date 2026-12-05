package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin;

import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.JuspayEligibilityAppLaunchRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.JuspayEligibilityRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayinit.JustpayInitRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaytransaction.JuspayMakePaymentRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaywalletinit.InitJuspayWalletRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65491a = new a();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("IS_JUSPAY_AVAILABLE");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65492c = new com.swiggy.lynx.plugin.d("JUSPAY_INIT", JustpayInitRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65500k;

    static {
        JuspayMakePaymentRequestPayload.Companion companion = JuspayMakePaymentRequestPayload.INSTANCE;
        f65493d = new com.swiggy.lynx.plugin.d("PAY_USING_JUSPAY_NB", companion.serializer());
        f65494e = new com.swiggy.lynx.plugin.d("PAY_USING_SAVED_CARD", companion.serializer());
        f65495f = new com.swiggy.lynx.plugin.d("PAY_USING_JUSPAY_NEW_CARD", companion.serializer());
        f65496g = new com.swiggy.lynx.plugin.d("INIT_JUSPAY_WALLET", InitJuspayWalletRequestPayload.INSTANCE.serializer());
        f65497h = new com.swiggy.lynx.plugin.d("PAY_USING_JUSPAY_WALLET", companion.serializer());
        f65498i = new com.swiggy.lynx.plugin.d("GET_CRED_ELIGIBILTY", JuspayEligibilityRequestPayload.INSTANCE.serializer());
        f65499j = new com.swiggy.lynx.plugin.d("GET_CRED_ELIGIBILTY_FROM_APP_CACHE", JuspayEligibilityAppLaunchRequestPayload.INSTANCE.serializer());
        f65500k = new com.swiggy.lynx.plugin.d("PAY_USING_JUSPAY_WALLET_CRED", companion.serializer());
    }
}
