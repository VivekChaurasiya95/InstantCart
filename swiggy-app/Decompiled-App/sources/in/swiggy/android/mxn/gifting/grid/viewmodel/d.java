package in.swiggy.android.mxn.gifting.grid.viewmodel;

import dagger.internal.e;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59325a = 1;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f59326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f59327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f59328e;

    public d(dagger.internal.c cVar, e eVar, e eVar2, e eVar3) {
        this.f59328e = cVar;
        this.b = eVar;
        this.f59326c = eVar2;
        this.f59327d = eVar3;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f59325a;
        e eVar = this.f59327d;
        e eVar2 = this.f59326c;
        e eVar3 = this.f59328e;
        e eVar4 = this.b;
        switch (i2) {
            case 0:
                ((c) obj).b = (dagger.b) ((dagger.internal.c) eVar3).f27364a;
                break;
            default:
                in.swiggy.android.splashcommon.service.a aVar = (in.swiggy.android.splashcommon.service.a) obj;
                aVar.f64540d = dagger.internal.b.a(eVar4);
                aVar.f64541e = (in.swiggy.android.commoninterfaces.a) ((v1) eVar3).get();
                aVar.f64542f = (in.swiggy.android.deeplink.interfaces.a) eVar2.get();
                aVar.f64543g = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar.get();
                break;
        }
    }

    public d(dagger.internal.a aVar, v1 v1Var, e eVar, dagger.internal.a aVar2) {
        this.b = aVar;
        this.f59328e = v1Var;
        this.f59326c = eVar;
        this.f59327d = aVar2;
    }
}
