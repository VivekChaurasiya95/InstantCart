package in.swiggy.android.swiggylynx.ui;

import androidx.lifecycle.LifecycleCoroutineScope;
import in.swiggy.android.dagger.b9;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutPayload;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.r f66022a = kotlinx.serialization.json.s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(8));
    public static u1 b;

    public static final Object a(in.swiggy.android.dogallery.ui.gallery.tab.a aVar, String str, String str2, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        aVar.invoke(str, str2, new b9(mVar, 12));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public static void b(SwiggyLynxWebView swiggyLynxWebView, QuickCheckoutPayload quickCheckoutPayload, LifecycleCoroutineScope lifecycleCoroutineScope, in.swiggy.android.analytics.newrelic.b bVar) {
        lifecycleCoroutineScope.getClass();
        if (swiggyLynxWebView == null) {
            u1 u1Var = b;
            if (u1Var != null) {
                u1Var.e(null);
            }
            in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, "webview_null", null, 0, 0L, null);
            return;
        }
        in.swiggy.android.dogallery.ui.gallery.tab.a aVar = new in.swiggy.android.dogallery.ui.gallery.tab.a(swiggyLynxWebView, 9);
        u1 u1Var2 = b;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        b = kotlinx.coroutines.n.w(lifecycleCoroutineScope, null, null, new LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2(quickCheckoutPayload, aVar, bVar, null), 3);
    }
}
