package in.swiggy.android.feature.collection;

import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48140a = 2;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f48141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f48142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f48143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.c f48144f;

    public o0(dagger.internal.a aVar, dagger.internal.c cVar, dagger.internal.e eVar, dagger.internal.e eVar2, v1 v1Var) {
        this.b = aVar;
        this.f48141c = v1Var;
        this.f48144f = cVar;
        this.f48142d = eVar;
        this.f48143e = eVar2;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f48140a;
        dagger.internal.e eVar = this.f48143e;
        dagger.internal.e eVar2 = this.f48142d;
        dagger.internal.c cVar = this.f48144f;
        dagger.internal.e eVar3 = this.f48141c;
        dagger.internal.e eVar4 = this.b;
        switch (i2) {
            case 0:
                n0 n0Var = (n0) obj;
                n0Var.f48081f = (dagger.b) cVar.f27364a;
                n0Var.f48082g = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar4.get();
                n0Var.f48083h = (in.swiggy.android.mvvm.services.k) eVar3.get();
                n0Var.f48084i = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                n0Var.f48085j = (in.swiggy.android.commonsui.utils.dls.j) eVar.get();
                break;
            case 1:
                in.swiggy.android.mxn.feature.dineout.entityTile.d dVar = (in.swiggy.android.mxn.feature.dineout.entityTile.d) obj;
                dVar.f58487f = (in.swiggy.android.apputils.d0) eVar4.get();
                dVar.f58488g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                dVar.f58489h = (dagger.b) eVar2.get();
                dVar.f58490i = (dagger.b) eVar.get();
                dVar.f58491j = (dagger.b) cVar.f27364a;
                break;
            default:
                in.swiggy.android.searchresults.categories.a aVar = (in.swiggy.android.searchresults.categories.a) obj;
                aVar.f63963e = (in.swiggy.android.analytics.interfaces.a) eVar4.get();
                aVar.f63964f = (dagger.b) cVar.f27364a;
                aVar.f63965g = (in.swiggy.android.searchcommons.f) eVar2.get();
                aVar.f63966h = (in.swiggy.android.feature.search.modular.provider.a) eVar.get();
                break;
        }
    }

    public o0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.c cVar) {
        this.b = eVar;
        this.f48141c = eVar2;
        this.f48142d = eVar3;
        this.f48143e = eVar4;
        this.f48144f = cVar;
    }

    public o0(dagger.internal.c cVar, dagger.internal.a aVar, v1 v1Var, v1 v1Var2, v1 v1Var3) {
        this.f48144f = cVar;
        this.b = aVar;
        this.f48141c = v1Var;
        this.f48142d = v1Var2;
        this.f48143e = v1Var3;
    }
}
