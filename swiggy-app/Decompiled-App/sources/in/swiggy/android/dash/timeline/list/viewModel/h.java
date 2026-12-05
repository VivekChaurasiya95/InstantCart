package in.swiggy.android.dash.timeline.list.viewModel;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.menucommons.datamodel.h1;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41146a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f41147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f41148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f41149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f41150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f41151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f41152h;

    public /* synthetic */ h(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, int i2) {
        this.f41146a = i2;
        this.b = eVar;
        this.f41147c = eVar2;
        this.f41148d = eVar3;
        this.f41149e = eVar4;
        this.f41150f = eVar5;
        this.f41151g = eVar6;
        this.f41152h = eVar7;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f41146a;
        dagger.internal.e eVar = this.f41152h;
        dagger.internal.e eVar2 = this.f41151g;
        dagger.internal.e eVar3 = this.f41150f;
        dagger.internal.e eVar4 = this.f41149e;
        dagger.internal.e eVar5 = this.f41148d;
        dagger.internal.e eVar6 = this.f41147c;
        dagger.internal.e eVar7 = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj;
                gVar.getClass();
                gVar.f41141i = (in.swiggy.android.tejas.feature.statusupdate.a) eVar5.get();
                gVar.f41142j = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                gVar.f41143k = (in.swiggy.android.mvvm.services.k) eVar3.get();
                break;
            case 1:
                w wVar = (w) obj;
                wVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar7.get();
                wVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                wVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar4.get();
                wVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                wVar.F = (in.swiggy.android.dash.timeline.k) eVar2.get();
                wVar.G = (dagger.b) eVar.get();
                break;
            case 2:
                in.swiggy.android.discovery.splitpage.i iVar = (in.swiggy.android.discovery.splitpage.i) obj;
                iVar.t = (in.swiggy.android.discovery.services.a) eVar7.get();
                iVar.u = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                iVar.v = (d0) eVar5.get();
                iVar.w = (IFeatureFlags) eVar4.get();
                iVar.x = dagger.internal.b.a(eVar3);
                iVar.y = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                iVar.z = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 3:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g gVar2 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g) obj;
                gVar2.b = (in.swiggy.android.analytics.interfaces.a) eVar7.get();
                gVar2.f45760c = (in.swiggy.android.analytics.newrelic.b) eVar6.get();
                gVar2.f45788h = (in.swiggy.android.repositories.interfaces.a) eVar5.get();
                gVar2.f45793m = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                gVar2.n = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                gVar2.o = (in.swiggy.android.discovery.services.b) eVar2.get();
                gVar2.p = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 4:
                in.swiggy.android.dodigitalmenu.viewmodel.r rVar = (in.swiggy.android.dodigitalmenu.viewmodel.r) obj;
                rVar.f46481g = (in.swiggy.android.mvvm.services.k) eVar7.get();
                rVar.f46482h = (io.reactivex.internal.disposables.a) eVar5.get();
                rVar.f46483i = (IFeatureFlags) eVar4.get();
                break;
            case 5:
                in.swiggy.android.instamart_widgets.instamartfeedback.b bVar = (in.swiggy.android.instamart_widgets.instamartfeedback.b) obj;
                bVar.f54678g = (in.swiggy.android.mvvm.services.k) eVar7.get();
                bVar.f54679h = (in.swiggy.android.commonsui.utils.dls.j) eVar4.get();
                bVar.f54680i = (in.swiggy.android.instamart.repository.k) eVar3.get();
                bVar.f54681j = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                bVar.f54682k = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 6:
                in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) obj;
                hVar.n = (in.swiggy.android.mvvm.services.k) eVar7.get();
                hVar.o = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                hVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                hVar.q = dagger.internal.b.a(eVar4);
                hVar.r = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                hVar.s = (h1) eVar2.get();
                hVar.Y = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 7:
                in.swiggy.android.mxn.feature.container.f fVar = (in.swiggy.android.mxn.feature.container.f) obj;
                fVar.b = (in.swiggy.android.commonsui.utils.dls.j) eVar7.get();
                fVar.f58446c = (in.swiggy.android.commonsui.utils.dls.i) eVar6.get();
                fVar.f58447d = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                fVar.f58448e = (in.swiggy.android.mvvm.services.k) eVar4.get();
                fVar.f58449f = (SharedPreferences) eVar3.get();
                fVar.f58450g = dagger.internal.b.a(eVar2);
                fVar.f58451h = (in.swiggy.android.mxn.grid.nativemxn.j) eVar.get();
                break;
            case 8:
                in.swiggy.android.mxn.feature.home.offer.d dVar = (in.swiggy.android.mxn.feature.home.offer.d) obj;
                dVar.z = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                dVar.A = (in.swiggy.android.mvvm.services.k) eVar6.get();
                dVar.B = (SharedPreferences) eVar5.get();
                dVar.E = (in.swiggy.android.instamart.repository.k) eVar4.get();
                dVar.F = dagger.internal.b.a(eVar3);
                dVar.C = (in.swiggy.android.mxn.feature.home.offer.f) eVar2.get();
                dVar.D = (in.swiggy.android.menu.impl.a) eVar.get();
                break;
            case 9:
                in.swiggy.android.searchlanding.pmm.b bVar2 = (in.swiggy.android.searchlanding.pmm.b) obj;
                bVar2.f63701a = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                bVar2.b = (in.swiggy.android.mvvm.services.k) eVar6.get();
                bVar2.f63702c = (SharedPreferences) eVar4.get();
                bVar2.f63703d = (in.swiggy.android.analytics.newrelic.b) eVar2.get();
                bVar2.f63704e = (in.swiggy.android.cappingsdk.b) eVar.get();
                break;
            default:
                in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj;
                d0Var.p = (c0) eVar7.get();
                d0Var.p0 = (String) eVar6.get();
                d0Var.A0 = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                d0Var.C0 = (SharedPreferences) eVar4.get();
                d0Var.c1 = dagger.internal.b.a(eVar3);
                d0Var.e1 = (c0) eVar2.get();
                d0Var.g1 = (c0) eVar.get();
                break;
        }
    }
}
