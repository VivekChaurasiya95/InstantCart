package in.swiggy.android.foodcart.service;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.web.tejas.resources.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51246a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f51246a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String name;
        int i2 = this.f51246a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.a();
                return Unit.f87273a;
            case 1:
                try {
                    String value = bVar.f51247a.D1().getValue("android_food_cart_shimmer_config");
                    if (value == null) {
                        value = "{\"isEnabled\":true,\"shimmerTimeout\":10000}";
                    }
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    return (f) aVar.b(value, f.Companion.serializer());
                } catch (Exception e2) {
                    if (b.class.isAnonymousClass()) {
                        name = b.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = b.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.l(name, e2);
                    return new f();
                }
            case 2:
                SwiggyLynxWebView swiggyLynxWebView = bVar.f51247a.F2;
                if (swiggyLynxWebView != null) {
                    swiggyLynxWebView.reload();
                }
                return Unit.f87273a;
            case 3:
                SwiggyLynxWebView swiggyLynxWebView2 = bVar.f51247a.F2;
                if (swiggyLynxWebView2 != null) {
                    swiggyLynxWebView2.reload();
                }
                return Unit.f87273a;
            default:
                SwiggyLynxWebView swiggyLynxWebView3 = bVar.f51247a.F2;
                if (swiggyLynxWebView3 != null) {
                    swiggyLynxWebView3.reload();
                }
                return Unit.f87273a;
        }
    }
}
