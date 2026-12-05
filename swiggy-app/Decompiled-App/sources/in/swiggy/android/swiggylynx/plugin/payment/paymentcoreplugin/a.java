package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin;

import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.GetCheckoutMetaInfoRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.orderfailed.OrderFailedRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PostOrderRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.sendlinkaccountstatus.SendLinkAccountStatusRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.storeorderinfoevent.StoreOrderInfoPayload;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65545a = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65551h;

    static {
        PostOrderRequestPayload.Companion companion = PostOrderRequestPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("POST_ORDER_EVENT", companion.serializer());
        f65546c = new com.swiggy.lynx.plugin.d("ORDER_FAILED_EVENT", OrderFailedRequestPayload.INSTANCE.serializer());
        f65547d = new com.swiggy.lynx.plugin.d("GET_CHECKOUT_META_INFO", GetCheckoutMetaInfoRequestPayload.INSTANCE.serializer());
        f65548e = new com.swiggy.lynx.plugin.d("ORDER_CONFIRMED_EVENT", companion.serializer());
        f65549f = new com.swiggy.lynx.plugin.d("PAYMENT_IN_PENDING_STATE", PaymentPendingRequestPayload.INSTANCE.serializer());
        f65550g = new com.swiggy.lynx.plugin.d("SEND_LINK_ACCOUNT_STATUS", SendLinkAccountStatusRequestPayload.INSTANCE.serializer());
        f65551h = new com.swiggy.lynx.plugin.d("STORE_ORDER_INFO_EVENT", StoreOrderInfoPayload.INSTANCE.serializer());
    }
}
