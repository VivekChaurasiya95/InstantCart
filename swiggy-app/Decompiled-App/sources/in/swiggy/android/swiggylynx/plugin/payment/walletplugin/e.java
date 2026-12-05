package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.Listener;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65666a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f65667c;

    public e(SwiggyLynxWebView swiggyLynxWebView, String str, f fVar) {
        this.f65666a = swiggyLynxWebView;
        this.b = str;
        this.f65667c = fVar;
    }

    @Override // com.amazon.identity.auth.device.api.Listener
    public final void onError(Object obj) {
        AuthError authError = (AuthError) obj;
        authError.getClass();
        String message = authError.getMessage();
        HashMap map = new HashMap();
        if (message == null) {
            message = "";
        }
        map.put("AmazonPay_delink_api", message);
        this.f65667c.f65675e.h("WALLET_PLUGIN_AmazonPay_error_event", map);
        com.swiggy.lynx.webinterface.f.b(this.f65666a, this.b, authError.getMessage(), new AmazonDelinkPlugin$AmazonDelinkResponsePayload(APIConstants.FAILURE), AmazonDelinkPlugin$AmazonDelinkResponsePayload.INSTANCE.serializer(), 2);
    }

    @Override // com.amazon.identity.auth.device.api.Listener
    public final void onSuccess(Object obj) {
        com.swiggy.lynx.webinterface.f.b(this.f65666a, this.b, null, new AmazonDelinkPlugin$AmazonDelinkResponsePayload("SUCCESS"), AmazonDelinkPlugin$AmazonDelinkResponsePayload.INSTANCE.serializer(), 6);
    }
}
