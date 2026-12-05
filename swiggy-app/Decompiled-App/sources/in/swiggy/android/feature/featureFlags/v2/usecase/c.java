package in.swiggy.android.feature.featureFlags.v2.usecase;

import dagger.internal.e;
import in.swiggy.android.dagger.l3;

/* JADX INFO: loaded from: classes.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48753a = 1;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f48754c;

    public c(l3 l3Var, e eVar) {
        this.f48754c = l3Var;
        this.b = eVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f48753a;
        e eVar = this.f48754c;
        e eVar2 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                bVar.f48747h = dagger.internal.b.a((l3) eVar);
                bVar.f48748i = dagger.internal.b.a(eVar2);
                break;
            default:
                in.swiggy.android.logging.listing.a aVar = (in.swiggy.android.logging.listing.a) obj;
                aVar.b = dagger.internal.b.a(eVar2);
                aVar.f55575c = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
        }
    }

    public c(e eVar, e eVar2) {
        this.b = eVar;
        this.f48754c = eVar2;
    }
}
