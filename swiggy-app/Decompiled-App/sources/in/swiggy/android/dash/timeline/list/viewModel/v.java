package in.swiggy.android.dash.timeline.list.viewModel;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.l1;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41187a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f41188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f41189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f41190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f41191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f41192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f41193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f41194i;

    public v(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.c cVar, dagger.internal.e eVar7) {
        this.f41187a = 9;
        this.b = eVar;
        this.f41188c = eVar2;
        this.f41189d = eVar3;
        this.f41190e = eVar4;
        this.f41191f = eVar5;
        this.f41192g = eVar6;
        this.f41194i = cVar;
        this.f41193h = eVar7;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f41187a;
        dagger.internal.e eVar = this.f41193h;
        dagger.internal.e eVar2 = this.f41194i;
        dagger.internal.e eVar3 = this.f41192g;
        dagger.internal.e eVar4 = this.f41191f;
        dagger.internal.e eVar5 = this.f41190e;
        dagger.internal.e eVar6 = this.f41189d;
        dagger.internal.e eVar7 = this.f41188c;
        dagger.internal.e eVar8 = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) obj;
                uVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar8.get();
                uVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                uVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar5.get();
                uVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                uVar.G = (in.swiggy.android.dash.tracking.map.a) eVar3.get();
                uVar.H = (in.swiggy.android.dash.timeline.k) eVar.get();
                break;
            case 1:
                l1 l1Var = (l1) obj;
                l1Var.f42878c = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                l1Var.f42879d = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar7.get();
                l1Var.f42880e = (in.swiggy.android.mndutils.b) eVar6.get();
                l1Var.f42881f = (IFeatureFlags) eVar5.get();
                l1Var.f42882g = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                l1Var.f42883h = (in.swiggy.android.mvvm.services.k) eVar3.get();
                l1Var.f42884i = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                l1Var.f42885j = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 2:
                in.swiggy.android.dodineoutwidgets.viewmodels.f fVar = (in.swiggy.android.dodineoutwidgets.viewmodels.f) obj;
                fVar.f46755e = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                fVar.f46756f = (d0) eVar7.get();
                fVar.f46757g = (in.swiggy.android.commonsui.utils.dls.j) eVar6.get();
                fVar.f46758h = (in.swiggy.android.commonsui.utils.dls.i) eVar5.get();
                fVar.f46759i = (in.swiggy.android.mvvm.services.k) eVar4.get();
                fVar.f46760j = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                fVar.f46761k = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                fVar.f46762l = (in.swiggy.android.cappingsdk.b) eVar2.get();
                break;
            case 3:
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e eVar9 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e) obj;
                eVar9.f46879f = (in.swiggy.android.mvvm.services.k) eVar8.get();
                eVar9.f46880g = (in.swiggy.android.commonsui.utils.dls.j) eVar7.get();
                eVar9.f46881h = (in.swiggy.android.commonsui.utils.dls.i) eVar6.get();
                eVar9.f46882i = (in.swiggy.android.listingkit.interfaces.k) eVar5.get();
                eVar9.f46883j = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                eVar9.f46884k = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                eVar9.f46885l = (in.swiggy.android.discovery.services.d) eVar.get();
                eVar9.f46886m = (d0) eVar2.get();
                break;
            case 4:
                in.swiggy.android.dogallery.viewmodels.menu.e eVar10 = (in.swiggy.android.dogallery.viewmodels.menu.e) obj;
                eVar10.f47183d = (in.swiggy.android.commonsui.utils.dls.j) eVar8.get();
                eVar10.f47184e = (d0) eVar6.get();
                eVar10.f47185f = (in.swiggy.android.mvvm.services.k) eVar5.get();
                eVar10.f47186g = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                eVar10.f47187h = (in.swiggy.android.dogallery.viewmodels.menu.c) eVar.get();
                eVar10.f47188i = (in.swiggy.android.discovery.services.d) eVar2.get();
                break;
            case 5:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
                iVar.f58709h = (d0) eVar8.get();
                iVar.f58710i = (in.swiggy.android.mvvm.services.k) eVar7.get();
                iVar.f58711j = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                iVar.f58712k = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                iVar.f58713l = (IFeatureFlags) eVar3.get();
                iVar.f58714m = (in.swiggy.android.apputils.configurablerating.b) eVar.get();
                iVar.n = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                break;
            case 6:
                in.swiggy.android.nux.loginlimit.i iVar2 = (in.swiggy.android.nux.loginlimit.i) obj;
                iVar2.b = (in.swiggy.android.analytics.newrelic.b) eVar8.get();
                iVar2.f12630c = (IFeatureFlags) eVar7.get();
                iVar2.f12631d = (in.swiggy.android.commons.utils.a) eVar6.get();
                iVar2.f60629g = (in.swiggy.android.repositories.interfaces.a) eVar5.get();
                iVar2.f60630h = (in.swiggy.android.navigation.a) eVar4.get();
                iVar2.f60631i = (in.swiggy.android.feature.logout.b) eVar3.get();
                iVar2.f60632j = (in.swiggy.android.commons.ozone.a) eVar.get();
                break;
            case 7:
                in.swiggy.android.searchcommons.tabs.g gVar = (in.swiggy.android.searchcommons.tabs.g) obj;
                gVar.o = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                gVar.p = (in.swiggy.android.mvvm.services.k) eVar7.get();
                gVar.B = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                gVar.C = (in.swiggy.android.instamart.repository.k) eVar.get();
                gVar.E = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                break;
            case 8:
                in.swiggy.android.swiggylynx.b bVar = (in.swiggy.android.swiggylynx.b) obj;
                bVar.f64832d = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                bVar.f64833e = (in.swiggy.koordinates.compass.core.b) eVar7.get();
                break;
            default:
                in.swiggy.android.mxn.gifting.grid.viewmodel.b bVar2 = (in.swiggy.android.mxn.gifting.grid.viewmodel.b) obj;
                bVar2.f59321k = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                bVar2.f59322l = (in.swiggy.android.commonsui.exoplayerpool.c) eVar3.get();
                bVar2.f59323m = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                bVar2.n = (in.swiggy.android.giftingCart.d) eVar.get();
                break;
        }
    }

    public /* synthetic */ v(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, int i2) {
        this.f41187a = i2;
        this.b = eVar;
        this.f41188c = eVar2;
        this.f41189d = eVar3;
        this.f41190e = eVar4;
        this.f41191f = eVar5;
        this.f41192g = eVar6;
        this.f41193h = eVar7;
        this.f41194i = eVar8;
    }
}
