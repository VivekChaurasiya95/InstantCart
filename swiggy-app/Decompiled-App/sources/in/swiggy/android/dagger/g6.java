package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.track.activities.TrackOrderActivity;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class g6 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final b6 H;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderActivity f39658a;
    public final com.moengage.core.internal.repository.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f39659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b6 f39660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b6 f39661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b6 f39662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b6 f39663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b6 f39664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b6 f39665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b6 f39666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b6 f39667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b6 f39668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b6 f39669m;
    public final b6 n;
    public final b6 o;
    public final b6 p;
    public final b6 q;
    public final b6 r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final b6 v;
    public final b6 w;
    public final b6 x;
    public final b6 y;
    public final dagger.internal.e z;

    public g6(w1 w1Var, com.moengage.core.internal.repository.e eVar, TrackOrderActivity trackOrderActivity) {
        this.f39659c = w1Var;
        this.f39658a = trackOrderActivity;
        this.b = eVar;
        int i2 = 4;
        this.f39660d = new b6(w1Var, this, 1, i2);
        this.f39661e = new b6(w1Var, this, 2, i2);
        this.f39662f = new b6(w1Var, this, 3, i2);
        this.f39663g = new b6(w1Var, this, i2, i2);
        this.f39664h = new b6(w1Var, this, 5, i2);
        this.f39665i = new b6(w1Var, this, 6, i2);
        this.f39666j = new b6(w1Var, this, 7, i2);
        this.f39667k = new b6(w1Var, this, 8, i2);
        this.f39668l = new b6(w1Var, this, 9, i2);
        this.f39669m = new b6(w1Var, this, 10, i2);
        this.n = new b6(w1Var, this, 11, i2);
        this.o = new b6(w1Var, this, 12, i2);
        this.p = new b6(w1Var, this, 13, i2);
        this.q = new b6(w1Var, this, 14, i2);
        this.r = new b6(w1Var, this, 0, i2);
        this.s = dagger.internal.f.a(new b6(w1Var, this, 18, i2));
        this.t = dagger.internal.f.a(new b6(w1Var, this, 19, i2));
        this.u = dagger.internal.f.a(new b6(w1Var, this, 20, i2));
        this.v = new b6(w1Var, this, 17, i2);
        this.w = new b6(w1Var, this, 16, i2);
        this.x = new b6(w1Var, this, 21, i2);
        this.y = new b6(w1Var, this, 15, i2);
        this.z = dagger.internal.b.b(new b6(w1Var, this, 22, i2));
        this.A = dagger.internal.b.b(new b6(w1Var, this, 23, i2));
        this.B = dagger.internal.b.b(new b6(w1Var, this, 24, i2));
        this.C = dagger.internal.b.b(new b6(w1Var, this, 25, i2));
        this.D = dagger.internal.b.b(new b6(w1Var, this, 26, i2));
        this.E = dagger.internal.b.b(new b6(w1Var, this, 27, i2));
        this.F = dagger.internal.b.b(new b6(w1Var, this, 29, i2));
        this.G = dagger.internal.b.b(new b6(w1Var, this, 28, i2));
        this.H = new b6(w1Var, this, 30, i2);
        this.I = dagger.internal.b.b(new b6(w1Var, this, 31, i2));
        this.J = dagger.internal.b.b(new b6(w1Var, this, 32, i2));
        this.K = dagger.internal.b.b(new b6(w1Var, this, 35, i2));
        this.L = dagger.internal.b.b(new b6(w1Var, this, 34, i2));
        this.M = dagger.internal.b.b(new b6(w1Var, this, 36, i2));
        this.N = dagger.internal.b.b(new b6(w1Var, this, 33, i2));
        this.O = dagger.internal.b.b(new b6(w1Var, this, 37, i2));
        this.P = dagger.internal.b.b(new b6(w1Var, this, 38, i2));
        this.Q = dagger.internal.b.b(new b6(w1Var, this, 39, i2));
        this.R = dagger.internal.b.b(new b6(w1Var, this, 40, i2));
    }

    public final in.swiggy.android.track.addressUpdate.usecase.a a() {
        w1 w1Var = this.f39659c;
        return new in.swiggy.android.track.addressUpdate.usecase.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.q((Retrofit) w1Var.V8.get()), in.swiggy.android.tejas.feature.trackv3.b.v((Retrofit) w1Var.V8.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        TrackOrderActivity trackOrderActivity = (TrackOrderActivity) obj;
        trackOrderActivity.f27359i = (dagger.android.c) this.r.get();
        trackOrderActivity.f57505k = this.y;
        trackOrderActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.z.get();
        w1 w1Var = this.f39659c;
        trackOrderActivity.r = dagger.internal.b.a(w1Var.f40463h);
        trackOrderActivity.s = dagger.internal.b.a(w1Var.E2);
        trackOrderActivity.t = dagger.internal.b.a(w1Var.t);
        trackOrderActivity.v = (SharedPreferences) w1Var.f40459d.get();
        trackOrderActivity.w = dagger.internal.b.a(w1Var.Z1);
        trackOrderActivity.x = dagger.internal.b.a(this.A);
        trackOrderActivity.y = dagger.internal.b.a(this.B);
        trackOrderActivity.z = dagger.internal.b.a(w1Var.m7);
        trackOrderActivity.A = dagger.internal.b.a(w1Var.f40465j);
        trackOrderActivity.B = dagger.internal.b.a(w1Var.r);
        trackOrderActivity.C = (in.swiggy.android.commonsui.rv.c) this.C.get();
        trackOrderActivity.D = dagger.internal.b.a(w1Var.f40463h);
        trackOrderActivity.E = dagger.internal.b.a(this.D);
    }
}
