package in.swiggy.android.swiggylynx.plugin.payment.upiplugin;

import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.IsUpiAvailableRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.upitransaction.UpiTransactionRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65623a = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65625d;

    static {
        IsUpiAvailableRequestPayload.Companion companion = IsUpiAvailableRequestPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("IS_UPI_INTENT_METHOD_AVAILABLE", companion.serializer());
        f65624c = new com.swiggy.lynx.plugin.d("PAY_USING_UPI_INTENT", UpiTransactionRequestPayload.INSTANCE.serializer());
        f65625d = new com.swiggy.lynx.plugin.d("ALL_UPI_INTENT_AVAILABLE_METHODS", companion.serializer());
    }
}
