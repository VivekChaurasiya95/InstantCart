package in.swiggy.android.dagger;

import in.swiggy.android.menupage.MenuV2Activity;

/* JADX INFO: loaded from: classes4.dex */
public final class n4 implements dagger.android.b {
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moengage.core.internal.repository.e f40026a;
    public final MenuV2Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v3 f40028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v3 f40029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v3 f40030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v3 f40031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v3 f40032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v3 f40033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v3 f40034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v3 f40035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v3 f40036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v3 f40037m;
    public final v3 n;
    public final v3 o;
    public final v3 p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final v3 t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;
    public final dagger.internal.e z;

    public n4(w1 w1Var, com.moengage.core.internal.repository.e eVar, MenuV2Activity menuV2Activity) {
        this.f40027c = w1Var;
        this.f40026a = eVar;
        this.b = menuV2Activity;
        int i2 = 25;
        this.f40028d = new v3(w1Var, this, 1, i2);
        this.f40029e = new v3(w1Var, this, 2, i2);
        this.f40030f = new v3(w1Var, this, 3, i2);
        this.f40031g = new v3(w1Var, this, 4, i2);
        this.f40032h = new v3(w1Var, this, 5, i2);
        this.f40033i = new v3(w1Var, this, 6, i2);
        this.f40034j = new v3(w1Var, this, 7, i2);
        this.f40035k = new v3(w1Var, this, 8, i2);
        this.f40036l = new v3(w1Var, this, 9, i2);
        this.f40037m = new v3(w1Var, this, 10, i2);
        this.n = new v3(w1Var, this, 11, i2);
        this.o = new v3(w1Var, this, 0, i2);
        this.p = new v3(w1Var, this, 12, i2);
        this.q = j4.h(w1Var, this, 13);
        this.r = j4.h(w1Var, this, 14);
        this.s = j4.h(w1Var, this, 15);
        this.t = new v3(w1Var, this, 16, i2);
        this.u = j4.h(w1Var, this, 19);
        this.v = j4.h(w1Var, this, 18);
        this.w = j4.h(w1Var, this, 17);
        this.x = dagger.internal.b.b(dagger.internal.c.a(menuV2Activity));
        this.y = j4.h(w1Var, this, 21);
        this.z = j4.h(w1Var, this, 20);
        this.A = j4.h(w1Var, this, 22);
        this.B = j4.h(w1Var, this, 23);
        this.C = j4.h(w1Var, this, 25);
        this.D = j4.h(w1Var, this, 24);
        this.E = j4.h(w1Var, this, 26);
        this.F = j4.h(w1Var, this, 27);
        this.G = j4.h(w1Var, this, 28);
        this.H = j4.h(w1Var, this, 29);
        this.I = j4.h(w1Var, this, 30);
        this.J = j4.h(w1Var, this, 32);
        this.K = j4.h(w1Var, this, 33);
        this.L = j4.h(w1Var, this, 31);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        MenuV2Activity menuV2Activity = (MenuV2Activity) obj;
        menuV2Activity.f27359i = (dagger.android.c) this.o.get();
        menuV2Activity.f57505k = this.p;
        menuV2Activity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.q.get();
        w1 w1Var = this.f40027c;
        menuV2Activity.r = dagger.internal.b.a(w1Var.f40463h);
        menuV2Activity.s = dagger.internal.b.a(w1Var.E2);
        menuV2Activity.t = dagger.internal.b.a(w1Var.t);
        menuV2Activity.v = (in.swiggy.android.commonsui.rv.b) this.r.get();
        menuV2Activity.w = (in.swiggy.android.commonsui.rv.c) this.s.get();
        menuV2Activity.x = (in.swiggy.android.discovery.trackers.a) w1Var.qa.get();
        menuV2Activity.y = dagger.internal.b.a(w1Var.n9);
        menuV2Activity.z = dagger.internal.b.a(this.t);
        menuV2Activity.A = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
    }
}
