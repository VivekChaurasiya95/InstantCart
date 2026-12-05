package in.swiggy.android.swiggylynx.plugin.irctcplugin;

import com.swiggy.lynx.webinterface.f;
import in.swiggy.android.swiggylynx.plugin.irctcplugin.payload.IrctcDataResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65375a = 1;
    public final /* synthetic */ SwiggyLynxWebView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65376c;

    public /* synthetic */ c(i iVar, SwiggyLynxWebView swiggyLynxWebView, String str) {
        this.b = swiggyLynxWebView;
        this.f65376c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f65375a) {
            case 0:
                f.b(this.b, this.f65376c, null, new IrctcDataResponsePayload((in.swiggy.android.tejas.feature.irctc.b) obj), IrctcDataResponsePayload.INSTANCE.serializer(), 2);
                break;
            default:
                i.G(this.b, this.f65376c, ((Boolean) obj).booleanValue());
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(SwiggyLynxWebView swiggyLynxWebView, String str) {
        this.b = swiggyLynxWebView;
        this.f65376c = str;
    }
}
