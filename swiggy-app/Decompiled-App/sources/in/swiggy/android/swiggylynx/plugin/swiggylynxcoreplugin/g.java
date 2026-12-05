package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements AppsFlyerRequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f65731a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65732c;

    public g(i iVar, SwiggyLynxWebView swiggyLynxWebView, String str) {
        this.f65731a = iVar;
        this.b = str;
        this.f65732c = swiggyLynxWebView;
    }

    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onError(int i2, String str) {
        str.getClass();
        w.e("SwiggyLynxCorePlugin", "Event failed to be sent:\nError code: " + i2 + "\nError description: " + str);
        String strI = androidx.activity.a.i(i2, "processTrackEvent: error code ", ", ", str);
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        this.f65732c.a(this.b, 1, strI, aVar, aVar.serializer());
    }

    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onSuccess() {
        w.e("SwiggyLynxCorePlugin", "Event sent successfully");
        this.f65731a.i0(this.b, this.f65732c);
    }
}
