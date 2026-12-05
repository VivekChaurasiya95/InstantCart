package in.swiggy.android.foodcart.fragments;

import android.view.View;
import in.swiggy.android.apputils.e;
import in.swiggy.android.foodcart.plugins.g;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.utils.j;
import in.swiggy.android.utils.w;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51147a;
    public final /* synthetic */ CartLynxFragment b;

    public /* synthetic */ a(CartLynxFragment cartLynxFragment, int i2) {
        this.f51147a = i2;
        this.b = cartLynxFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51147a;
        CartLynxFragment cartLynxFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
                return new j(cartLynxFragment.Q1());
            case 1:
                in.swiggy.android.commonapp.navigator.a aVar2 = CartLynxFragment.j3;
                in.swiggy.android.foodcart.service.b bVar = new in.swiggy.android.foodcart.service.b(cartLynxFragment);
                dagger.b bVar2 = cartLynxFragment.a2;
                if (bVar2 != null) {
                    bVar2.injectMembers(bVar);
                    return bVar;
                }
                Intrinsics.l("cartLynxFragmentServiceMembersInjector");
                throw null;
            case 2:
                in.swiggy.android.commonapp.providers.a aVar3 = cartLynxFragment.y2;
                if (aVar3 == null) {
                    Intrinsics.l("cartCommunicationServiceProvider");
                    throw null;
                }
                in.swiggy.android.base.services.uicomponent.a aVarX1 = cartLynxFragment.X1();
                cartLynxFragment.A1();
                in.swiggy.android.customisationsheets.cart.b bVar3 = cartLynxFragment.e2;
                if (bVar3 != null) {
                    return new in.swiggy.android.foodcartcommons.services.b(aVarX1, bVar3, "checkout", aVar3.f31373a);
                }
                Intrinsics.l("localCartService");
                throw null;
            case 3:
                in.swiggy.android.commonapp.navigator.a aVar4 = CartLynxFragment.j3;
                e eVar = cartLynxFragment.Q;
                if (eVar == null) {
                    Intrinsics.l("deepLinkHandlerUtil");
                    throw null;
                }
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) cartLynxFragment.L2.getF87262a();
                w wVar = cartLynxFragment.p1;
                if (wVar == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                com.moengage.core.internal.repository.e eVar2 = cartLynxFragment.X1;
                if (eVar2 != null) {
                    return new g(eVar, aVar5, wVar, eVar2);
                }
                Intrinsics.l("addressEntryPoints");
                throw null;
            case 4:
                in.swiggy.android.commonapp.navigator.a aVar6 = CartLynxFragment.j3;
                return new in.swiggy.android.swiggylynx.mixpanel.b("CartLynxFragment", new a(cartLynxFragment, 6));
            case 5:
                in.swiggy.android.commonapp.navigator.a aVar7 = CartLynxFragment.j3;
                in.swiggy.android.foodcart.databinding.b bVarW1 = cartLynxFragment.w1();
                Stack stack = cartLynxFragment.N2;
                if (com.facebook.appevents.j.D(1, Integer.valueOf(bVarW1.F.getChildCount()))) {
                    cartLynxFragment.x1().i();
                    cartLynxFragment.w1().F.removeView((View) stack.pop());
                    cartLynxFragment.F2 = (SwiggyLynxWebView) stack.peek();
                    in.swiggy.android.swiggylynx.mixpanel.b bVarL1 = cartLynxFragment.L1();
                    SwiggyLynxWebView swiggyLynxWebView = cartLynxFragment.F2;
                    bVarL1.c(swiggyLynxWebView != null ? swiggyLynxWebView.getUrl() : null);
                }
                return Unit.f87273a;
            case 6:
                return cartLynxFragment.O != null ? cartLynxFragment.w1().F : cartLynxFragment.F2;
            case 7:
                in.swiggy.android.commonapp.navigator.a aVar8 = CartLynxFragment.j3;
                cartLynxFragment.e0();
                return Unit.f87273a;
            case 8:
                in.swiggy.android.commonapp.navigator.a aVar9 = CartLynxFragment.j3;
                in.swiggy.android.foodcart.c cVarZ1 = cartLynxFragment.Z1();
                if (cVarZ1 != null) {
                    cVarZ1.w0();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.commonapp.navigator.a aVar10 = CartLynxFragment.j3;
                cartLynxFragment.e0();
                return Unit.f87273a;
        }
    }
}
