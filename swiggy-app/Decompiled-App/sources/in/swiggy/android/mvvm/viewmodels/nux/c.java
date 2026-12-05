package in.swiggy.android.mvvm.viewmodels.nux;

import android.content.SharedPreferences;
import dagger.internal.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.l3;
import in.swiggy.android.dagger.v1;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3 f58167a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f58168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f58169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f58170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f58171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f58172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f58173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f58174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f58175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f58176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f58177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f58178m;
    public final e n;
    public final e o;
    public final e p;
    public final e q;
    public final e r;

    public c(l3 l3Var, e eVar, e eVar2, v1 v1Var, e eVar3, e eVar4, e eVar5, e eVar6, v1 v1Var2, v1 v1Var3, dagger.internal.a aVar, e eVar7, e eVar8, v1 v1Var4, v1 v1Var5, v1 v1Var6, v1 v1Var7, dagger.internal.a aVar2) {
        this.f58167a = l3Var;
        this.b = eVar;
        this.f58168c = eVar2;
        this.f58169d = v1Var;
        this.f58170e = eVar3;
        this.f58171f = eVar4;
        this.f58172g = eVar5;
        this.f58173h = eVar6;
        this.f58174i = v1Var2;
        this.f58175j = v1Var3;
        this.f58176k = aVar;
        this.f58177l = eVar7;
        this.f58178m = eVar8;
        this.n = v1Var4;
        this.o = v1Var5;
        this.p = v1Var6;
        this.q = v1Var7;
        this.r = aVar2;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        b bVar = (b) obj;
        bVar.f58160g = (in.swiggy.android.tejas.feature.launch.prelaunch.c) this.f58167a.get();
        bVar.f58161h = (SharedPreferences) this.b.get();
        bVar.f58162i = (in.swiggy.android.repositories.interfaces.b) this.f58168c.get();
        bVar.f58163j = dagger.internal.b.a(this.f58169d);
        bVar.f58164k = (IFeatureFlags) this.f58170e.get();
        bVar.f58165l = (in.swiggy.android.commons.utils.contextservice.c) this.f58171f.get();
        bVar.f58166m = (in.swiggy.android.eventMigration.b) this.f58172g.get();
        bVar.n = (in.swiggy.android.analytics.newrelic.b) this.f58173h.get();
        bVar.o = (Set) this.f58174i.get();
        bVar.p = dagger.internal.b.a(this.f58175j);
        bVar.q = dagger.internal.b.a(this.f58176k);
        bVar.r = dagger.internal.b.a(this.f58177l);
        bVar.s = dagger.internal.b.a(this.f58178m);
        dagger.internal.b.a(this.n);
        bVar.t = dagger.internal.b.a(this.o);
        bVar.u = dagger.internal.b.a(this.p);
        bVar.v = (in.swiggy.android.commons.utils.a) this.q.get();
        bVar.w = dagger.internal.b.a(this.r);
    }
}
