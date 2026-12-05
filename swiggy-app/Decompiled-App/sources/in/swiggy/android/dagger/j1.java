package in.swiggy.android.dagger;

import com.google.common.collect.ImmutableSet;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 implements dagger.android.b {
    public final k A;
    public final k B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComposeHostActivity f39783a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1 f39784c = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39794m;
    public final dagger.internal.e n;
    public final k o;
    public final k p;
    public final k q;
    public final k r;
    public final k s;
    public final k t;
    public final k u;
    public final k v;
    public final k w;
    public final k x;
    public final k y;
    public final k z;

    public j1(w1 w1Var, ComposeHostActivity composeHostActivity) {
        this.b = w1Var;
        this.f39783a = composeHostActivity;
        int i2 = 16;
        this.f39785d = dagger.internal.b.b(new k(w1Var, this, 0, i2));
        this.f39786e = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f39787f = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39788g = dagger.internal.b.b(new k(w1Var, this, 3, i2));
        this.f39789h = dagger.internal.b.b(new k(w1Var, this, 4, i2));
        this.f39790i = dagger.internal.b.b(new k(w1Var, this, 7, i2));
        this.f39791j = dagger.internal.b.b(new k(w1Var, this, 6, i2));
        this.f39792k = dagger.internal.b.b(new k(w1Var, this, 5, i2));
        this.f39793l = dagger.internal.b.b(new k(w1Var, this, 10, i2));
        this.f39794m = dagger.internal.b.b(new k(w1Var, this, 9, i2));
        this.n = dagger.internal.b.b(new k(w1Var, this, 8, i2));
        this.o = new k(w1Var, this, 12, i2);
        this.p = new k(w1Var, this, 13, i2);
        this.q = new k(w1Var, this, 14, i2);
        this.r = new k(w1Var, this, 15, i2);
        this.s = new k(w1Var, this, i2, i2);
        this.t = new k(w1Var, this, 17, i2);
        this.u = new k(w1Var, this, 18, i2);
        this.v = new k(w1Var, this, 19, i2);
        this.w = new k(w1Var, this, 20, i2);
        this.x = new k(w1Var, this, 21, i2);
        this.y = new k(w1Var, this, 22, i2);
        this.z = new k(w1Var, this, 23, i2);
        this.A = new k(w1Var, this, 24, i2);
        this.B = new k(w1Var, this, 11, i2);
        this.C = dagger.internal.f.a(new k(w1Var, this, 25, i2));
        this.D = dagger.internal.f.a(new k(w1Var, this, 26, i2));
        this.E = dagger.internal.f.a(new k(w1Var, this, 27, i2));
        this.F = dagger.internal.b.b(new k(w1Var, this, 28, i2));
        this.G = dagger.internal.b.b(new k(w1Var, this, 29, i2));
        this.H = dagger.internal.b.b(new k(w1Var, this, 30, i2));
        this.I = dagger.internal.b.b(new k(w1Var, this, 31, i2));
    }

    public final in.swiggy.android.tejas.feature.landing.a a() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) this.C.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) this.D.get(), (in.swiggy.android.tejas.commons.transformers.c) this.E.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.b
    public final void inject(Object obj) {
        ComposeHostActivity composeHostActivity = (ComposeHostActivity) obj;
        w1 w1Var = this.b;
        j1 j1Var = this.f39784c;
        in.swiggy.android.web.intentChooser.b bVar = new in.swiggy.android.web.intentChooser.b(16, w1Var, j1Var);
        dagger.internal.e eVar = this.f39785d;
        in.swiggy.android.compose.screen.host.c2 c2Var = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var.getClass();
        in.swiggy.android.dagger.generated.b bVar2 = new in.swiggy.android.dagger.generated.b(c2Var, bVar, 3);
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.compose.factory.j(14, w1Var, j1Var);
        in.swiggy.android.compose.screen.host.c2 c2Var2 = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var2.getClass();
        in.swiggy.android.dagger.generated.b bVar3 = new in.swiggy.android.dagger.generated.b(c2Var2, jVar, 2);
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(w1Var, j1Var);
        in.swiggy.android.compose.screen.host.c2 c2Var3 = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var3.getClass();
        in.swiggy.android.dagger.generated.b bVar4 = new in.swiggy.android.dagger.generated.b(c2Var3, aVar, 4);
        int i2 = 17;
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(i2, w1Var, j1Var);
        in.swiggy.android.compose.screen.host.c2 c2Var4 = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var4.getClass();
        in.swiggy.android.dagger.generated.b bVar5 = new in.swiggy.android.dagger.generated.b(c2Var4, fVar, 5);
        com.google.net.cronet.okhttptransport.b bVar6 = new com.google.net.cronet.okhttptransport.b(w1Var, j1Var);
        in.swiggy.android.compose.screen.host.c2 c2Var5 = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var5.getClass();
        in.swiggy.android.dagger.generated.b bVar7 = new in.swiggy.android.dagger.generated.b(c2Var5, bVar6, 1);
        in.swiggy.android.mndutils.n nVar = new in.swiggy.android.mndutils.n(w1Var, j1Var, false, i2);
        in.swiggy.android.compose.screen.host.c2 c2Var6 = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        c2Var6.getClass();
        composeHostActivity.n = ImmutableSet.u(bVar2, bVar3, bVar4, bVar5, bVar7, new in.swiggy.android.dagger.generated.b(c2Var6, nVar, 0 == true ? 1 : 0), new in.swiggy.android.compose.screen.host.e2[0]);
        composeHostActivity.o = ImmutableSet.p(new in.swiggy.android.dagger.generated.a(0 == true ? 1 : 0));
        composeHostActivity.p = ImmutableSet.q(in.swiggy.android.commonapp.search.compose.routing.b.f31733a, in.swiggy.android.commonapp.menu.compose.routing.a.f31342a);
        composeHostActivity.q = (in.swiggy.android.compose.screen.host.c2) eVar.get();
        composeHostActivity.r = (in.swiggy.android.compose.screen.host.a2) this.f39787f.get();
        composeHostActivity.s = (in.swiggy.android.compose.screen.host.a2) this.f39788g.get();
        dagger.internal.b.a(w1Var.O2);
        composeHostActivity.t = (in.swiggy.android.compose.navigation.b) this.f39789h.get();
        composeHostActivity.u = (in.swiggy.android.compose.navigation.a) this.f39792k.get();
        dagger.internal.e eVar2 = this.n;
        composeHostActivity.v = new in.swiggy.android.compose.navigation.i((in.swiggy.android.compose.navigation.d) eVar2.get());
        composeHostActivity.w = (in.swiggy.android.compose.navigation.h) this.f39791j.get();
        composeHostActivity.x = (in.swiggy.android.compose.navigation.d) eVar2.get();
        composeHostActivity.y = (in.swiggy.android.compose.screen.host.w2) this.f39793l.get();
        composeHostActivity.z = dagger.internal.b.a(this.B);
        composeHostActivity.C = dagger.internal.b.a(w1Var.t);
    }
}
