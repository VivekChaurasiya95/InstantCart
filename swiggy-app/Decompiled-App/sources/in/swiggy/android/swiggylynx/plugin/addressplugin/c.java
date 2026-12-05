package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends kotlin.coroutines.a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64970a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f64972d;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(d dVar, String str, SwiggyLynxWebView swiggyLynxWebView, int i2) {
        this.f64970a = i2;
        switch (i2) {
            case 1:
                a0 a0Var = a0.f87708a;
                this.b = dVar;
                this.f64971c = str;
                this.f64972d = swiggyLynxWebView;
                super(a0Var);
                break;
            default:
                a0 a0Var2 = a0.f87708a;
                this.b = dVar;
                this.f64971c = str;
                this.f64972d = swiggyLynxWebView;
                super(a0Var2);
                break;
        }
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) {
        int i2 = this.f64970a;
        SwiggyLynxWebView swiggyLynxWebView = this.f64972d;
        String str = this.f64971c;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.getClass();
                d.G(str, swiggyLynxWebView);
                break;
            default:
                dVar.getClass();
                d.G(str, swiggyLynxWebView);
                break;
        }
    }
}
