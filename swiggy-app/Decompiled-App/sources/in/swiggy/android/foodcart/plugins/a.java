package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51222a;
    public final /* synthetic */ SwiggyLynxWebView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51223c;

    public /* synthetic */ a(int i2, SwiggyLynxWebView swiggyLynxWebView, String str) {
        this.f51222a = i2;
        this.b = swiggyLynxWebView;
        this.f51223c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f51222a) {
            case 0:
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(this.b, this.f51223c, null, aVar, aVar.serializer(), 6);
                break;
            default:
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(this.b, this.f51223c, null, aVar2, aVar2.serializer(), 6);
                break;
        }
        return Unit.f87273a;
    }
}
