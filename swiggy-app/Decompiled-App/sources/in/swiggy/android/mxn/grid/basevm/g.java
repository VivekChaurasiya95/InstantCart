package in.swiggy.android.mxn.grid.basevm;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mvvm.h;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f59376a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f59377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f59378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f59379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f59380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f59381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f59382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f59383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f59384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f59385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f59386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f59387m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;
    public final dagger.internal.e z;

    public g(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, dagger.internal.e eVar22, dagger.internal.e eVar23, dagger.internal.e eVar24, dagger.internal.e eVar25, dagger.internal.e eVar26, dagger.internal.e eVar27, dagger.internal.e eVar28, dagger.internal.e eVar29, dagger.internal.e eVar30, dagger.internal.e eVar31) {
        this.f59376a = eVar;
        this.b = eVar2;
        this.f59377c = eVar3;
        this.f59378d = eVar4;
        this.f59379e = eVar5;
        this.f59380f = eVar6;
        this.f59381g = eVar7;
        this.f59382h = eVar8;
        this.f59383i = eVar9;
        this.f59384j = eVar10;
        this.f59385k = eVar11;
        this.f59386l = eVar12;
        this.f59387m = eVar13;
        this.n = eVar14;
        this.o = eVar15;
        this.p = eVar16;
        this.q = eVar17;
        this.r = eVar18;
        this.s = eVar19;
        this.t = eVar20;
        this.u = eVar21;
        this.v = eVar22;
        this.w = eVar23;
        this.x = eVar24;
        this.y = eVar25;
        this.z = eVar26;
        this.A = eVar27;
        this.B = eVar28;
        this.C = eVar29;
        this.D = eVar30;
        this.E = eVar31;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        f fVar = (f) obj;
        fVar.y = (dagger.b) this.f59376a.get();
        fVar.z = (dagger.b) this.b.get();
        fVar.A = (dagger.b) this.f59377c.get();
        fVar.B = (dagger.b) this.f59378d.get();
        fVar.C = (dagger.b) this.f59379e.get();
        fVar.D = (dagger.b) this.f59380f.get();
        fVar.E = (dagger.b) this.f59381g.get();
        fVar.F = (dagger.b) this.f59382h.get();
        fVar.G = (dagger.b) this.f59383i.get();
        fVar.H = (dagger.b) this.f59384j.get();
        fVar.I = (dagger.b) this.f59385k.get();
        fVar.J = (dagger.b) this.f59386l.get();
        fVar.K = (SharedPreferences) this.f59387m.get();
        fVar.L = (in.swiggy.android.analytics.newrelic.b) this.n.get();
        fVar.M = (j) this.p.get();
        fVar.N = (i) this.q.get();
        fVar.O = (h) this.r.get();
        fVar.P = (in.swiggy.android.repositories.interfaces.b) this.s.get();
        fVar.Q = (dagger.b) this.t.get();
        fVar.R = dagger.internal.b.a(this.u);
        fVar.U = (dagger.b) this.v.get();
        fVar.V = (dagger.b) this.w.get();
        fVar.W = (k) this.x.get();
        fVar.X = (SharedPreferences) this.y.get();
        fVar.Y = (IFeatureFlags) this.z.get();
        fVar.Z = (dagger.b) this.A.get();
        fVar.v = (in.swiggy.android.gridsectionfactory.b) this.B.get();
        d0 d0Var = (d0) this.C.get();
        d0Var.getClass();
        fVar.w = d0Var;
        fVar.x = (in.swiggy.android.listingkit.handlers.c) this.D.get();
        fVar.a0 = (in.swiggy.android.instamart.repository.g) this.E.get();
    }
}
