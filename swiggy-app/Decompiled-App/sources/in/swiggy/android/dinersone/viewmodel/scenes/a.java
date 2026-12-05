package in.swiggy.android.dinersone.viewmodel.scenes;

import in.swiggy.android.doutils.DineoutMnDPage;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dosceneshome.repository.a f41609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f41610e;

    public a(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dosceneshome.repository.a aVar, in.swiggy.koordinates.compass.core.b bVar) {
        cVar.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f41609d = aVar;
        this.f41610e = bVar;
    }

    public final n R3() {
        in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f41610e).f85010f.getValue()).f84864a;
        String pageName = DineoutMnDPage.DINEOUT_MND_ONBOARDING.getPageName();
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        in.swiggy.android.dosceneshome.repository.a aVar = this.f41609d;
        aVar.getClass();
        pageName.getClass();
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.f47271c).g();
        in.swiggy.android.dineout.api.b bVar = aVar.f47270a;
        return r.d(r.INSTANCE, zG ? bVar.f(pageName, String.valueOf(d2), String.valueOf(d3), "SCENES_ONBOARDING") : bVar.k(pageName, String.valueOf(d2), String.valueOf(d3), "SCENES_ONBOARDING"), aVar.f47274f, aVar.f47272d, aVar.f47275g, aVar.f47276h, null, 66);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
