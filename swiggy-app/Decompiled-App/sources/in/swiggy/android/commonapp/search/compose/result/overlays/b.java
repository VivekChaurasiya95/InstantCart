package in.swiggy.android.commonapp.search.compose.result.overlays;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31615a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f31615a = i2;
        this.b = obj;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f31615a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj2;
                in.swiggy.android.searchresults.categories.d dVar = (in.swiggy.android.searchresults.categories.d) obj;
                dVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = fVar.f31617a;
                aVar.getClass();
                dVar.f63986e = aVar;
                in.swiggy.android.mvvm.services.k kVar = fVar.b;
                kVar.getClass();
                dVar.f63987f = kVar;
                fVar.f31618c.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f31619d;
                cVar.getClass();
                dVar.f63988g = cVar;
                e eVar = fVar.f31626k;
                eVar.getClass();
                dVar.f63989h = eVar;
                in.swiggy.android.feature.search.modular.provider.a aVar2 = fVar.f31620e;
                aVar2.getClass();
                dVar.f63990i = aVar2;
                break;
            default:
                in.swiggy.android.track.mxncards.factories.a aVar3 = (in.swiggy.android.track.mxncards.factories.a) obj2;
                in.swiggy.android.mxn.grid.basevm.f fVar2 = (in.swiggy.android.mxn.grid.basevm.f) obj;
                fVar2.getClass();
                fVar2.S = aVar3.I;
                aVar3.x.injectMembers(fVar2);
                break;
        }
    }
}
