package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f43034a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f43044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f43045m;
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

    public z(in.swiggy.android.dagger.v1 v1Var, dagger.internal.c cVar, dagger.internal.e eVar, in.swiggy.android.dagger.v1 v1Var2, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, in.swiggy.android.dagger.v1 v1Var3, in.swiggy.android.dagger.v1 v1Var4, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.a aVar, dagger.internal.e eVar9, dagger.internal.a aVar2, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.a aVar3, dagger.internal.e eVar12, in.swiggy.android.dagger.v1 v1Var5, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20) {
        this.f43034a = v1Var;
        this.b = cVar;
        this.f43035c = eVar;
        this.f43036d = v1Var2;
        this.f43037e = eVar2;
        this.f43038f = eVar3;
        this.f43039g = eVar4;
        this.f43040h = eVar5;
        this.f43041i = eVar6;
        this.f43042j = v1Var3;
        this.f43043k = v1Var4;
        this.f43044l = eVar7;
        this.f43045m = eVar8;
        this.n = aVar;
        this.o = eVar9;
        this.p = aVar2;
        this.q = eVar10;
        this.r = eVar11;
        this.s = aVar3;
        this.t = eVar12;
        this.u = v1Var5;
        this.v = eVar13;
        this.w = eVar14;
        this.x = eVar15;
        this.y = eVar16;
        this.z = eVar17;
        this.A = eVar18;
        this.B = eVar19;
        this.C = eVar20;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        y yVar = (y) obj;
        yVar.y = (in.swiggy.android.commoninterfaces.d) this.f43034a.get();
        yVar.z = (dagger.b) this.b.get();
        yVar.A = (SharedPreferences) this.f43035c.get();
        yVar.B = (in.swiggy.android.mvvm.services.k) this.f43036d.get();
        yVar.C = (in.swiggy.koordinates.compass.core.b) this.f43037e.get();
        yVar.D = (in.swiggy.android.splashcommon.b) this.f43039g.get();
        yVar.E = (in.swiggy.android.repositories.interfaces.a) this.f43040h.get();
        yVar.F = (in.swiggy.android.commonsui.utils.dls.i) this.f43043k.get();
        yVar.G = (in.swiggy.android.feature.address.dormantNudges.a) this.f43044l.get();
        yVar.H = (ICartOperationsService) this.n.get();
        yVar.I = (IFeatureFlags) this.o.get();
        yVar.J = (in.swiggy.android.discovery.pageskeleton.datamanager.b) this.p.get();
        yVar.K = (in.swiggy.android.commons.utils.contextservice.c) this.q.get();
        yVar.L = dagger.internal.b.a(this.r);
        yVar.M = dagger.internal.b.a(this.s);
        yVar.N = (in.swiggy.android.feature.homevideopopup.c) this.t.get();
        yVar.O = (in.swiggy.android.fragments.p004dynamicwidget.k) this.u.get();
        yVar.P = (in.swiggy.android.discovery.permissions.pushnotification.a) this.v.get();
        yVar.Q = (in.swiggy.android.feature.dbbpopup.datamanager.d) this.w.get();
        yVar.R = (in.swiggy.android.feature.splash.a) this.x.get();
        yVar.S = (in.swiggy.android.discovery.utils.k) this.y.get();
        yVar.T = (in.swiggy.android.feature.instamart.usecase.b) this.z.get();
        yVar.U = (in.swiggy.android.apputils.c0) this.B.get();
        yVar.g2 = dagger.internal.b.a(this.C);
    }
}
