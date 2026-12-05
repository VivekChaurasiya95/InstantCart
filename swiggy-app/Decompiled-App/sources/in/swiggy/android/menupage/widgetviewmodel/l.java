package in.swiggy.android.menupage.widgetviewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57040a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f57041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f57042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f57043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f57044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f57045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f57046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f57047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f57048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f57049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f57050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f57051m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;

    public /* synthetic */ l(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, int i2) {
        this.f57040a = i2;
        this.b = eVar;
        this.f57041c = eVar2;
        this.f57042d = eVar3;
        this.f57043e = eVar4;
        this.f57044f = eVar5;
        this.f57045g = eVar6;
        this.f57046h = eVar7;
        this.f57047i = eVar8;
        this.f57048j = eVar9;
        this.f57049k = eVar10;
        this.f57050l = eVar11;
        this.f57051m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f57040a;
        dagger.internal.e eVar = this.o;
        dagger.internal.e eVar2 = this.n;
        dagger.internal.e eVar3 = this.f57051m;
        dagger.internal.e eVar4 = this.f57050l;
        dagger.internal.e eVar5 = this.f57049k;
        dagger.internal.e eVar6 = this.f57048j;
        dagger.internal.e eVar7 = this.f57047i;
        dagger.internal.e eVar8 = this.f57046h;
        dagger.internal.e eVar9 = this.f57045g;
        dagger.internal.e eVar10 = this.f57044f;
        dagger.internal.e eVar11 = this.f57043e;
        dagger.internal.e eVar12 = this.f57042d;
        dagger.internal.e eVar13 = this.f57041c;
        dagger.internal.e eVar14 = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                kVar.f57034h = (in.swiggy.android.commons.utils.a) eVar14.get();
                kVar.f57035i = (in.swiggy.android.commonsui.utils.dls.j) eVar13.get();
                kVar.f57036j = (in.swiggy.android.commonsui.utils.dls.i) eVar12.get();
                kVar.f57037k = (in.swiggy.android.mvvm.services.k) eVar11.get();
                kVar.f57038l = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                kVar.f57039m = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                kVar.n = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                kVar.o = (IFeatureFlags) eVar7.get();
                kVar.p = (SharedPreferences) eVar6.get();
                kVar.s = (in.swiggy.android.repositories.saveablecontexts.d) eVar5.get();
                kVar.u = dagger.internal.b.a(eVar4);
                kVar.q = (in.swiggy.android.listingkit.handlers.a) eVar3.get();
                kVar.r = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                kVar.t = (in.swiggy.android.menu.impl.a) eVar.get();
                break;
            case 1:
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.f fVar = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) obj;
                fVar.f59642i = (in.swiggy.android.mvvm.services.k) eVar14.get();
                fVar.f59643j = (in.swiggy.android.mxn.utils.d) eVar13.get();
                fVar.f59644k = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                fVar.f59645l = (in.swiggy.android.widget.restaurant.commons.services.i) eVar11.get();
                fVar.f59646m = (io.reactivex.internal.disposables.a) eVar10.get();
                fVar.n = (in.swiggy.android.repositories.interfaces.a) eVar9.get();
                fVar.o = (in.swiggy.android.listingkit.interfaces.k) eVar8.get();
                fVar.p = (io.reactivex.internal.disposables.a) eVar7.get();
                fVar.q = (dagger.b) eVar6.get();
                fVar.r = (ICartServiceProvider) eVar5.get();
                fVar.s = (in.swiggy.android.itemcollection.quicks.analytics.a) eVar4.get();
                fVar.t = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                fVar.u = (in.swiggy.android.discovery.reorder.p) eVar2.get();
                fVar.v = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 2:
                in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = (in.swiggy.android.restaurantlistingpage.repeatitems.g) obj;
                gVar.f62881i = (in.swiggy.android.analytics.interfaces.a) eVar14.get();
                gVar.f62882j = (in.swiggy.android.mvvm.services.k) eVar13.get();
                gVar.f62883k = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                gVar.f62884l = (ICartServiceProvider) eVar11.get();
                gVar.n = (in.swiggy.android.commonsui.utils.dls.j) eVar10.get();
                gVar.o = (in.swiggy.android.commonsui.utils.dls.i) eVar9.get();
                gVar.p = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                gVar.q = (IFeatureFlags) eVar7.get();
                gVar.r = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar6.get();
                gVar.s = (in.swiggy.android.cartkit.interfaces.a) eVar5.get();
                gVar.t = (in.swiggy.android.listingkit.interfaces.k) eVar4.get();
                gVar.u = (SharedPreferences) eVar3.get();
                gVar.v = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                gVar.w = (in.swiggy.android.dishkit.interfaces.a) eVar.get();
                break;
            case 3:
                in.swiggy.android.searchpagecommons.o oVar = (in.swiggy.android.searchpagecommons.o) obj;
                oVar.w = (in.swiggy.android.analytics.interfaces.a) eVar14.get();
                oVar.x = (SharedPreferences) eVar13.get();
                oVar.y = (in.swiggy.android.apputils.bottombar.d) eVar11.get();
                oVar.z = (in.swiggy.android.searchpagecommons.equitablesearch.analytics.a) eVar10.get();
                oVar.A = (in.swiggy.android.mvvm.services.k) eVar9.get();
                oVar.B = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar7.get();
                oVar.C = (in.swiggy.android.searchcommons.f) eVar6.get();
                oVar.D = (in.swiggy.android.feature.search.screenname.a) eVar5.get();
                oVar.E = (in.swiggy.android.feature.search.modular.provider.a) eVar4.get();
                oVar.F = dagger.internal.b.a(eVar3);
                oVar.G = (IFeatureFlags) eVar2.get();
                oVar.H = (in.swiggy.android.differentialapps.b) eVar.get();
                break;
            default:
                in.swiggy.android.widget.inlineFilters.viewmodels.g gVar2 = (in.swiggy.android.widget.inlineFilters.viewmodels.g) obj;
                gVar2.f73610h = (in.swiggy.android.analytics.interfaces.a) eVar14.get();
                dagger.internal.b.a(eVar13);
                gVar2.f73611i = dagger.internal.b.a(eVar12);
                gVar2.f73612j = dagger.internal.b.a(eVar11);
                gVar2.f73613k = dagger.internal.b.a(eVar10);
                gVar2.f73614l = dagger.internal.b.a(eVar9);
                dagger.internal.b.a(eVar8);
                dagger.internal.b.a(eVar7);
                gVar2.f73615m = dagger.internal.b.a(eVar6);
                gVar2.n = dagger.internal.b.a(eVar5);
                gVar2.p = (dagger.b) eVar4.get();
                gVar2.q = (dagger.b) eVar3.get();
                gVar2.r = (IFeatureFlags) eVar2.get();
                gVar2.o = (in.swiggy.android.commonsui.lifecycle.a) eVar.get();
                break;
        }
    }
}
