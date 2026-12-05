package in.swiggy.android.dash.timeline.list.viewModel;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41155a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f41156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f41157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f41158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f41159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f41160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f41161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f41162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f41163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f41164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f41165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f41166m;

    public /* synthetic */ n(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, int i2) {
        this.f41155a = i2;
        this.b = eVar;
        this.f41156c = eVar2;
        this.f41157d = eVar3;
        this.f41158e = eVar4;
        this.f41159f = eVar5;
        this.f41160g = eVar6;
        this.f41161h = eVar7;
        this.f41162i = eVar8;
        this.f41163j = eVar9;
        this.f41164k = eVar10;
        this.f41165l = eVar11;
        this.f41166m = eVar12;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f41155a;
        dagger.internal.e eVar = this.f41166m;
        dagger.internal.e eVar2 = this.f41165l;
        dagger.internal.e eVar3 = this.f41164k;
        dagger.internal.e eVar4 = this.f41163j;
        dagger.internal.e eVar5 = this.f41162i;
        dagger.internal.e eVar6 = this.f41161h;
        dagger.internal.e eVar7 = this.f41160g;
        dagger.internal.e eVar8 = this.f41159f;
        dagger.internal.e eVar9 = this.f41158e;
        dagger.internal.e eVar10 = this.f41157d;
        dagger.internal.e eVar11 = this.f41156c;
        dagger.internal.e eVar12 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                mVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar12.get();
                mVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                mVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar9.get();
                mVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar8.get();
                mVar.I = (in.swiggy.android.dash.tracking.map.a) eVar7.get();
                mVar.J = (in.swiggy.android.dash.timeline.k) eVar6.get();
                mVar.K = (in.swiggy.android.commons.utils.a) eVar5.get();
                mVar.L = (in.swiggy.android.repositories.interfaces.a) eVar4.get();
                mVar.M = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                mVar.N = (in.swiggy.android.tejas.feature.statusupdate.a) eVar2.get();
                break;
            case 1:
                in.swiggy.android.discovery.viewmodels.n nVar = (in.swiggy.android.discovery.viewmodels.n) obj;
                nVar.u = (in.swiggy.android.commons.utils.a) eVar12.get();
                nVar.v = (in.swiggy.android.analytics.interfaces.a) eVar11.get();
                nVar.w = (in.swiggy.android.repositories.interfaces.b) eVar10.get();
                nVar.x = (in.swiggy.android.mvvm.services.k) eVar9.get();
                nVar.y = (IFeatureFlags) eVar8.get();
                nVar.z = (in.swiggy.android.instamart.repository.k) eVar7.get();
                dagger.internal.b.a(eVar6);
                nVar.A = dagger.internal.b.a(eVar5);
                nVar.B = dagger.internal.b.a(eVar4);
                dagger.internal.b.a(eVar3);
                nVar.C = dagger.internal.b.a(eVar2);
                nVar.D = (c0) eVar.get();
                break;
            case 2:
                in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) obj;
                dVar.f46819e = (in.swiggy.android.commonsui.utils.dls.j) eVar12.get();
                dVar.f46820f = (in.swiggy.android.commonsui.utils.dls.i) eVar11.get();
                dVar.f46821g = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.a) eVar10.get();
                dVar.f46822h = (in.swiggy.android.discovery.services.d) eVar9.get();
                dVar.f46823i = (in.swiggy.android.listingkit.interfaces.k) eVar8.get();
                dVar.f46824j = (SharedPreferences) eVar7.get();
                dVar.f46825k = (in.swiggy.android.repositories.interfaces.a) eVar6.get();
                dVar.f46826l = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                dVar.f46827m = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                dVar.n = (in.swiggy.android.mvvm.services.k) eVar3.get();
                dVar.o = (d0) eVar2.get();
                dVar.p = (in.swiggy.android.mndutils.interfaces.p) eVar.get();
                break;
            case 3:
                in.swiggy.android.instamart_widgets.oos.c cVar = (in.swiggy.android.instamart_widgets.oos.c) obj;
                cVar.f54738l = (in.swiggy.android.commonsui.utils.dls.j) eVar12.get();
                cVar.f54739m = (in.swiggy.android.commons.utils.contextservice.c) eVar11.get();
                cVar.n = (in.swiggy.android.listingkit.interfaces.k) eVar10.get();
                cVar.o = (in.swiggy.android.imCart.y) eVar9.get();
                cVar.p = (SharedPreferences) eVar8.get();
                cVar.q = (in.swiggy.android.analytics.interfaces.a) eVar7.get();
                cVar.r = (in.swiggy.android.instamart.repository.g) eVar6.get();
                cVar.s = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) eVar5.get();
                cVar.t = (in.swiggy.android.gridsectionfactory.view.a) eVar4.get();
                cVar.w = dagger.internal.b.a(eVar3);
                cVar.u = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                cVar.v = (in.swiggy.android.commonsui.lifecycle.a) eVar.get();
                break;
            case 4:
                in.swiggy.android.searchcommons.tabs.n nVar2 = (in.swiggy.android.searchcommons.tabs.n) obj;
                nVar2.f63568f = (in.swiggy.android.analytics.impl.a) eVar12.get();
                nVar2.f63569g = (SharedPreferences) eVar11.get();
                nVar2.f63570h = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                nVar2.f63571i = (in.swiggy.android.mvvm.services.k) eVar8.get();
                nVar2.f63572j = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                nVar2.f63573k = (dagger.b) eVar6.get();
                nVar2.f63574l = (dagger.b) eVar5.get();
                nVar2.f63575m = (dagger.b) eVar4.get();
                nVar2.n = (io.reactivex.processors.c) eVar3.get();
                nVar2.o = (in.swiggy.android.commons.utils.a) eVar2.get();
                nVar2.p = (IFeatureFlags) eVar.get();
                break;
            default:
                in.swiggy.android.widget.grid.rxcards.a aVar = (in.swiggy.android.widget.grid.rxcards.a) obj;
                aVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                aVar.p = (in.swiggy.android.mvvm.services.k) eVar11.get();
                aVar.q = (in.swiggy.android.analytics.interfaces.a) eVar10.get();
                aVar.r = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                aVar.s = (SharedPreferences) eVar7.get();
                aVar.t = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar6.get();
                aVar.u = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                aVar.v = (in.swiggy.android.commonsui.utils.dls.i) eVar4.get();
                aVar.w = (IFeatureFlags) eVar3.get();
                aVar.y = (dagger.b) eVar2.get();
                aVar.x = (Map) eVar.get();
                break;
        }
    }
}
