package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel;

/* JADX INFO: loaded from: classes4.dex */
public final class l5 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39895a;
    public final dagger.android.b b;

    public /* synthetic */ l5(dagger.android.b bVar, int i2) {
        this.f39895a = i2;
        this.b = bVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39895a;
        dagger.android.b bVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.imCart.halfcard.flashSale.d dVar = new in.swiggy.android.imCart.halfcard.flashSale.d();
                w1 w1Var = (w1) ((k4) bVar).f39835c;
                dVar.f52350d = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dVar.f52351e = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                dVar.f52352f = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                dVar.f52353g = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                dVar.f52354h = (IFeatureFlags) w1Var.f40463h.get();
                return dVar;
            case 1:
                a0 a0Var = (a0) bVar;
                in.swiggy.android.dish.customisation.viewmodels.g gVar = new in.swiggy.android.dish.customisation.viewmodels.g();
                w1 w1Var2 = (w1) a0Var.b;
                gVar.f43432d = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                gVar.f43433e = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                gVar.f43434f = (dagger.b) ((dagger.internal.c) a0Var.f39300d).f27364a;
                gVar.f43435g = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                gVar.f43436h = (IFeatureFlags) w1Var2.f40463h.get();
                return gVar;
            case 2:
                in.swiggy.android.dish.customisation.viewmodels.s sVar = new in.swiggy.android.dish.customisation.viewmodels.s();
                w1 w1Var3 = (w1) ((k4) bVar).f39835c;
                sVar.Q = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                sVar.R = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                sVar.S = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                sVar.T = (SharedPreferences) w1Var3.f40459d.get();
                sVar.U = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                sVar.V = (IFeatureFlags) w1Var3.f40463h.get();
                sVar.X = (in.swiggy.android.differentialapps.b) w1Var3.s.get();
                sVar.Y = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                return sVar;
            case 3:
                in.swiggy.android.dish.customisation.viewmodels.y yVar = new in.swiggy.android.dish.customisation.viewmodels.y();
                w1 w1Var4 = (w1) ((m5) bVar).b;
                yVar.O = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                yVar.P = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                yVar.Q = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                yVar.R = (IFeatureFlags) w1Var4.f40463h.get();
                yVar.S = (in.swiggy.android.differentialapps.b) w1Var4.s.get();
                yVar.W = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                return yVar;
            case 4:
                in.swiggy.android.dish.customisation.viewmodels.f0 f0Var = new in.swiggy.android.dish.customisation.viewmodels.f0();
                w1 w1Var5 = (w1) ((m5) bVar).b;
                f0Var.P = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                f0Var.Q = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                f0Var.R = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                f0Var.S = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                f0Var.T = (SharedPreferences) w1Var5.f40459d.get();
                f0Var.U = (in.swiggy.android.differentialapps.b) w1Var5.s.get();
                f0Var.V = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                f0Var.W = (in.swiggy.android.apputils.f) w1Var5.H5.get();
                f0Var.X = (IFeatureFlags) w1Var5.f40463h.get();
                return f0Var;
            case 5:
                a0 a0Var2 = (a0) bVar;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = new ShoppingListSearchFragmentViewModel();
                p4 p4Var = (p4) a0Var2.f39299c;
                shoppingListSearchFragmentViewModel.f53253d = (in.swiggy.android.mxn.grid.nativemxn.j) ((q4) p4Var.T2).get();
                shoppingListSearchFragmentViewModel.f53254e = (in.swiggy.android.feature.search.j0) ((q4) p4Var.K2).get();
                shoppingListSearchFragmentViewModel.f53255f = dagger.internal.b.a(p4Var.Z2);
                shoppingListSearchFragmentViewModel.f53256g = (dagger.b) ((dagger.internal.c) a0Var2.f39300d).f27364a;
                w1 w1Var6 = (w1) a0Var2.b;
                shoppingListSearchFragmentViewModel.f53257h = dagger.internal.b.a(w1Var6.N);
                shoppingListSearchFragmentViewModel.f53258i = p4Var.e();
                shoppingListSearchFragmentViewModel.f53259j = (in.swiggy.android.commonsui.lifecycle.a) p4Var.c3.get();
                shoppingListSearchFragmentViewModel.f53260k = dagger.internal.b.a(w1Var6.f40463h);
                return shoppingListSearchFragmentViewModel;
            default:
                m5 m5Var = (m5) bVar;
                w1 w1Var7 = (w1) m5Var.b;
                in.swiggy.android.tejas.deliveryInstructions.usecase.a aVar = new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var7.F(), w1Var7.L(), w1.m0()));
                w1 w1Var8 = ((g6) m5Var.f39999c).f39659c;
                in.swiggy.android.track.addressUpdate.l lVar = new in.swiggy.android.track.addressUpdate.l(aVar, new in.swiggy.android.track.addressUpdate.usecase.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.r(in.swiggy.android.track.addressUpdate.a.a(w1Var8.F0(), (in.swiggy.android.tejas.api.a) w1Var8.F.get())), (in.swiggy.android.repositories.saveablecontexts.g) w1Var7.m3.get(), (IFeatureFlags) w1Var7.f40463h.get()));
                lVar.f66218k = (in.swiggy.koordinates.compass.core.b) w1Var7.v.get();
                lVar.f66219l = (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get();
                lVar.f66220m = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                lVar.n = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                lVar.o = (IFeatureFlags) w1Var7.f40463h.get();
                lVar.p = (in.swiggy.android.swiggylocation.base.a) w1Var7.f40468m.get();
                return lVar;
        }
    }
}
