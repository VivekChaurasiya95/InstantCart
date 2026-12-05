package in.swiggy.android.searchlanding;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.f3;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dagger.y2;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y2 f63769a;
    public final y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f63770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f63771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f63772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f63773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f63774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f63775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f63776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f63777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f63778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f63779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f63780m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final y2 p;

    public v(y2 y2Var, y2 y2Var2, dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.a aVar, dagger.internal.e eVar3, v1 v1Var, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, f3 f3Var, dagger.internal.e eVar9, dagger.internal.e eVar10, y2 y2Var3) {
        this.f63769a = y2Var;
        this.b = y2Var2;
        this.f63770c = eVar;
        this.f63771d = eVar2;
        this.f63772e = aVar;
        this.f63773f = eVar3;
        this.f63774g = v1Var;
        this.f63775h = eVar4;
        this.f63776i = eVar5;
        this.f63777j = eVar6;
        this.f63778k = eVar7;
        this.f63779l = eVar8;
        this.f63780m = f3Var;
        this.n = eVar9;
        this.o = eVar10;
        this.p = y2Var3;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        u uVar = (u) obj;
        uVar.f63767m = (in.swiggy.android.searchlandingkit.repository.a) this.f63769a.get();
        uVar.n = (in.swiggy.android.searchlanding.repository.a) this.b.get();
        uVar.o = (in.swiggy.koordinates.compass.core.b) this.f63770c.get();
        uVar.p = (in.swiggy.android.viewmodelfactoryutils.l) this.f63772e.get();
        uVar.q = (q) this.f63773f.get();
        uVar.r = (SharedPreferences) this.f63775h.get();
        uVar.s = (in.swiggy.android.instamart.repository.k) this.f63777j.get();
        uVar.t = (in.swiggy.android.instamart.store.j) this.f63778k.get();
        uVar.u = dagger.internal.b.a(this.f63779l);
        uVar.v = dagger.internal.b.a(this.f63780m);
        uVar.w = (in.swiggy.android.imCart.y) this.n.get();
        uVar.x = (IFeatureFlags) this.o.get();
        uVar.y = dagger.internal.b.a(this.p);
    }
}
