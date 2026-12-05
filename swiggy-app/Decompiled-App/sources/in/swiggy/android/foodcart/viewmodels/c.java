package in.swiggy.android.foodcart.viewmodels;

import android.content.SharedPreferences;
import dagger.internal.e;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f51261a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f51262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f51263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f51264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f51265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f51266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f51267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f51268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f51269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f51270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f51271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f51272m;
    public final e n;
    public final e o;
    public final e p;
    public final e q;
    public final e r;
    public final e s;
    public final e t;
    public final e u;
    public final e v;
    public final e w;
    public final dagger.internal.c x;
    public final e y;
    public final e z;

    public c(e eVar, v1 v1Var, e eVar2, v1 v1Var2, e eVar3, e eVar4, e eVar5, v1 v1Var3, v1 v1Var4, dagger.internal.a aVar, e eVar6, e eVar7, e eVar8, e eVar9, e eVar10, v1 v1Var5, v1 v1Var6, v1 v1Var7, e eVar11, e eVar12, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, e eVar13, e eVar14) {
        this.f51261a = eVar;
        this.b = v1Var;
        this.f51262c = eVar2;
        this.f51263d = v1Var2;
        this.f51264e = eVar3;
        this.f51265f = eVar4;
        this.f51266g = eVar5;
        this.f51267h = v1Var3;
        this.f51268i = v1Var4;
        this.f51269j = aVar;
        this.f51270k = eVar6;
        this.f51271l = eVar7;
        this.f51272m = eVar8;
        this.n = eVar9;
        this.o = eVar10;
        this.p = v1Var5;
        this.q = v1Var6;
        this.r = v1Var7;
        this.s = eVar11;
        this.t = eVar12;
        this.u = cVar;
        this.v = cVar2;
        this.w = cVar3;
        this.x = cVar4;
        this.y = eVar13;
        this.z = eVar14;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        b bVar = (b) obj;
        bVar.f30499g = (in.swiggy.koordinates.compass.core.b) this.f51261a.get();
        bVar.f30500h = (d) this.f51262c.get();
        bVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) this.f51264e.get();
        bVar.f30502j = (in.swiggy.android.repositories.interfaces.a) this.f51265f.get();
        bVar.f30503k = (SharedPreferences) this.f51266g.get();
        bVar.f30504l = (k) this.f51267h.get();
        bVar.f30505m = (k) this.f51268i.get();
        bVar.n = (in.swiggy.android.analytics.interfaces.a) this.f51269j.get();
        bVar.o = (in.swiggy.android.commons.utils.contextservice.c) this.f51270k.get();
        bVar.p = (in.swiggy.android.commons.utils.contextservice.c) this.f51271l.get();
        bVar.q = (in.swiggy.android.repositories.interfaces.b) this.f51272m.get();
        bVar.r = (in.swiggy.android.analytics.impl.a) this.n.get();
        bVar.s = (in.swiggy.android.analytics.newrelic.b) this.o.get();
        bVar.t = (in.swiggy.android.commonsui.view.fonts.d) this.p.get();
        bVar.c0 = (in.swiggy.android.commons.utils.a) this.q.get();
        bVar.p0 = (in.swiggy.android.tejas.im.utils.a) this.r.get();
        bVar.A0 = (in.swiggy.android.tejas.commons.transformers.c) this.s.get();
        bVar.C0 = (in.swiggy.android.tejas.commons.transformers.c) this.t.get();
        bVar.c1 = (dagger.b) this.u.get();
        bVar.e1 = (dagger.b) this.v.get();
        bVar.x1 = (dagger.b) this.w.get();
        bVar.y1 = (dagger.b) this.x.f27364a;
        bVar.A1 = (in.swiggy.android.dish.impl.a) this.y.get();
        bVar.C1 = dagger.internal.b.a(this.z);
    }
}
