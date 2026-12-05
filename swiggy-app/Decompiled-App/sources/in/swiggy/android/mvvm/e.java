package in.swiggy.android.mvvm;

import android.content.SharedPreferences;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.w1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements dagger.android.b, in.swiggy.android.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.dagger.i f57536a;

    public final void a(in.swiggy.android.feature.search.presearchquery.h hVar) {
        w1 w1Var = (w1) this.f57536a;
        dagger.android.support.a.m(hVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        dagger.android.support.a.S(hVar, (SharedPreferences) w1Var.f40459d.get());
        dagger.android.support.a.q(hVar, (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get());
        dagger.android.support.a.j(hVar, (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
        dagger.android.support.a.i(hVar, (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get());
        dagger.android.support.a.K(hVar, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        dagger.android.support.a.W(hVar, (d0) w1Var.l3.get());
    }

    public final void b(in.swiggy.android.mxn.feature.home.fliptext.d dVar) {
        w1 w1Var = (w1) this.f57536a;
        in.swiggy.android.discovery.utils.cache.e.i(dVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        in.swiggy.android.discovery.utils.cache.e.L(dVar, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        in.swiggy.android.discovery.utils.cache.e.o(dVar, (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get());
        in.swiggy.android.discovery.utils.cache.e.h(dVar, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        in.swiggy.android.discovery.utils.cache.e.A(dVar, w1Var.j0());
        in.swiggy.android.discovery.utils.cache.e.z(dVar, w1Var.i0());
        in.swiggy.android.discovery.utils.cache.e.G(dVar, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void c(in.swiggy.android.mxn.feature.home.swiggyonenba.f fVar) {
        w1 w1Var = (w1) this.f57536a;
        dagger.android.support.a.k(fVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        dagger.android.support.a.I(fVar, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        dagger.android.support.a.p(fVar, (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get());
        dagger.android.support.a.g(fVar, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        dagger.android.support.a.x(fVar, w1Var.j0());
        dagger.android.support.a.w(fVar, w1Var.i0());
        dagger.android.support.a.r(fVar, (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        dagger.android.support.a.E(fVar, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        dagger.android.support.a.U(fVar, (dagger.b) w1Var.d8.f27364a);
    }

    public final void d(in.swiggy.android.mxn.grid.viewmodels.k kVar) {
        w1 w1Var = (w1) this.f57536a;
        in.swiggy.android.discovery.utils.cache.e.w(kVar, (in.swiggy.android.mxn.launch.a) w1Var.S7.get());
        in.swiggy.android.discovery.utils.cache.e.r(kVar, (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        in.swiggy.android.discovery.utils.cache.e.U(kVar, (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get());
        in.swiggy.android.discovery.utils.cache.e.T(kVar, (d0) w1Var.l3.get());
    }

    public final void e(in.swiggy.android.viewmodelfactoryutils.f fVar) {
        fVar.getClass();
        w1 w1Var = (w1) this.f57536a;
        fVar.r = (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get();
        fVar.s = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        fVar.t = (SharedPreferences) w1Var.f40459d.get();
    }

    public final void f(in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar) {
        w1 w1Var = (w1) this.f57536a;
        dagger.android.support.a.m(bVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        dagger.android.support.a.S(bVar, (SharedPreferences) w1Var.f40459d.get());
        dagger.android.support.a.q(bVar, (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get());
        dagger.android.support.a.j(bVar, (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
        dagger.android.support.a.i(bVar, (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get());
        dagger.android.support.a.K(bVar, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        dagger.android.support.a.W(bVar, (d0) w1Var.l3.get());
    }

    public final void g(in.swiggy.swiggy.mxn_kit.common.d dVar) {
        in.swiggy.android.dish.toppicks.b.a(dVar, (in.swiggy.android.commons.utils.contextservice.c) ((w1) this.f57536a).t.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        SwiggyApplication swiggyApplication = (SwiggyApplication) obj;
        swiggyApplication.getClass();
        ((w1) this.f57536a).inject(swiggyApplication);
    }

    @Override // in.swiggy.android.interfaces.b
    public final void j(in.swiggy.android.base.h hVar) {
        in.swiggy.android.dagger.i iVar = this.f57536a;
        hVar.getClass();
        if (!(hVar instanceof in.swiggy.android.mvvm.viewmodels.l)) {
            if (hVar instanceof in.swiggy.android.mvvm.viewmodels.k) {
                ((w1) iVar).d0((in.swiggy.android.mvvm.viewmodels.k) hVar);
                return;
            } else if (!(hVar instanceof in.swiggy.android.menu.componentviewmodel.pop.b)) {
                ((w1) iVar).Z(hVar);
                return;
            } else {
                ((w1) iVar).c0((in.swiggy.android.menu.componentviewmodel.pop.b) hVar);
                return;
            }
        }
        in.swiggy.android.mvvm.viewmodels.l lVar = (in.swiggy.android.mvvm.viewmodels.l) hVar;
        w1 w1Var = (w1) iVar;
        lVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        lVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        lVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        lVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        lVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
        lVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        lVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        lVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        lVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        lVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        lVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        lVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        lVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        lVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        in.swiggy.android.discovery.utils.cache.e.F(lVar, new in.swiggy.android.commonapp.navigator.e(15));
        in.swiggy.android.discovery.utils.cache.e.s(lVar, (in.swiggy.grouporder.a) w1Var.V1.get());
        in.swiggy.android.discovery.utils.cache.e.m(lVar, (IFeatureFlags) w1Var.f40463h.get());
        in.swiggy.android.discovery.utils.cache.e.c(lVar, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }
}
