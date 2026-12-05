package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.dagger.l3;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f58065a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f58066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f58067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f58068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l3 f58069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f58070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f58071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f58072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f58073j;

    public b0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.a aVar, v1 v1Var, l3 l3Var, dagger.internal.e eVar4, dagger.internal.e eVar5, v1 v1Var2, dagger.internal.e eVar6) {
        this.f58065a = eVar;
        this.b = eVar2;
        this.f58066c = eVar3;
        this.f58067d = aVar;
        this.f58068e = v1Var;
        this.f58069f = l3Var;
        this.f58070g = eVar4;
        this.f58071h = eVar5;
        this.f58072i = v1Var2;
        this.f58073j = eVar6;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.f57990d = (io.reactivex.processors.a) this.f58065a.get();
        a0Var.f57991e = (io.reactivex.processors.a) this.b.get();
        a0Var.f57992f = (io.reactivex.processors.a) this.f58066c.get();
        a0Var.f57993g = dagger.internal.b.a(this.f58067d);
        a0Var.f57994h = dagger.internal.b.a(this.f58068e);
        a0Var.f57995i = dagger.internal.b.a(this.f58069f);
        a0Var.f57996j = dagger.internal.b.a(this.f58070g);
        a0Var.f57997k = (in.swiggy.android.commoninterfaces.f) this.f58071h.get();
        a0Var.f57998l = (in.swiggy.android.commonsui.utils.dls.i) this.f58072i.get();
        a0Var.f57999m = dagger.internal.b.a(this.f58073j);
    }
}
