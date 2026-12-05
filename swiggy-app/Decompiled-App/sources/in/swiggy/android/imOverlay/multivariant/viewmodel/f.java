package in.swiggy.android.imOverlay.multivariant.viewmodel;

import in.swiggy.android.dagger.f3;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52604a = 0;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f52605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f52606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f52607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f52608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f52609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f52610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f52611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f52612j;

    public f(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.c cVar) {
        this.b = eVar;
        this.f52605c = eVar2;
        this.f52606d = eVar3;
        this.f52607e = eVar4;
        this.f52608f = eVar5;
        this.f52609g = eVar6;
        this.f52610h = eVar7;
        this.f52611i = eVar8;
        this.f52612j = cVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f52604a;
        dagger.internal.c cVar = this.f52612j;
        dagger.internal.e eVar = this.f52611i;
        dagger.internal.e eVar2 = this.f52610h;
        dagger.internal.e eVar3 = this.f52609g;
        dagger.internal.e eVar4 = this.f52608f;
        dagger.internal.e eVar5 = this.f52607e;
        dagger.internal.e eVar6 = this.f52606d;
        dagger.internal.e eVar7 = this.f52605c;
        dagger.internal.e eVar8 = this.b;
        switch (i2) {
            case 0:
                e eVar9 = (e) obj;
                eVar9.f52599i = dagger.internal.b.a(cVar);
                eVar9.f52600j = dagger.internal.b.a(eVar8);
                eVar9.f52601k = dagger.internal.b.a(eVar7);
                eVar9.f52602l = dagger.internal.b.a(eVar6);
                eVar9.f52603m = dagger.internal.b.a(eVar5);
                eVar9.n = dagger.internal.b.a(eVar4);
                eVar9.o = dagger.internal.b.a(eVar3);
                eVar9.p = dagger.internal.b.a(eVar2);
                eVar9.q = dagger.internal.b.a(eVar);
                break;
            default:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = (in.swiggy.android.viewmodelfactoryutils.error.j) obj;
                jVar.f68422f = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                jVar.f68423g = (in.swiggy.android.mvvm.services.k) eVar7.get();
                jVar.f68424h = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                jVar.f68425i = dagger.internal.b.a(eVar5);
                jVar.f68426j = dagger.internal.b.a(eVar4);
                jVar.f68427k = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                jVar.f68428l = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
                jVar.f68429m = (in.swiggy.android.commonsui.utils.dls.j) eVar.get();
                jVar.n = (dagger.b) cVar.f27364a;
                break;
        }
    }

    public f(dagger.internal.c cVar, dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, v1 v1Var, dagger.internal.a aVar, f3 f3Var) {
        this.f52612j = cVar;
        this.b = eVar;
        this.f52605c = eVar2;
        this.f52606d = eVar3;
        this.f52607e = eVar4;
        this.f52608f = eVar5;
        this.f52609g = v1Var;
        this.f52610h = aVar;
        this.f52611i = f3Var;
    }
}
