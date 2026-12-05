package in.swiggy.android.dovoucher.viewmodels.section;

import dagger.internal.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mxn.grid.viewmodels.h;
import in.swiggy.android.mxn.grid.viewmodels.t;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47564a;
    public final dagger.internal.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f47565c;

    public /* synthetic */ c(dagger.internal.c cVar, e eVar, int i2) {
        this.f47564a = i2;
        this.b = cVar;
        this.f47565c = eVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f47564a;
        dagger.internal.c cVar = this.b;
        e eVar = this.f47565c;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                bVar.f47560a = (dagger.b) eVar.get();
                bVar.b = (dagger.b) cVar.f27364a;
                break;
            case 1:
                ((in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.b) obj).f58658i = (dagger.b) cVar.f27364a;
                break;
            case 2:
                h hVar = (h) obj;
                hVar.z = (dagger.b) cVar.f27364a;
                hVar.A = (io.reactivex.processors.b) eVar.get();
                break;
            case 3:
                t tVar = (t) obj;
                tVar.u = (dagger.b) cVar.f27364a;
                tVar.v = (io.reactivex.processors.b) eVar.get();
                break;
            default:
                in.swiggy.android.mxn.instamart.grid.viewModel.section.a aVar = (in.swiggy.android.mxn.instamart.grid.viewModel.section.a) obj;
                aVar.f59870f = (IFeatureFlags) eVar.get();
                aVar.f59874j = (dagger.b) cVar.f27364a;
                break;
        }
    }

    public /* synthetic */ c(e eVar, dagger.internal.c cVar, int i2) {
        this.f47564a = i2;
        this.f47565c = eVar;
        this.b = cVar;
    }
}
