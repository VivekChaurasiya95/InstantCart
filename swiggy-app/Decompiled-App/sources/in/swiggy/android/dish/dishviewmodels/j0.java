package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43592a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43601k;

    public j0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.c cVar, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9) {
        this.f43592a = 5;
        this.b = eVar;
        this.f43593c = eVar2;
        this.f43594d = eVar3;
        this.f43595e = eVar4;
        this.f43596f = eVar5;
        this.f43597g = eVar6;
        this.f43601k = cVar;
        this.f43598h = eVar7;
        this.f43599i = eVar8;
        this.f43600j = eVar9;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43592a;
        dagger.internal.e eVar = this.f43600j;
        dagger.internal.e eVar2 = this.f43599i;
        dagger.internal.e eVar3 = this.f43598h;
        dagger.internal.e eVar4 = this.f43601k;
        dagger.internal.e eVar5 = this.f43597g;
        dagger.internal.e eVar6 = this.f43596f;
        dagger.internal.e eVar7 = this.f43595e;
        dagger.internal.e eVar8 = this.f43594d;
        dagger.internal.e eVar9 = this.f43593c;
        dagger.internal.e eVar10 = this.b;
        switch (i2) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.o = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                i0Var.p = (IFeatureFlags) eVar9.get();
                i0Var.q = (in.swiggy.android.mvvm.services.k) eVar8.get();
                i0Var.t = (in.swiggy.android.apputils.f) eVar7.get();
                i0Var.u = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                i0Var.v = (SharedPreferences) eVar3.get();
                i0Var.w = dagger.internal.b.a(eVar2);
                i0Var.x = dagger.internal.b.a(eVar);
                i0Var.y = (in.swiggy.android.repositories.interfaces.a) eVar4.get();
                break;
            case 1:
                in.swiggy.android.logincommon.service.a aVar = (in.swiggy.android.logincommon.service.a) obj;
                aVar.b = (in.swiggy.android.analytics.newrelic.b) eVar10.get();
                aVar.f12630c = (IFeatureFlags) eVar9.get();
                aVar.f12631d = (in.swiggy.android.commons.utils.a) eVar8.get();
                aVar.f55585e = (SharedPreferences) eVar7.get();
                aVar.f55586f = (in.swiggy.android.mvvm.services.k) eVar6.get();
                aVar.f55587g = (in.swiggy.android.worker.a) eVar5.get();
                aVar.f55588h = (in.swiggy.android.navigation.a) eVar3.get();
                aVar.f55589i = (in.swiggy.android.commons.ozone.a) eVar2.get();
                aVar.f55590j = dagger.internal.b.a(eVar4);
                break;
            case 2:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) obj;
                fVar.f58709h = (in.swiggy.android.apputils.d0) eVar10.get();
                fVar.f58710i = (in.swiggy.android.mvvm.services.k) eVar9.get();
                fVar.f58711j = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                fVar.f58712k = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                fVar.f58713l = (IFeatureFlags) eVar5.get();
                fVar.f58714m = (in.swiggy.android.apputils.configurablerating.b) eVar3.get();
                fVar.n = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                fVar.C2 = dagger.internal.b.a(eVar);
                fVar.D2 = (in.swiggy.android.analytics.impl.a) eVar4.get();
                break;
            case 3:
                in.swiggy.android.mxn.relevance.a aVar2 = (in.swiggy.android.mxn.relevance.a) obj;
                aVar2.f60031g = (in.swiggy.android.mxn.feature.menu.a) eVar10.get();
                aVar2.f60032h = (in.swiggy.android.widget.commons.relevance.b) eVar9.get();
                aVar2.f60033i = (in.swiggy.android.tejas.feature.relevance.b) eVar8.get();
                aVar2.f60034j = (in.swiggy.koordinates.compass.core.b) eVar7.get();
                aVar2.f60035k = (IMroCartService) eVar5.get();
                aVar2.f60036l = (in.swiggy.android.mvvm.services.k) eVar3.get();
                aVar2.f60037m = (in.swiggy.android.perfmetrics.l) eVar2.get();
                aVar2.n = (in.swiggy.android.analytics.newrelic.b) eVar.get();
                aVar2.o = dagger.internal.b.a(eVar4);
                break;
            case 4:
                in.swiggy.android.widget.grid.rxcards.favourite.d dVar = (in.swiggy.android.widget.grid.rxcards.favourite.d) obj;
                dVar.getClass();
                dVar.s = (in.swiggy.android.listingkit.interfaces.k) eVar8.get();
                dVar.t = (in.swiggy.android.widget.grid.rxcards.dependencies.a) eVar5.get();
                dVar.u = (dagger.b) eVar3.get();
                dVar.x = (IFeatureFlags) eVar2.get();
                dVar.v = (Map) eVar.get();
                dVar.w = ((Boolean) eVar4.get()).booleanValue();
                break;
            default:
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.g gVar = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.g) obj;
                gVar.u = (in.swiggy.android.analytics.interfaces.a) eVar10.get();
                gVar.v = (in.swiggy.android.mvvm.services.k) eVar9.get();
                gVar.w = (in.swiggy.android.analytics.newrelic.b) eVar8.get();
                gVar.x = (SharedPreferences) eVar7.get();
                gVar.y = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                gVar.z = (dagger.b) eVar5.get();
                gVar.A = (dagger.b) ((dagger.internal.c) eVar4).f27364a;
                gVar.B = (in.swiggy.android.mxn.utils.h) eVar3.get();
                gVar.C = (in.swiggy.android.commonsui.utils.w) eVar2.get();
                gVar.F = (IFeatureFlags) eVar.get();
                break;
        }
    }

    public /* synthetic */ j0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, int i2) {
        this.f43592a = i2;
        this.b = eVar;
        this.f43593c = eVar2;
        this.f43594d = eVar3;
        this.f43595e = eVar4;
        this.f43596f = eVar5;
        this.f43597g = eVar6;
        this.f43598h = eVar7;
        this.f43599i = eVar8;
        this.f43600j = eVar9;
        this.f43601k = eVar10;
    }
}
