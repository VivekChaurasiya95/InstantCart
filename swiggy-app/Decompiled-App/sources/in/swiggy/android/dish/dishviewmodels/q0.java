package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43663a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43671j;

    public /* synthetic */ q0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, int i2) {
        this.f43663a = i2;
        this.b = eVar;
        this.f43664c = eVar2;
        this.f43665d = eVar3;
        this.f43666e = eVar4;
        this.f43667f = eVar5;
        this.f43668g = eVar6;
        this.f43669h = eVar7;
        this.f43670i = eVar8;
        this.f43671j = eVar9;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43663a;
        dagger.internal.e eVar = this.f43671j;
        dagger.internal.e eVar2 = this.f43670i;
        dagger.internal.e eVar3 = this.f43669h;
        dagger.internal.e eVar4 = this.f43668g;
        dagger.internal.e eVar5 = this.f43667f;
        dagger.internal.e eVar6 = this.f43666e;
        dagger.internal.e eVar7 = this.f43665d;
        dagger.internal.e eVar8 = this.f43664c;
        dagger.internal.e eVar9 = this.b;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj;
                p0Var.f43644g = (in.swiggy.android.mvvm.services.k) eVar9.get();
                p0Var.f43645h = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                p0Var.f43646i = (in.swiggy.android.dish.impl.a) eVar7.get();
                p0Var.f43647j = (SharedPreferences) eVar6.get();
                p0Var.f43650m = (in.swiggy.android.analytics.interfaces.a) eVar5.get();
                p0Var.n = (in.swiggy.android.commons.utils.a) eVar4.get();
                p0Var.o = (in.swiggy.android.differentialapps.b) eVar3.get();
                p0Var.p = (IFeatureFlags) eVar2.get();
                p0Var.q = (in.swiggy.android.repositories.interfaces.a) eVar.get();
                break;
            case 1:
                in.swiggy.android.feature.print.viewmodels.p pVar = (in.swiggy.android.feature.print.viewmodels.p) obj;
                pVar.f49820e = (in.swiggy.android.feature.print.d) eVar9.get();
                pVar.f49821f = (in.swiggy.android.commons.utils.a) eVar8.get();
                pVar.f49822g = (SharedPreferences) eVar7.get();
                pVar.f49823h = (in.swiggy.android.listingkit.interfaces.k) eVar6.get();
                pVar.f49824i = (in.swiggy.android.imCart.y) eVar5.get();
                pVar.f49825j = (IFeatureFlags) eVar4.get();
                pVar.f49826k = (in.swiggy.android.mvvm.services.k) eVar2.get();
                pVar.f49827l = (in.swiggy.android.feature.print.b) eVar.get();
                break;
            case 2:
                in.swiggy.android.feature.search.instamart.h hVar = (in.swiggy.android.feature.search.instamart.h) obj;
                hVar.f50412e = (in.swiggy.android.mvvm.services.k) eVar9.get();
                hVar.f50413f = (IInstamartCartOperationsService) eVar8.get();
                hVar.f50414g = (in.swiggy.android.analytics.interfaces.a) eVar7.get();
                hVar.f50415h = (in.swiggy.android.listingkit.interfaces.k) eVar6.get();
                hVar.f50416i = (in.swiggy.android.commons.utils.contextservice.c) eVar5.get();
                hVar.f50417j = (SharedPreferences) eVar3.get();
                break;
            case 3:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b bVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b) obj;
                bVar.q = (in.swiggy.android.dynamicwidget.common.theme.d) eVar9.get();
                bVar.r = (dagger.b) eVar8.get();
                bVar.s = (in.swiggy.android.commonsui.utils.dls.j) eVar7.get();
                bVar.t = (in.swiggy.android.commonsui.utils.dls.i) eVar6.get();
                bVar.u = (in.swiggy.android.mvvm.services.k) eVar5.get();
                bVar.v = (in.swiggy.android.commons.utils.contextservice.c) eVar4.get();
                bVar.w = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                bVar.x = (in.swiggy.android.apputils.d0) eVar2.get();
                bVar.z = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 4:
                in.swiggy.android.mxn.menu.c cVar = (in.swiggy.android.mxn.menu.c) obj;
                cVar.f60005i = (io.reactivex.internal.disposables.a) eVar9.get();
                cVar.f60006j = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                cVar.f60007k = (in.swiggy.android.mvvm.services.k) eVar7.get();
                cVar.f60008l = (in.swiggy.android.mndutils.interfaces.p) eVar6.get();
                cVar.f60009m = (dagger.b) eVar5.get();
                cVar.n = (dagger.b) eVar4.get();
                cVar.o = (in.swiggy.android.differentialapps.b) eVar3.get();
                cVar.p = (in.swiggy.android.mxn.grid.nativemxn.j) eVar2.get();
                cVar.q = dagger.internal.b.a(eVar);
                break;
            case 5:
                in.swiggy.android.widget.clustercard.itemwidget.z zVar = (in.swiggy.android.widget.clustercard.itemwidget.z) obj;
                zVar.x1 = (Set) eVar9.get();
                zVar.y1 = dagger.internal.b.a(eVar8);
                zVar.A1 = dagger.internal.b.a(eVar7);
                zVar.C1 = dagger.internal.b.a(eVar6);
                zVar.T1 = dagger.internal.b.a(eVar5);
                zVar.U1 = dagger.internal.b.a(eVar4);
                zVar.V1 = (dagger.b) eVar3.get();
                zVar.W1 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) eVar2.get();
                zVar.X1 = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                break;
            default:
                in.swiggy.android.widget.grid.rxcards.similar.b bVar2 = (in.swiggy.android.widget.grid.rxcards.similar.b) obj;
                bVar2.r = (in.swiggy.android.repositories.interfaces.b) eVar9.get();
                bVar2.s = (SharedPreferences) eVar8.get();
                bVar2.t = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar6.get();
                bVar2.u = (in.swiggy.android.commonsui.utils.dls.j) eVar5.get();
                bVar2.v = (in.swiggy.android.commonsui.utils.dls.i) eVar4.get();
                bVar2.w = (IFeatureFlags) eVar3.get();
                bVar2.y = (dagger.b) eVar2.get();
                bVar2.x = (Map) eVar.get();
                break;
        }
    }
}
