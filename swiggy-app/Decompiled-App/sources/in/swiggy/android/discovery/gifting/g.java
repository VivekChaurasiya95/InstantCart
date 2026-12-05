package in.swiggy.android.discovery.gifting;

import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes.dex */
public final class g implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f41985a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f41986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f41987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f41988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f41989f;

    public g(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.c cVar, dagger.internal.e eVar5) {
        this.f41985a = eVar;
        this.b = eVar2;
        this.f41986c = eVar3;
        this.f41987d = eVar4;
        this.f41988e = cVar;
        this.f41989f = eVar5;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        f fVar = (f) obj;
        fVar.f41980i = (k) this.f41985a.get();
        fVar.f41981j = dagger.internal.b.a(this.b);
        fVar.f41982k = (in.swiggy.android.commoninterfaces.d) this.f41986c.get();
        fVar.f41983l = (in.swiggy.android.analytics.newrelic.b) this.f41987d.get();
        fVar.f41984m = dagger.internal.b.a(this.f41988e);
        fVar.n = dagger.internal.b.a(this.f41989f);
    }
}
