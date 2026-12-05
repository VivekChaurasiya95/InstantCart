package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI;

import com.swiggy.lynx.model.request.e;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayManageInAppUPIRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayOnboardingAndPayRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65464a = new a();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65469g;

    static {
        JuspayOnboardingAndPayRequestPayload.Companion companion = JuspayOnboardingAndPayRequestPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("INITIATE_INAPP_UPI_ONBOARDING", companion.serializer());
        f65465c = new com.swiggy.lynx.plugin.d("PAY_USING_INAPP_UPI", companion.serializer());
        f65466d = new com.swiggy.lynx.plugin.d("ADD_NEW_INAPP_UPI", companion.serializer());
        e eVar = f.Companion;
        f65467e = new com.swiggy.lynx.plugin.d("GET_INAPP_UPI_DATA_FROM_CACHE", eVar.serializer());
        f65468f = new com.swiggy.lynx.plugin.d("MANAGE_IN_APP_UPI", JuspayManageInAppUPIRequestPayload.INSTANCE.serializer());
        f65469g = new com.swiggy.lynx.plugin.d("IS_INAPP_UPI_ENABLED", eVar.serializer());
    }
}
