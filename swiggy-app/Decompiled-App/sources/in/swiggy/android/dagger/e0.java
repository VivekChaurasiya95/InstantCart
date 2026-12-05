package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.util.Optional;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39498a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f39500d;

    public /* synthetic */ e0(int i2, dagger.android.b bVar, w1 w1Var, Object obj) {
        this.f39498a = i2;
        this.b = w1Var;
        this.f39499c = obj;
        this.f39500d = bVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39498a;
        Object obj = this.f39499c;
        w1 w1Var = this.b;
        dagger.android.b bVar = this.f39500d;
        switch (i2) {
            case 0:
                in.swiggy.android.imCart.customisation.viewModel.i iVar = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((g1) obj).X.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar.f52186k = dagger.internal.b.a(((r) bVar).b.Y);
                return iVar;
            case 1:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((g1) obj).X.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var2 = (w1) ((s) bVar).b;
                cVar.f59823h = dagger.internal.b.a(w1Var2.f40459d);
                cVar.f59824i = dagger.internal.b.a(w1Var2.E3);
                cVar.f59825j = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                return cVar;
            case 2:
                in.swiggy.android.imCart.customisation.viewModel.i iVar2 = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((m3) obj).o2.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar2.f52186k = dagger.internal.b.a(((c1) bVar).b.Y);
                return iVar2;
            case 3:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar2 = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((m3) obj).o2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var3 = (w1) ((s) bVar).b;
                cVar2.f59823h = dagger.internal.b.a(w1Var3.f40459d);
                cVar2.f59824i = dagger.internal.b.a(w1Var3.E3);
                cVar2.f59825j = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return cVar2;
            case 4:
                in.swiggy.android.imCart.customisation.viewModel.i iVar3 = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((s3) obj).s.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar3.f52186k = dagger.internal.b.a(((w1) ((o3) bVar).b).Y);
                return iVar3;
            case 5:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar3 = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((u2) obj).f40370i.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var4 = (w1) ((s) bVar).b;
                cVar3.f59823h = dagger.internal.b.a(w1Var4.f40459d);
                cVar3.f59824i = dagger.internal.b.a(w1Var4.E3);
                cVar3.f59825j = (in.swiggy.android.apputils.d0) w1Var4.l3.get();
                return cVar3;
            case 6:
                w1 w1Var5 = (w1) ((s) bVar).b;
                v2 v2Var = (v2) obj;
                in.swiggy.grouporder.k kVar = new in.swiggy.grouporder.k(new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 0), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 2), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 3), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 1), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) v2Var.f40414c.v3.get(), 5), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) v2Var.q0.get(), (ICartServiceProvider) v2Var.f40423l.get());
                kVar.v = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                kVar.w = (IMroCartService) w1Var5.p0.get();
                kVar.x = dagger.internal.b.a(w1Var5.P);
                kVar.y = (com.google.android.exoplayer2.r) w1Var5.n9.get();
                kVar.z = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                return kVar;
            case 7:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar4 = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((v2) obj).D.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var6 = (w1) ((s) bVar).b;
                cVar4.f59823h = dagger.internal.b.a(w1Var6.f40459d);
                cVar4.f59824i = dagger.internal.b.a(w1Var6.E3);
                cVar4.f59825j = (in.swiggy.android.apputils.d0) w1Var6.l3.get();
                return cVar4;
            case 8:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar5 = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((n4) obj).w.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var7 = (w1) ((s) bVar).b;
                cVar5.f59823h = dagger.internal.b.a(w1Var7.f40459d);
                cVar5.f59824i = dagger.internal.b.a(w1Var7.E3);
                cVar5.f59825j = (in.swiggy.android.apputils.d0) w1Var7.l3.get();
                return cVar5;
            case 9:
                k4 k4Var = (k4) bVar;
                in.swiggy.android.track.v4.viewmodels.a aVar = new in.swiggy.android.track.v4.viewmodels.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.track.v4.repository.e) ((g6) obj).B.get());
                aVar.f67451f = new in.swiggy.android.track.v4.data.orderdetailssummarywidget.transformer.a();
                aVar.f67453h = (String) ((g6) k4Var.b).E.get();
                aVar.f67454i = (in.swiggy.android.analytics.interfaces.a) ((w1) k4Var.f39835c).N.get();
                return aVar;
            case 10:
                in.swiggy.android.imCart.customisation.viewModel.i iVar4 = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((y4) obj).p.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar4.f52186k = dagger.internal.b.a(((w1) ((k4) bVar).f39835c).Y);
                return iVar4;
            case 11:
                a0 a0Var = (a0) bVar;
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar5 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                w1 w1Var8 = (w1) a0Var.b;
                m3 m3Var = (m3) obj;
                in.swiggy.android.feature.rating.viewmodel.f fVar = new in.swiggy.android.feature.rating.viewmodel.f(kVar2, jVar, iVar5, new in.swiggy.android.tejas.rating.usecase.a(new in.swiggy.android.tejas.rating.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.z((Retrofit) w1Var8.i6.get()), new in.swiggy.android.tejas.rating.f(new in.swiggy.android.tejas.generic.a()))), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), Optional.of((in.swiggy.android.services.c) w1Var.Q9.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), dagger.internal.b.a(m3Var.n2), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                fVar.p = (dagger.b) ((dagger.internal.c) a0Var.f39300d).f27364a;
                fVar.q = dagger.internal.b.a(w1Var8.o);
                fVar.r = (IFeatureFlags) w1Var8.f40463h.get();
                return fVar;
            case 12:
                in.swiggy.android.imCart.customisation.viewModel.i iVar6 = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((y0) obj).f40589g.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar6.f52186k = dagger.internal.b.a(((w1) ((k4) bVar).f39835c).Y);
                return iVar6;
            case 13:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar6 = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((y0) obj).f40589g.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                w1 w1Var9 = (w1) ((s) bVar).b;
                cVar6.f59823h = dagger.internal.b.a(w1Var9.f40459d);
                cVar6.f59824i = dagger.internal.b.a(w1Var9.E3);
                cVar6.f59825j = (in.swiggy.android.apputils.d0) w1Var9.l3.get();
                return cVar6;
            case 14:
                in.swiggy.android.imCart.customisation.viewModel.i iVar7 = new in.swiggy.android.imCart.customisation.viewModel.i((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.listingkit.interfaces.k) ((c2) obj).f39385e.get(), dagger.internal.b.a(w1Var.La), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (SharedPreferences) w1Var.I.get());
                iVar7.f52186k = dagger.internal.b.a(((w1) ((k4) bVar).f39835c).Y);
                return iVar7;
            case 15:
                in.swiggy.android.mvvm.viewmodels.location.d dVar = new in.swiggy.android.mvvm.viewmodels.location.d((in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.feature.splash.a) ((m3) obj).U1.get(), dagger.internal.b.a(w1Var.p3), (IFeatureFlags) w1Var.f40463h.get());
                dVar.p = in.swiggy.android.config.e.m();
                w1 w1Var10 = ((c5) bVar).b;
                dVar.r = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                dVar.s = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                dVar.t = (SharedPreferences) w1Var10.f40459d.get();
                dVar.u = (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get();
                dVar.v = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                dVar.w = (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get();
                dVar.x = (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get();
                dVar.y = (in.swiggy.android.swiggylocation.base.a) w1Var10.f40468m.get();
                dVar.Z1 = (in.swiggy.android.cappingsdk.b) w1Var10.U7.get();
                return dVar;
            default:
                c5 c5Var = (c5) bVar;
                in.swiggy.android.splashrevamped.viewmodel.a aVar2 = new in.swiggy.android.splashrevamped.viewmodel.a(dagger.internal.b.a(w1Var.p3), (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.v), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(w1Var.xb), (in.swiggy.android.splashrevamped.b) ((m3) obj).J3.get(), in.swiggy.android.config.e.m(), dagger.internal.b.a(w1Var.s3));
                aVar2.p = in.swiggy.android.config.e.m();
                w1 w1Var11 = c5Var.b;
                aVar2.r = (in.swiggy.koordinates.compass.core.b) w1Var11.v.get();
                aVar2.s = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                aVar2.t = (SharedPreferences) w1Var11.f40459d.get();
                aVar2.u = (in.swiggy.android.analytics.newrelic.b) w1Var11.f40465j.get();
                aVar2.v = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                aVar2.w = (in.swiggy.android.commons.utils.a) w1Var11.f40467l.get();
                aVar2.x = (in.swiggy.android.repositories.interfaces.a) w1Var11.o.get();
                aVar2.y = (in.swiggy.android.swiggylocation.base.a) w1Var11.f40468m.get();
                aVar2.L = (in.swiggy.android.splashcommon.b) ((m3) c5Var.f39410d).C1.get();
                aVar2.M = dagger.internal.b.a(w1Var11.f40467l);
                aVar2.Y = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                aVar2.Z = (in.swiggy.android.commonsui.utils.dls.j) w1Var11.K7.get();
                return aVar2;
        }
    }
}
