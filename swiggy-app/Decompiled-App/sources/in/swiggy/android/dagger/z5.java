package in.swiggy.android.dagger;

import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class z5 implements dagger.android.b {
    public final dagger.internal.e A;
    public final f3 B;
    public final dagger.internal.e C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShoppingListResultsFragment f40700a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f40701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f40705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f3 f40707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f3 f40708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f3 f40709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40711m;
    public final f3 n;
    public final f3 o;
    public final dagger.internal.e p;
    public final f3 q;
    public final f3 r;
    public final dagger.internal.c s;
    public final f3 t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;
    public final f3 z;

    public z5(w1 w1Var, c2 c2Var, ShoppingListResultsFragment shoppingListResultsFragment) {
        this.b = w1Var;
        this.f40701c = c2Var;
        this.f40700a = shoppingListResultsFragment;
        this.f40702d = dagger.internal.b.b(new f3(w1Var, c2Var, this, 1, 28));
        int i2 = 28;
        this.f40703e = dagger.internal.b.b(new f3(w1Var, c2Var, this, 3, i2));
        this.f40704f = dagger.internal.b.b(new f3(w1Var, c2Var, this, 2, i2));
        this.f40705g = k0.x(w1Var.t);
        this.f40706h = dagger.internal.b.b(new f3(w1Var, c2Var, this, 5, i2));
        this.f40707i = new f3(w1Var, c2Var, this, 4, i2);
        this.f40708j = new f3(w1Var, c2Var, this, 7, i2);
        this.f40709k = new f3(w1Var, c2Var, this, 6, i2);
        this.f40710l = dagger.internal.f.a(new f3(w1Var, c2Var, this, 9, i2));
        this.f40711m = dagger.internal.f.a(new f3(w1Var, c2Var, this, 10, i2));
        this.n = new f3(w1Var, c2Var, this, 8, i2);
        this.o = new f3(w1Var, c2Var, this, 12, i2);
        this.p = dagger.internal.b.b(new f3(w1Var, c2Var, this, 13, i2));
        this.q = new f3(w1Var, c2Var, this, 14, i2);
        this.r = new f3(w1Var, c2Var, this, 11, i2);
        this.s = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.t = new f3(w1Var, c2Var, this, 0, i2);
        this.u = dagger.internal.b.b(new f3(w1Var, c2Var, this, 17, i2));
        this.v = dagger.internal.b.b(new f3(w1Var, c2Var, this, 18, i2));
        this.w = dagger.internal.b.b(new f3(w1Var, c2Var, this, 19, i2));
        this.x = dagger.internal.b.b(new f3(w1Var, c2Var, this, 20, i2));
        this.y = dagger.internal.b.b(new f3(w1Var, c2Var, this, 21, i2));
        this.z = new f3(w1Var, c2Var, this, 22, i2);
        this.A = dagger.internal.b.b(new f3(w1Var, c2Var, this, 16, i2));
        this.B = new f3(w1Var, c2Var, this, 15, i2);
        this.C = dagger.internal.b.b(new f3(w1Var, c2Var, this, 23, i2));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        ShoppingListResultsFragment shoppingListResultsFragment = (ShoppingListResultsFragment) obj;
        c2 c2Var = this.f40701c;
        shoppingListResultsFragment.O = (dagger.android.c) ((q4) c2Var.t).get();
        shoppingListResultsFragment.Q = this.t;
        w1 w1Var = this.b;
        shoppingListResultsFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        shoppingListResultsFragment.Y = dagger.internal.b.a(w1Var.E2);
        shoppingListResultsFragment.p0 = (in.swiggy.android.mndutils.navigation.x4) this.B.get();
        shoppingListResultsFragment.A0 = (in.swiggy.android.discovery.services.a) this.C.get();
        shoppingListResultsFragment.C0 = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39384d.get();
        shoppingListResultsFragment.c1 = dagger.internal.b.a(w1Var.r);
        shoppingListResultsFragment.e1 = dagger.internal.b.a(w1Var.t);
        shoppingListResultsFragment.g1 = dagger.internal.b.a(w1Var.db);
    }
}
