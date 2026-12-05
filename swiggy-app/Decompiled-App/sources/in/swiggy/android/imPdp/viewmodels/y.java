package in.swiggy.android.imPdp.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.f3;
import in.swiggy.android.dagger.v1;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final dagger.internal.e J;
    public final dagger.internal.e K;
    public final dagger.internal.e L;
    public final dagger.internal.e M;
    public final dagger.internal.e N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.e Q;
    public final dagger.internal.e R;
    public final f3 S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f52958a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f52959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f52960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f52961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f52962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f52963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f52964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f52965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f52966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f52967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f52968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f52969m;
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

    public y(dagger.internal.e eVar, dagger.internal.e eVar2, v1 v1Var, dagger.internal.e eVar3, v1 v1Var2, dagger.internal.e eVar4, dagger.internal.e eVar5, f3 f3Var, dagger.internal.e eVar6, dagger.internal.a aVar, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, f3 f3Var2, v1 v1Var3, f3 f3Var3, f3 f3Var4, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, f3 f3Var5, dagger.internal.e eVar16, f3 f3Var6, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.e eVar17, dagger.internal.e eVar18, f3 f3Var7, f3 f3Var8, f3 f3Var9, f3 f3Var10, f3 f3Var11, f3 f3Var12, f3 f3Var13, f3 f3Var14, f3 f3Var15, f3 f3Var16, f3 f3Var17, f3 f3Var18, v1 v1Var4, v1 v1Var5, f3 f3Var19) {
        this.f52958a = eVar;
        this.b = eVar2;
        this.f52959c = v1Var;
        this.f52960d = eVar3;
        this.f52961e = v1Var2;
        this.f52962f = eVar4;
        this.f52963g = eVar5;
        this.f52964h = f3Var;
        this.f52965i = eVar6;
        this.f52966j = aVar;
        this.f52967k = eVar7;
        this.f52968l = eVar8;
        this.f52969m = eVar9;
        this.n = eVar10;
        this.o = f3Var2;
        this.p = v1Var3;
        this.q = f3Var3;
        this.r = f3Var4;
        this.s = eVar11;
        this.t = eVar12;
        this.u = eVar13;
        this.v = eVar14;
        this.w = eVar15;
        this.x = f3Var5;
        this.y = eVar16;
        this.z = f3Var6;
        this.A = cVar;
        this.B = cVar2;
        this.C = eVar17;
        this.D = eVar18;
        this.E = f3Var7;
        this.F = f3Var8;
        this.G = f3Var9;
        this.H = f3Var10;
        this.I = f3Var11;
        this.J = f3Var12;
        this.K = f3Var13;
        this.L = f3Var14;
        this.M = f3Var15;
        this.N = f3Var16;
        this.O = f3Var17;
        this.P = f3Var18;
        this.Q = v1Var4;
        this.R = v1Var5;
        this.S = f3Var19;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        u uVar = (u) obj;
        uVar.t = (SharedPreferences) this.f52958a.get();
        uVar.u = (in.swiggy.android.widget.instamart.item.kit.analytics.b) this.b.get();
        uVar.v = (in.swiggy.android.services.f) this.f52959c.get();
        uVar.w = (in.swiggy.android.listingkit.interfaces.k) this.f52960d.get();
        uVar.x = (in.swiggy.android.imCart.shipment.a) this.f52961e.get();
        uVar.y = (in.swiggy.android.instamart.provider.a) this.f52962f.get();
        uVar.z = (IFeatureFlags) this.f52963g.get();
        uVar.C = (in.swiggy.android.apputils.usecase.a) this.f52964h.get();
        uVar.D = (SharedPreferences) this.f52965i.get();
        uVar.E = (in.swiggy.android.analytics.interfaces.a) this.f52966j.get();
        uVar.F = dagger.internal.b.a(this.f52967k);
        uVar.G = (in.swiggy.android.imCart.y) this.f52968l.get();
        uVar.H = (in.swiggy.android.imCart.u) this.f52969m.get();
        uVar.I = (in.swiggy.android.commonsui.exoplayerpool.c) this.n.get();
        uVar.J = dagger.internal.b.a(this.o);
        uVar.K = dagger.internal.b.a(this.p);
        uVar.L = dagger.internal.b.a(this.q);
        uVar.M = (in.swiggy.android.instamart.repository.f) this.r.get();
        uVar.N = (in.swiggy.android.analytics.impl.a) this.s.get();
        uVar.O = (in.swiggy.android.repositories.interfaces.a) this.t.get();
        uVar.P = (in.swiggy.android.instamart.repository.k) this.u.get();
        uVar.Q = (in.swiggy.android.instamart.repository.a) this.v.get();
        uVar.R = (in.swiggy.koordinates.compass.core.b) this.w.get();
        uVar.S = (in.swiggy.android.viewmodelfactoryutils.l) this.x.get();
        uVar.T = dagger.internal.b.a(this.y);
        uVar.U = dagger.internal.b.a(this.z);
        uVar.V = (dagger.b) this.A.get();
        uVar.W = (in.swiggy.android.imPdp.clicknavigation.b) this.C.get();
        uVar.X = (in.swiggy.android.instamart_overlay_kit.data.a) this.D.get();
        uVar.Y = dagger.internal.b.a(this.E);
        uVar.Z = (Set) this.F.get();
        uVar.c0 = (Set) this.G.get();
        uVar.p0 = (Set) this.H.get();
        uVar.A0 = (Set) this.K.get();
        uVar.C0 = (Set) this.L.get();
        uVar.c1 = (Set) this.M.get();
        uVar.e1 = (Set) this.N.get();
        uVar.g1 = dagger.internal.b.a(this.O);
        uVar.p1 = dagger.internal.b.a(this.P);
        uVar.x1 = dagger.internal.b.a(this.Q);
        uVar.y1 = dagger.internal.b.a(this.R);
        uVar.A1 = dagger.internal.b.a(this.S);
    }
}
