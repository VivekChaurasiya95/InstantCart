package in.swiggy.android.mvvm.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f58087a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f58088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f58089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f58090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f58091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f58092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f58093h;

    public d(v1 v1Var, v1 v1Var2, v1 v1Var3, dagger.internal.e eVar, dagger.internal.a aVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4) {
        this.f58087a = v1Var;
        this.b = v1Var2;
        this.f58088c = v1Var3;
        this.f58089d = eVar;
        this.f58090e = aVar;
        this.f58091f = eVar2;
        this.f58092g = eVar3;
        this.f58093h = eVar4;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        c cVar = (c) obj;
        cVar.f58075c = dagger.internal.b.a(this.f58087a);
        cVar.f58076d = dagger.internal.b.a(this.b);
        cVar.f58077e = (in.swiggy.android.mvvm.services.k) this.f58088c.get();
        cVar.f58078f = (SharedPreferences) this.f58089d.get();
        cVar.f58079g = dagger.internal.b.a(this.f58090e);
        cVar.f58080h = dagger.internal.b.a(this.f58091f);
        cVar.f58081i = dagger.internal.b.a(this.f58092g);
        cVar.f58082j = dagger.internal.b.a(this.f58093h);
    }
}
