package in.swiggy.android.accounts.viewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dagger.v3;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29734a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f29735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f29736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f29737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f29738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f29739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f29740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f29741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f29742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f29743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f29744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f29745m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;

    public /* synthetic */ n(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, int i2) {
        this.f29734a = i2;
        this.b = eVar;
        this.f29735c = eVar2;
        this.f29736d = eVar3;
        this.f29737e = eVar4;
        this.f29738f = eVar5;
        this.f29739g = eVar6;
        this.f29740h = eVar7;
        this.f29741i = eVar8;
        this.f29742j = eVar9;
        this.f29743k = eVar10;
        this.f29744l = eVar11;
        this.f29745m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.u = eVar20;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f29734a;
        dagger.internal.e eVar = this.u;
        dagger.internal.e eVar2 = this.s;
        dagger.internal.e eVar3 = this.t;
        dagger.internal.e eVar4 = this.r;
        dagger.internal.e eVar5 = this.q;
        dagger.internal.e eVar6 = this.p;
        dagger.internal.e eVar7 = this.o;
        dagger.internal.e eVar8 = this.n;
        dagger.internal.e eVar9 = this.f29745m;
        dagger.internal.e eVar10 = this.f29744l;
        dagger.internal.e eVar11 = this.f29743k;
        dagger.internal.e eVar12 = this.f29742j;
        dagger.internal.e eVar13 = this.f29741i;
        dagger.internal.e eVar14 = this.f29740h;
        dagger.internal.e eVar15 = this.f29739g;
        dagger.internal.e eVar16 = this.f29738f;
        dagger.internal.e eVar17 = this.f29737e;
        dagger.internal.e eVar18 = this.f29736d;
        dagger.internal.e eVar19 = this.f29735c;
        dagger.internal.e eVar20 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                mVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar20.get();
                mVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar18.get();
                mVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar16.get();
                mVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar15.get();
                mVar.f30503k = (SharedPreferences) eVar14.get();
                mVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar13.get();
                mVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar12.get();
                mVar.n = (in.swiggy.android.analytics.interfaces.a) eVar11.get();
                mVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                mVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar9.get();
                mVar.q = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                mVar.r = (in.swiggy.android.analytics.impl.a) eVar7.get();
                mVar.s = (in.swiggy.android.analytics.newrelic.b) eVar6.get();
                mVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar5.get();
                mVar.T = (dagger.b) eVar4.get();
                mVar.U = (dagger.b) eVar2.get();
                mVar.V = (ICartServiceProvider) eVar3.get();
                mVar.W = (IMroCartService) eVar.get();
                break;
            case 1:
                in.swiggy.android.foodcart.service.b bVar = (in.swiggy.android.foodcart.service.b) obj;
                bVar.b = (in.swiggy.android.analytics.interfaces.a) eVar20.get();
                bVar.f51248c = (SharedPreferences) eVar19.get();
                bVar.f51249d = (ICartServiceProvider) eVar18.get();
                bVar.f51250e = (IFoodCartMetadataService) eVar17.get();
                bVar.f51251f = (in.swiggy.android.commoninterfaces.a) eVar16.get();
                bVar.f51252g = (in.swiggy.android.menupage.navigator.a) eVar15.get();
                bVar.f51253h = (io.reactivex.processors.c) eVar14.get();
                bVar.f51254i = (io.reactivex.processors.c) eVar13.get();
                bVar.f51255j = (in.swiggy.android.feature.payment.services.interfaces.a) eVar12.get();
                bVar.f51256k = (in.swiggy.android.swiggylynx.state.b) eVar11.get();
                bVar.f51257l = (in.swiggy.android.repositories.saveablecontexts.g) eVar10.get();
                bVar.f51258m = (in.swiggy.koordinates.compass.core.b) eVar9.get();
                bVar.n = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) eVar8.get();
                bVar.o = (in.swiggy.android.analytics.newrelic.b) eVar7.get();
                bVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar6.get();
                break;
            case 2:
                in.swiggy.android.imOverlay.multivariant.viewmodel.o oVar = (in.swiggy.android.imOverlay.multivariant.viewmodel.o) obj;
                oVar.f52637m = dagger.internal.b.a(eVar20);
                oVar.n = dagger.internal.b.a(eVar19);
                oVar.o = dagger.internal.b.a(eVar18);
                oVar.p = dagger.internal.b.a(eVar17);
                oVar.q = dagger.internal.b.a(eVar16);
                oVar.r = dagger.internal.b.a(eVar15);
                dagger.internal.b.a(eVar14);
                oVar.s = dagger.internal.b.a(eVar13);
                oVar.t = (Set) eVar12.get();
                oVar.u = (Set) eVar11.get();
                oVar.v = (Set) eVar10.get();
                oVar.w = (Set) eVar9.get();
                oVar.x = dagger.internal.b.a(eVar8);
                oVar.y = dagger.internal.b.a(eVar7);
                oVar.z = dagger.internal.b.a(eVar6);
                oVar.A = dagger.internal.b.a(eVar5);
                oVar.B = dagger.internal.b.a(eVar4);
                oVar.C = dagger.internal.b.a(eVar2);
                oVar.D = dagger.internal.b.a(eVar3);
                oVar.k0 = dagger.internal.b.a(eVar);
                break;
            case 3:
                in.swiggy.android.widget_grid_dinersone_restaurant.b bVar2 = (in.swiggy.android.widget_grid_dinersone_restaurant.b) obj;
                bVar2.f78996g = (in.swiggy.android.commons.utils.contextservice.c) eVar20.get();
                bVar2.f78997h = (in.swiggy.android.exoplayer.b) eVar19.get();
                bVar2.f78998i = (IFeatureFlags) eVar18.get();
                bVar2.f78999j = (in.swiggy.android.apputils.configurablerating.b) eVar17.get();
                bVar2.f79000k = (in.swiggy.android.repositories.interfaces.a) eVar16.get();
                bVar2.f79001l = (in.swiggy.android.listingkit.interfaces.k) eVar15.get();
                bVar2.n = (io.reactivex.internal.disposables.a) eVar14.get();
                bVar2.o = (in.swiggy.android.commonsui.utils.dls.j) eVar13.get();
                bVar2.p = (in.swiggy.android.commonsui.utils.dls.i) eVar12.get();
                bVar2.q = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) eVar11.get();
                bVar2.r = (in.swiggy.android.mvvm.services.k) eVar10.get();
                bVar2.s = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                bVar2.t = (in.swiggy.android.analytics.impl.a) eVar8.get();
                bVar2.u = (SharedPreferences) eVar7.get();
                bVar2.v = (in.swiggy.android.mndutils.interfaces.p) eVar6.get();
                bVar2.x = (dagger.b) eVar5.get();
                bVar2.y = (io.reactivex.processors.b) eVar4.get();
                bVar2.z = dagger.internal.b.a(eVar2);
                bVar2.f79002m = (in.swiggy.android.listingkit.handlers.a) eVar3.get();
                bVar2.w = (Map) eVar.get();
                break;
            default:
                in.swiggy.android.orderdetails.viewmodel.account.l lVar = (in.swiggy.android.orderdetails.viewmodel.account.l) obj;
                lVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar20.get();
                lVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar18.get();
                lVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar16.get();
                lVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar15.get();
                lVar.f30503k = (SharedPreferences) eVar14.get();
                lVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar13.get();
                lVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar12.get();
                lVar.n = (in.swiggy.android.analytics.interfaces.a) eVar11.get();
                lVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                lVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar9.get();
                lVar.q = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                lVar.r = (in.swiggy.android.analytics.impl.a) eVar7.get();
                lVar.s = (in.swiggy.android.analytics.newrelic.b) eVar6.get();
                lVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar5.get();
                lVar.O = (in.swiggy.android.tejas.feature.order.refund.c) eVar4.get();
                lVar.P = (dagger.b) ((dagger.internal.c) eVar3).f27364a;
                lVar.Q = (in.swiggy.android.differentialapps.b) eVar2.get();
                lVar.R = dagger.internal.b.a((v3) eVar);
                break;
        }
    }

    public n(dagger.internal.e eVar, v1 v1Var, dagger.internal.e eVar2, v1 v1Var2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, v1 v1Var3, v1 v1Var4, dagger.internal.a aVar, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, v1 v1Var5, v1 v1Var6, dagger.internal.c cVar, dagger.internal.e eVar11, v3 v3Var) {
        this.f29734a = 4;
        this.b = eVar;
        this.f29735c = v1Var;
        this.f29736d = eVar2;
        this.f29737e = v1Var2;
        this.f29738f = eVar3;
        this.f29739g = eVar4;
        this.f29740h = eVar5;
        this.f29741i = v1Var3;
        this.f29742j = v1Var4;
        this.f29743k = aVar;
        this.f29744l = eVar6;
        this.f29745m = eVar7;
        this.n = eVar8;
        this.o = eVar9;
        this.p = eVar10;
        this.q = v1Var5;
        this.r = v1Var6;
        this.t = cVar;
        this.s = eVar11;
        this.u = v3Var;
    }
}
