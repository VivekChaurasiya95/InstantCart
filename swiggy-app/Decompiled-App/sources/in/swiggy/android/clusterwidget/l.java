package in.swiggy.android.clusterwidget;

import android.app.Application;
import android.content.SharedPreferences;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.viewmodels.v;
import in.swiggy.android.imCart.y;
import in.swiggy.android.menu.header.p0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31205a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f31206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f31207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f31208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f31209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f31210g;

    public /* synthetic */ l(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, int i2) {
        this.f31205a = i2;
        this.b = eVar;
        this.f31206c = eVar2;
        this.f31207d = eVar3;
        this.f31208e = eVar4;
        this.f31209f = eVar5;
        this.f31210g = eVar6;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f31205a;
        dagger.internal.e eVar = this.f31210g;
        dagger.internal.e eVar2 = this.f31209f;
        dagger.internal.e eVar3 = this.f31208e;
        dagger.internal.e eVar4 = this.f31207d;
        dagger.internal.e eVar5 = this.f31206c;
        dagger.internal.e eVar6 = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                kVar.p = (d0) eVar6.get();
                kVar.q = (in.swiggy.android.cappingsdk.b) eVar5.get();
                kVar.r = dagger.internal.b.a(eVar4);
                kVar.s = dagger.internal.b.a(eVar3);
                kVar.t = dagger.internal.b.a(eVar2);
                kVar.u = dagger.internal.b.a(eVar);
                break;
            case 1:
                in.swiggy.android.dash.timeline.list.viewModel.p pVar = (in.swiggy.android.dash.timeline.list.viewModel.p) obj;
                pVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar6.get();
                pVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                pVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar3.get();
                pVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar2.get();
                pVar.D = (in.swiggy.android.dash.timeline.k) eVar.get();
                break;
            case 2:
                in.swiggy.android.dash.timeline.list.viewModel.r rVar = (in.swiggy.android.dash.timeline.list.viewModel.r) obj;
                rVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar6.get();
                rVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                rVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar3.get();
                rVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar2.get();
                rVar.E = (in.swiggy.android.dash.timeline.k) eVar.get();
                break;
            case 3:
                in.swiggy.android.discovery.splitpage.f fVar = (in.swiggy.android.discovery.splitpage.f) obj;
                fVar.f42526i = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                fVar.f42527j = (in.swiggy.android.mvvm.services.k) eVar5.get();
                fVar.f42528k = (in.swiggy.android.discovery.services.a) eVar4.get();
                fVar.f42529l = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
                fVar.f42525h = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                break;
            case 4:
                v vVar = (v) obj;
                vVar.f43313k = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                vVar.f43314l = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                vVar.f43315m = (in.swiggy.android.mvvm.services.k) eVar4.get();
                vVar.n = (io.reactivex.d) eVar3.get();
                vVar.o = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                vVar.p = (io.reactivex.internal.disposables.a) eVar.get();
                break;
            case 5:
                in.swiggy.android.dish.dishviewmodels.f fVar2 = (in.swiggy.android.dish.dishviewmodels.f) obj;
                fVar2.f43553h = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                fVar2.f43554i = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                fVar2.f43555j = (in.swiggy.android.commonsui.utils.dls.i) eVar4.get();
                fVar2.f43556k = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                fVar2.f43557l = dagger.internal.b.a(eVar2);
                fVar2.f43558m = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 6:
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) obj;
                aVar.f46860i = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                aVar.f46861j = (in.swiggy.android.listingkit.interfaces.k) eVar4.get();
                aVar.f46862k = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                aVar.f46863l = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 7:
                in.swiggy.android.imOverlay.d dVar = (in.swiggy.android.imOverlay.d) obj;
                dVar.f52535i = dagger.internal.b.a(eVar6);
                dVar.f52536j = dagger.internal.b.a(eVar5);
                dVar.f52537k = dagger.internal.b.a(eVar4);
                dVar.f52538l = dagger.internal.b.a(eVar3);
                dVar.f52539m = dagger.internal.b.a(eVar2);
                dVar.n = (IFeatureFlags) eVar.get();
                break;
            case 8:
                in.swiggy.android.instamart_widgets.pdp.offerpanel.j jVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.j) obj;
                jVar.getClass();
                jVar.f54819g = (in.swiggy.android.mndutils.interfaces.p) eVar5.get();
                jVar.f54820h = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                jVar.f54821i = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                jVar.f54822j = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                break;
            case 9:
                in.swiggy.android.instamart_widgets.userpasswidget.f fVar3 = (in.swiggy.android.instamart_widgets.userpasswidget.f) obj;
                fVar3.f54944l = (in.swiggy.android.commonsui.utils.dls.j) eVar6.get();
                fVar3.f54945m = (y) eVar5.get();
                fVar3.n = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                fVar3.o = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                fVar3.p = (SharedPreferences) eVar2.get();
                fVar3.q = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                break;
            case 10:
                p0 p0Var = (p0) obj;
                p0Var.f55970c = (in.swiggy.android.menu.impl.a) eVar6.get();
                p0Var.f55971d = (in.swiggy.android.mvvm.services.k) eVar5.get();
                p0Var.f55972e = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                p0Var.f55973f = (in.swiggy.android.apputils.configurablerating.b) eVar2.get();
                break;
            case 11:
                in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar = (in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b) obj;
                bVar.f58678i = (d0) eVar6.get();
                bVar.f58679j = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                bVar.f58680k = (in.swiggy.android.commonsui.utils.dls.i) eVar4.get();
                bVar.f58681l = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                bVar.f58682m = (in.swiggy.android.mvvm.services.k) eVar2.get();
                bVar.n = (in.swiggy.android.cappingsdk.b) eVar.get();
                break;
            case 12:
                in.swiggy.android.mxn.feature.discovery.viewmodels.d dVar2 = (in.swiggy.android.mxn.feature.discovery.viewmodels.d) obj;
                dVar2.E = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                dVar2.F = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                dVar2.G = (Application) eVar4.get();
                dVar2.H = (in.swiggy.android.mvvm.services.k) eVar3.get();
                dVar2.I = (in.swiggy.android.cappingsdk.b) eVar2.get();
                dVar2.J = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 13:
                in.swiggy.android.mxn.instamart.pathways.d dVar3 = (in.swiggy.android.mxn.instamart.pathways.d) obj;
                dVar3.f59904j = (in.swiggy.android.mvvm.services.k) eVar6.get();
                dVar3.f59905k = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                dVar3.f59906l = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                dVar3.f59907m = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                dVar3.n = (io.reactivex.d) eVar.get();
                break;
            case 14:
                in.swiggy.android.mxn.instamart.shoppingList.listing.f fVar4 = (in.swiggy.android.mxn.instamart.shoppingList.listing.f) obj;
                fVar4.f59942e = dagger.internal.b.a(eVar6);
                fVar4.o = dagger.internal.b.a(eVar5);
                fVar4.p = dagger.internal.b.a(eVar4);
                fVar4.q = (String) eVar3.get();
                fVar4.r = dagger.internal.b.a(eVar2);
                fVar4.s = dagger.internal.b.a(eVar);
                break;
            case 15:
                in.swiggy.android.rive.e eVar7 = (in.swiggy.android.rive.e) obj;
                eVar7.getClass();
                eVar7.z = dagger.internal.b.a(eVar5);
                eVar7.A = (io.reactivex.d) eVar4.get();
                eVar7.C = (in.swiggy.android.analytics.newrelic.b) eVar3.get();
                eVar7.D = (in.swiggy.android.commonsui.utils.p) eVar2.get();
                eVar7.E = (IFeatureFlags) eVar.get();
                break;
            case 16:
                in.swiggy.android.searchresults.categories.d dVar4 = (in.swiggy.android.searchresults.categories.d) obj;
                dVar4.f63986e = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                dVar4.f63987f = (in.swiggy.android.mvvm.services.k) eVar5.get();
                dVar4.f63988g = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                dVar4.f63989h = (in.swiggy.android.searchcommons.f) eVar2.get();
                dVar4.f63990i = (in.swiggy.android.feature.search.modular.provider.a) eVar.get();
                break;
            case 17:
                in.swiggy.android.searchresults.didyoumean.a aVar2 = (in.swiggy.android.searchresults.didyoumean.a) obj;
                aVar2.getClass();
                aVar2.f63999c = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                aVar2.f64000d = (in.swiggy.android.mvvm.services.k) eVar4.get();
                aVar2.f64001e = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                aVar2.f64002f = (IFeatureFlags) eVar2.get();
                break;
            case 18:
                in.swiggy.android.searchsuggestion.y yVar = (in.swiggy.android.searchsuggestion.y) obj;
                yVar.f64220d = (in.swiggy.android.mvvm.services.k) eVar6.get();
                yVar.f64221e = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                yVar.f64222f = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                yVar.f64223g = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                yVar.f64224h = (IFeatureFlags) eVar.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.viewmodelfactoryutils.error.e eVar8 = (in.swiggy.android.viewmodelfactoryutils.error.e) obj;
                eVar8.f68400e = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                eVar8.f68401f = (in.swiggy.android.mvvm.services.k) eVar5.get();
                eVar8.f68402g = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                eVar8.f68403h = (SharedPreferences) eVar3.get();
                eVar8.f68404i = (in.swiggy.android.commonsui.view.illustration.o) eVar2.get();
                eVar8.f68405j = (in.swiggy.android.flavour.asset.a) eVar.get();
                break;
            default:
                in.swiggy.android.dash.tracking.n nVar = (in.swiggy.android.dash.tracking.n) obj;
                nVar.z = (in.swiggy.android.analytics.newrelic.b) eVar6.get();
                nVar.A = (dagger.b) eVar5.get();
                nVar.B = (dagger.b) eVar4.get();
                nVar.C = (dagger.b) eVar3.get();
                nVar.D = (dagger.b) eVar2.get();
                nVar.E = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                break;
        }
    }
}
