package defpackage;

import android.app.Application;
import android.content.Context;
import androidx.camera.core.impl.utils.p;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.backendconfig.a;
import com.bureau.backendconfig.di.BackendConfigComponent;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.android.play.core.splitinstall.o;
import com.google.gson.Gson;
import dagger.android.b;
import dagger.internal.c;
import dagger.internal.e;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements b {
    public final e A;
    public final e B;
    public final e C;
    public final e D;
    public final e E;
    public final c F;
    public final a G;
    public final e H;
    public final e I;
    public final e J;
    public final e K;
    public final e L;
    public final c M;
    public final e N;
    public final c O;
    public final e P;
    public final e Q;
    public final e R;
    public final e S;
    public final e T;
    public final e U;
    public final e V;
    public final e W;
    public final e X;
    public final e Y;
    public final e Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendConfigComponent f88756a;
    public final Environment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f88757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f88758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f88759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f88760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f88761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f88762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f88763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f88764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f88765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f88766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f88767m;
    public final e n;
    public final e o;
    public final e p;
    public final e q;
    public final e r;
    public final e s;
    public final e t;
    public final e u;
    public final e v;
    public final e w;
    public final e x;
    public final e y;
    public final e z;

    public l0(l lVar, BackendConfigComponent backendConfigComponent, Application application, Environment environment, Boolean bool) {
        this.f88756a = backendConfigComponent;
        this.b = environment;
        this.f88757c = c.a(environment);
        int i2 = 7;
        this.f88758d = dagger.internal.b.b(new a(lVar, i2));
        this.f88759e = dagger.internal.b.b(new a(lVar, 17));
        this.f88760f = dagger.internal.b.b(new i0(this.f88757c, this.f88758d, this.f88759e, c.a(bool), 0));
        e eVarB = dagger.internal.b.b(new y(lVar, c.a(application)));
        this.f88761g = eVarB;
        e eVarB2 = dagger.internal.b.b(new a(lVar, eVarB));
        this.f88762h = eVarB2;
        this.f88763i = dagger.internal.b.b(new a(eVarB2, 2));
        this.f88764j = dagger.internal.b.b(new c(this.f88761g, 1));
        this.f88765k = dagger.internal.b.b(rx.exceptions.b.f90976a);
        this.f88766l = dagger.internal.b.b(_COROUTINE.a.f34a);
        this.f88767m = dagger.internal.b.b(new c(lVar, this.f88761g, i2));
        this.n = dagger.internal.b.b(new c(this.f88762h, 6));
        this.o = dagger.internal.b.b(new check(this.f88761g));
        this.p = dagger.internal.b.b(new c(this.f88761g, 18));
        this.q = dagger.internal.b.b(new o0(this.f88762h, this.f88761g, 2));
        this.r = dagger.internal.b.b(new c(this.f88761g, 14));
        this.s = dagger.internal.b.b(in.swiggy.android.dodineoutwidgets.di.a.f46549a);
        this.t = dagger.internal.b.b(new j0(this.f88761g, dagger.internal.b.b(new c(this.f88761g, 4)), 0));
        this.u = dagger.internal.b.b(new j0(this.f88761g, dagger.internal.b.b(new Cpackage(lVar, this.f88761g)), 1));
        this.v = dagger.internal.b.b(new c(this.f88761g, 25));
        this.w = dagger.internal.b.b(new c(this.f88761g, 3));
        this.x = dagger.internal.b.b(new c(this.f88761g, 11));
        this.y = dagger.internal.b.b(new c(this.f88761g, 10));
        this.z = dagger.internal.b.b(new c(this.f88761g, 24));
        this.A = dagger.internal.b.b(new c(lVar, this.f88761g, 21));
        this.B = dagger.internal.b.b(new c(this.f88761g, 0));
        this.C = dagger.internal.b.b(new key(this.f88761g));
        this.D = dagger.internal.b.b(new c(this.f88761g, 5));
        e eVarB3 = dagger.internal.b.b(o.f22829c);
        this.E = eVarB3;
        e eVar = this.f88761g;
        this.F = new c(eVar, 29);
        this.G = new a(eVarB3, 1);
        this.H = dagger.internal.b.b(new j0(eVar, eVarB3, 2));
        this.I = dagger.internal.b.b(new c(this.f88761g, 12));
        this.J = dagger.internal.b.b(new c(this.f88761g, 2));
        this.K = dagger.internal.b.b(new c(this.f88761g, 28));
        this.L = dagger.internal.b.b(p.b);
        this.M = new c(this.f88761g, 9);
        this.N = dagger.internal.b.b(androidx.camera.core.c.f1312a);
        e eVar2 = this.f88761g;
        this.O = new c(eVar2, 20);
        this.P = dagger.internal.b.b(new o0(eVar2, this.f88758d, 0));
        this.Q = dagger.internal.b.b(new c(this.f88761g, 27));
        this.R = dagger.internal.b.b(new c(this.f88761g, 19));
        this.S = dagger.internal.b.b(new c(this.f88761g, 16));
        this.T = dagger.internal.b.b(new c(this.f88761g, 22));
        this.U = dagger.internal.b.b(new c(this.f88761g, 13));
        this.V = dagger.internal.b.b(new c(this.f88761g, 26));
        e eVarB4 = dagger.internal.b.b(new c(this.f88761g, 15));
        e eVar3 = this.f88761g;
        this.W = dagger.internal.b.b(new u1(eVar3, this.f88763i, this.f88764j, this.f88765k, this.f88766l, this.f88767m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, eVarB4, new o0(lVar, eVar3, this.f88757c)));
        this.X = dagger.internal.b.b(new b1(dagger.internal.b.b(new c(this.f88761g, 23)), this.f88757c, this.f88758d, this.A, new k0(backendConfigComponent)));
        this.Y = dagger.internal.b.b(new com.bureau.backendconfig.di.c(27, dagger.internal.b.b(new a(5)), new a(4)));
        this.Z = dagger.internal.b.b(new c(this.f88759e, 17));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        b2 b2Var = (b2) obj;
        b2Var.f12939e = (g0) this.f88760f.get();
        b2Var.f12941g = (f0) this.W.get();
        b2Var.f12942h = (IOCoroutineDispatcher) this.f88758d.get();
        b2Var.f12943i = (Gson) this.f88759e.get();
        b2Var.f12944j = (o1) this.X.get();
        BureauBackendConfigInternal bureauBackendConfigInternalBureauBackendConfig = this.f88756a.bureauBackendConfig();
        if (bureauBackendConfigInternalBureauBackendConfig == null) {
            com.google.gson.internal.c.s("Cannot return null from a non-@Nullable component method");
            return;
        }
        b2Var.f12945k = bureauBackendConfigInternalBureauBackendConfig;
        Context context = (Context) this.f88761g.get();
        context.getClass();
        Environment environment = this.b;
        environment.getClass();
        b2Var.f12946l = new d2(context, environment);
        b2Var.u = (z0) this.Y.get();
        b2Var.v = (d) this.Z.get();
    }
}
