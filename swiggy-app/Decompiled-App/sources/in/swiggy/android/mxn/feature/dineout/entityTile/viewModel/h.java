package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import android.content.SharedPreferences;
import com.google.android.exoplayer2.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f58538a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f58539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f58540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f58541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f58542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f58543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f58544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f58545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f58546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f58547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f58548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f58549m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;

    public h(v1 v1Var, dagger.internal.e eVar, v1 v1Var2, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.a aVar, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, v1 v1Var3, dagger.internal.a aVar2, dagger.internal.e eVar10, dagger.internal.e eVar11, v1 v1Var4) {
        this.f58538a = v1Var;
        this.b = eVar;
        this.f58539c = v1Var2;
        this.f58540d = eVar2;
        this.f58541e = eVar3;
        this.f58542f = aVar;
        this.f58543g = eVar4;
        this.f58544h = eVar5;
        this.f58545i = eVar6;
        this.f58546j = eVar7;
        this.f58547k = eVar8;
        this.f58548l = eVar9;
        this.f58549m = v1Var3;
        this.n = aVar2;
        this.o = eVar10;
        this.p = eVar11;
        this.q = v1Var4;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        g gVar = (g) obj;
        gVar.f58531g = (in.swiggy.android.commonsui.utils.dls.j) this.f58538a.get();
        gVar.f58532h = (IFeatureFlags) this.b.get();
        gVar.f58533i = (in.swiggy.android.commonsui.utils.dls.i) this.f58539c.get();
        gVar.f58534j = (in.swiggy.android.apputils.configurablerating.b) this.f58540d.get();
        gVar.f58535k = (in.swiggy.android.listingkit.interfaces.k) this.f58541e.get();
        gVar.f58536l = (in.swiggy.android.analytics.interfaces.a) this.f58542f.get();
        gVar.f58537m = (in.swiggy.android.commons.utils.contextservice.c) this.f58543g.get();
        gVar.n = (in.swiggy.android.analytics.newrelic.b) this.f58544h.get();
        gVar.q = (in.swiggy.android.discovery.services.d) this.f58545i.get();
        gVar.r = (io.reactivex.processors.b) this.f58546j.get();
        gVar.s = (SharedPreferences) this.f58547k.get();
        gVar.t = (r) this.f58548l.get();
        gVar.u = (in.swiggy.android.mvvm.services.k) this.f58549m.get();
        gVar.v = (in.swiggy.android.analytics.interfaces.a) this.n.get();
        gVar.w = (in.swiggy.android.apputils.interfaces.c) this.o.get();
        gVar.x = (in.swiggy.android.repositories.interfaces.b) this.p.get();
        gVar.y = (d0) this.q.get();
    }
}
