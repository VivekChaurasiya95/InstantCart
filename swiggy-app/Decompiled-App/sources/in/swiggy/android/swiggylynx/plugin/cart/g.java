package in.swiggy.android.swiggylynx.plugin.cart;

import android.content.Intent;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightPayload;
import in.swiggy.android.swiggylynx.plugin.cart.exitflow.ExitFlowPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.GetLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.manageSwipeGesture.ManageSwipeGestureRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CustomizeLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.webviewloaded.WebViewLoadedPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.GetGiftingLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final f Companion = f.f65029a;

    void C(CustomizeLocalCartRequestPayload customizeLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, f.b)) {
            fVar.getClass();
            z((GetLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65030c)) {
            fVar.getClass();
            x((AddNewAddressRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65031d)) {
            fVar.getClass();
            s((UpdateLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65032e)) {
            fVar.getClass();
            f((GetLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65033f)) {
            fVar.getClass();
            C((CustomizeLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65034g)) {
            fVar.getClass();
            j((OpenSuperV2RequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65035h)) {
            fVar.getClass();
            l((OpenSuperV2RequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65036i)) {
            fVar.getClass();
            k((ManageSwipeGestureRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65037j)) {
            fVar.getClass();
            n((GetGiftingLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65038k)) {
            fVar.getClass();
            m((UpdateGiftingCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65039l)) {
            fVar.getClass();
            p((GetGiftingLocalCartRequestPayload) fVar, str, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, f.f65040m)) {
            fVar.getClass();
            r((ChangeWebViewHeightPayload) fVar, str, swiggyLynxWebView);
        } else if (Intrinsics.e(dVar, f.n)) {
            fVar.getClass();
            u((WebViewLoadedPayload) fVar, str, swiggyLynxWebView);
        } else if (Intrinsics.e(dVar, f.o)) {
            fVar.getClass();
            o((ExitFlowPayload) fVar, str, swiggyLynxWebView);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default ArrayList e() {
        f fVar = Companion;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar = f.b;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar2 = f.f65030c;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar3 = f.f65031d;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar4 = f.f65032e;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar5 = f.f65033f;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar6 = f.f65034g;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar7 = f.f65035h;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar8 = f.f65036i;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar9 = f.f65037j;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar10 = f.f65038k;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar11 = f.f65039l;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar12 = f.f65040m;
        fVar.getClass();
        com.swiggy.lynx.plugin.d dVar13 = f.n;
        fVar.getClass();
        return a0.e(dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, f.o);
    }

    void f(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void j(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void k(ManageSwipeGestureRequestPayload manageSwipeGestureRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void l(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void m(UpdateGiftingCartRequestPayload updateGiftingCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void n(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void o(ExitFlowPayload exitFlowPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void p(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void r(ChangeWebViewHeightPayload changeWebViewHeightPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void s(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void u(WebViewLoadedPayload webViewLoadedPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void x(AddNewAddressRequestPayload addNewAddressRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void z(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);
}
