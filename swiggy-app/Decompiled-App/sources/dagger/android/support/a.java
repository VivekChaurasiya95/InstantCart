package dagger.android.support;

import android.content.SharedPreferences;
import com.google.android.material.internal.l;
import dagger.b;
import in.swiggy.android.analytics_sdk.event.senders.kmm.e;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.navigator.c;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.instamart.store.j;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.f0;
import in.swiggy.android.mxn.feature.home.swiggyonenba.f;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.tejas.feature.address.v2.usecase.g;
import in.swiggy.android.utils.w;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements b {
    public static void A(in.swiggy.matchhours.data.a aVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        aVar.b = aVar2;
    }

    public static void B(c cVar, dagger.a aVar) {
        cVar.f31352d = aVar;
    }

    public static void C(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31345c = optional;
    }

    public static void D(c cVar, in.swiggy.android.imOverlay.multivariant.a aVar) {
        cVar.f31353e = aVar;
    }

    public static void E(f fVar, in.swiggy.android.analytics.newrelic.b bVar) {
        fVar.o = bVar;
    }

    public static void F(in.swiggy.android.dineout.cart.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        aVar.f41531g = bVar;
    }

    public static void G(f0 f0Var, w wVar) {
        f0Var.f58108e = wVar;
    }

    public static void H(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31348f = optional;
    }

    public static void I(f fVar, k kVar) {
        fVar.f59039i = kVar;
    }

    public static void J(androidx.camera.core.imagecapture.k kVar, k kVar2) {
        kVar.f1365c = kVar2;
    }

    public static void K(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, k kVar) {
        bVar.q = kVar;
    }

    public static void L(c cVar, b bVar) {
        cVar.f31351c = bVar;
    }

    public static void M(c cVar, b bVar) {
        cVar.f31355g = bVar;
    }

    public static void N(in.swiggy.android.widget.grid.rxcards.items.factories.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        aVar.b = aVar2;
    }

    public static void O(in.swiggy.android.widget.grid.rxcards.items.factories.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        aVar.b = aVar2;
    }

    public static void P(androidx.camera.core.imagecapture.k kVar, SharedPreferences sharedPreferences) {
        kVar.f1366d = sharedPreferences;
    }

    public static void Q(in.swiggy.android.feature.fingerprint.b bVar, SharedPreferences sharedPreferences) {
        bVar.f48829a = sharedPreferences;
    }

    public static void R(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68069h = aVar2;
    }

    public static void S(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, SharedPreferences sharedPreferences) {
        bVar.f79586m = sharedPreferences;
    }

    public static void T(androidx.camera.core.imagecapture.k kVar, in.swiggy.android.analytics.interfaces.a aVar) {
        kVar.f1367e = aVar;
    }

    public static void U(f fVar, b bVar) {
        fVar.p = bVar;
    }

    public static void V(c cVar, b bVar) {
        cVar.f31354f = bVar;
    }

    public static void W(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, d0 d0Var) {
        bVar.r = d0Var;
    }

    public static void X(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31349g = optional;
    }

    public static void Y(f0 f0Var, g gVar) {
        f0Var.I = gVar;
    }

    public static void Z(androidx.camera.core.imagecapture.k kVar, in.swiggy.android.repositories.interfaces.a aVar) {
        kVar.b = aVar;
    }

    public static void a(in.swiggy.android.analytics_sdk.a aVar, l lVar) {
        aVar.f30142a = lVar;
    }

    public static void a0(f0 f0Var, dagger.a aVar) {
        f0Var.f58110g = aVar;
    }

    public static void b(f0 f0Var, in.swiggy.android.tejas.feature.address.v2.usecase.a aVar) {
        f0Var.J = aVar;
    }

    public static void b0(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68072k = aVar2;
    }

    public static void c(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68071j = aVar2;
    }

    public static void c0(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31347e = optional;
    }

    public static void d(MvvmBottomSheetDialogFragment mvvmBottomSheetDialogFragment, dagger.android.c cVar) {
        mvvmBottomSheetDialogFragment.x1 = cVar;
    }

    public static void d0(MvvmBottomSheetDialogFragment mvvmBottomSheetDialogFragment, javax.inject.a aVar) {
        mvvmBottomSheetDialogFragment.A1 = aVar;
    }

    public static void e(j jVar, dagger.a aVar) {
        jVar.f54141c = aVar;
    }

    public static void e0(ChatBubbleService chatBubbleService, in.swiggy.android.commoninterfaces.l lVar) {
        chatBubbleService.w = lVar;
    }

    public static void f(f0 f0Var, in.swiggy.android.commons.utils.a aVar) {
        f0Var.f58109f = aVar;
    }

    public static void f0(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31346d = optional;
    }

    public static void g(f fVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        fVar.f59041k = cVar;
    }

    public static void h(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.b = optional;
    }

    public static void i(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, i iVar) {
        bVar.p = iVar;
    }

    public static void j(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        bVar.o = jVar;
    }

    public static void k(f fVar, in.swiggy.android.analytics.interfaces.a aVar) {
        fVar.f59038h = aVar;
    }

    public static void l(ChatBubbleService chatBubbleService, in.swiggy.android.analytics.interfaces.a aVar) {
        chatBubbleService.x = aVar;
    }

    public static void m(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, in.swiggy.android.analytics.interfaces.a aVar) {
        bVar.f79585l = aVar;
    }

    public static void n(androidx.camera.core.imagecapture.k kVar, IFeatureFlags iFeatureFlags) {
        kVar.f1368f = iFeatureFlags;
    }

    public static void o(in.swiggy.android.dineout.cart.a aVar, IFeatureFlags iFeatureFlags) {
        aVar.f41530f = iFeatureFlags;
    }

    public static void p(f fVar, d dVar) {
        fVar.f59040j = dVar;
    }

    public static void q(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar, d dVar) {
        bVar.n = dVar;
    }

    public static void r(f fVar, in.swiggy.android.cappingsdk.b bVar) {
        fVar.n = bVar;
    }

    public static void s(in.swiggy.android.analytics_sdk.a aVar, e eVar) {
        aVar.b = eVar;
    }

    public static void t(in.swiggy.android.commonapp.navigator.b bVar, Optional optional) {
        bVar.f31344a = optional;
    }

    public static void u(j jVar, dagger.a aVar) {
        jVar.f54142d = aVar;
    }

    public static void v(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68068g = aVar2;
    }

    public static void w(f fVar, p pVar) {
        fVar.f59043m = pVar;
    }

    public static void x(f fVar, in.swiggy.android.commonsui.utils.w wVar) {
        fVar.f59042l = wVar;
    }

    public static void y(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68073l = aVar2;
    }

    public static void z(in.swiggy.android.utils.locationdefaulting.a aVar, dagger.a aVar2) {
        aVar.f68070i = aVar2;
    }
}
