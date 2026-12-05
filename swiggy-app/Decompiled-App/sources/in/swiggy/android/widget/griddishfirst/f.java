package in.swiggy.android.widget.griddishfirst;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f73071a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f73072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f73073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f73074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f73075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f73076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f73077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f73078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f73079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f73080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f73081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f73082m;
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

    public f(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, dagger.internal.e eVar22, dagger.internal.e eVar23, dagger.internal.e eVar24, dagger.internal.e eVar25, dagger.internal.e eVar26, dagger.internal.e eVar27, dagger.internal.e eVar28, dagger.internal.e eVar29, dagger.internal.e eVar30, dagger.internal.e eVar31, dagger.internal.e eVar32, dagger.internal.e eVar33, dagger.internal.e eVar34) {
        this.f73071a = eVar;
        this.b = eVar2;
        this.f73072c = eVar3;
        this.f73073d = eVar4;
        this.f73074e = eVar5;
        this.f73075f = eVar6;
        this.f73076g = eVar7;
        this.f73077h = eVar8;
        this.f73078i = eVar9;
        this.f73079j = eVar10;
        this.f73080k = eVar11;
        this.f73081l = eVar12;
        this.f73082m = eVar13;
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
        this.F = eVar32;
        this.G = eVar33;
        this.H = eVar34;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        e eVar = (e) obj;
        eVar.o = dagger.internal.b.a(this.f73071a);
        eVar.p = (k) this.b.get();
        eVar.q = (IFeatureFlags) this.f73072c.get();
        eVar.r = (i) this.f73073d.get();
        eVar.s = (j) this.f73074e.get();
        eVar.v = (ICartServiceProvider) this.f73075f.get();
        eVar.w = (in.swiggy.android.repositories.interfaces.a) this.f73076g.get();
        eVar.x = (in.swiggy.android.listingkit.interfaces.k) this.f73077h.get();
        eVar.y = (io.reactivex.internal.disposables.a) this.f73078i.get();
        eVar.z = (in.swiggy.android.repositories.interfaces.b) this.f73079j.get();
        eVar.A = (SharedPreferences) this.f73080k.get();
        eVar.B = (in.swiggy.android.commonsui.view.fonts.d) this.f73081l.get();
        eVar.E = (in.swiggy.android.commons.utils.a) this.f73082m.get();
        eVar.F = (in.swiggy.android.differentialapps.b) this.n.get();
        eVar.G = (c0) this.p.get();
        eVar.H = (dagger.b) this.q.get();
        eVar.J = (in.swiggy.android.widgetitem.dishfirst.kit.c) this.r.get();
        eVar.K = (in.swiggy.dls.componentkit.menuitem.usecase.b) this.s.get();
        eVar.L = (in.swiggy.android.apputils.usecase.d) this.t.get();
        eVar.M = dagger.internal.b.a(this.u);
        eVar.N = dagger.internal.b.a(this.v);
        eVar.O = dagger.internal.b.a(this.w);
        eVar.P = dagger.internal.b.a(this.x);
        eVar.Q = dagger.internal.b.a(this.y);
        eVar.R = dagger.internal.b.a(this.z);
        eVar.S = dagger.internal.b.a(this.A);
        eVar.T = dagger.internal.b.a(this.B);
        eVar.V = (in.swiggy.android.apputils.f) this.C.get();
        eVar.t = (in.swiggy.android.cartkit.interfaces.a) this.D.get();
        eVar.u = (in.swiggy.android.dishkit.interfaces.a) this.E.get();
        eVar.C = (in.swiggy.android.listingkit.handlers.c) this.F.get();
        eVar.D = (in.swiggy.android.listingkit.handlers.a) this.G.get();
        eVar.I = (Map) this.H.get();
    }
}
