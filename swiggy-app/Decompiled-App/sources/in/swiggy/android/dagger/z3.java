package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class z3 implements dagger.android.b {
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
    public final /* synthetic */ int f40686a = 1;
    public final com.moengage.core.internal.repository.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f40689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40697m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.c v;
    public final dagger.internal.c w;
    public final dagger.internal.c x;
    public final MvvmSwiggyBaseActivity y;
    public final dagger.internal.e z;

    public z3(w1 w1Var, com.moengage.core.internal.repository.e eVar, IrctcActivity irctcActivity) {
        int i2 = 0;
        this.f40687c = w1Var;
        this.b = eVar;
        this.y = irctcActivity;
        int i3 = 5;
        this.z = new v3(w1Var, this, 1, i3);
        this.A = new v3(w1Var, this, 2, i3);
        this.B = new v3(w1Var, this, 3, i3);
        this.C = new v3(w1Var, this, 4, i3);
        this.D = new v3(w1Var, this, i3, i3);
        this.E = new v3(w1Var, this, 6, i3);
        this.F = new v3(w1Var, this, 7, i3);
        this.G = new v3(w1Var, this, 8, i3);
        this.H = new v3(w1Var, this, 9, i3);
        this.I = new v3(w1Var, this, 10, i3);
        this.J = new v3(w1Var, this, 11, i3);
        this.K = new v3(w1Var, this, i2, i3);
        this.f40688d = dagger.internal.b.b(new v3(w1Var, this, 12, i3));
        this.f40690f = dagger.internal.b.b(new v3(w1Var, this, 13, i3));
        this.f40691g = dagger.internal.b.b(new v3(w1Var, this, 15, i3));
        this.f40692h = dagger.internal.b.b(new v3(w1Var, this, 14, i3));
        this.f40693i = dagger.internal.b.b(dagger.internal.c.a(irctcActivity));
        this.f40694j = dagger.internal.b.b(new v3(w1Var, this, 17, i3));
        this.f40695k = dagger.internal.b.b(new v3(w1Var, this, 16, i3));
        this.f40696l = dagger.internal.b.b(new v3(w1Var, this, 19, i3));
        this.f40697m = dagger.internal.b.b(new v3(w1Var, this, 18, i3));
        this.n = dagger.internal.b.b(new v3(w1Var, this, 20, i3));
        this.o = dagger.internal.b.b(new v3(w1Var, this, 22, i3));
        this.p = dagger.internal.b.b(new v3(w1Var, this, 23, i3));
        this.q = dagger.internal.b.b(new v3(w1Var, this, 21, i3));
        this.r = dagger.internal.b.b(new v3(w1Var, this, 24, i3));
        this.s = dagger.internal.b.b(new v3(w1Var, this, 25, i3));
        this.t = dagger.internal.b.b(new v3(w1Var, this, 26, i3));
        this.u = dagger.internal.b.b(new v3(w1Var, this, 27, i3));
        this.f40689e = dagger.internal.c.a(new in.swiggy.android.discovery.gifting.g(w1Var.r, w1Var.B9, w1Var.f40461f, w1Var.f40465j, dagger.internal.c.a(dagger.internal.d.a()), w1Var.v9));
        this.L = dagger.internal.b.b(new v3(w1Var, this, 28, i3));
        this.v = dagger.internal.c.a(new in.swiggy.android.fragments.d((v3) this.K, w1Var.M7, w1Var.J6, i2));
        this.w = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((v3) this.K, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.x = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g((v3) this.K, w1Var.p5, w1Var.N, w1Var.r, 1));
    }

    public in.swiggy.android.tejas.feature.crosspollination.repository.b a() {
        return new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) this.f40687c.G3.get()));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40686a;
        dagger.internal.e eVar = this.f40688d;
        w1 w1Var = this.f40687c;
        switch (i2) {
            case 0:
                IrctcActivity irctcActivity = (IrctcActivity) obj;
                irctcActivity.f27359i = (dagger.android.c) ((v3) this.K).get();
                irctcActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                irctcActivity.n = dagger.internal.b.a(w1Var.N);
                irctcActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                irctcActivity.p = (SharedPreferences) w1Var.f40459d.get();
                irctcActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                irctcActivity.r = w1Var.M0();
                irctcActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                irctcActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                irctcActivity.u = dagger.internal.b.a(w1Var.t);
                irctcActivity.v = (dagger.b) w1Var.x7.f27364a;
                irctcActivity.A = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                irctcActivity.B = (in.swiggy.android.commonsui.rv.b) eVar.get();
                irctcActivity.C = (in.swiggy.android.commonsui.rv.c) this.f40690f.get();
                irctcActivity.D = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                irctcActivity.E = dagger.internal.b.a(w1Var.v);
                irctcActivity.F = dagger.internal.b.a(w1Var.Fb);
                irctcActivity.G = (ICartOperationsService) w1Var.A0.get();
                break;
            default:
                LandingCollectionListingActivity landingCollectionListingActivity = (LandingCollectionListingActivity) obj;
                dagger.internal.e eVar2 = this.L;
                landingCollectionListingActivity.f27359i = (dagger.android.c) ((v3) eVar2).get();
                landingCollectionListingActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                landingCollectionListingActivity.n = dagger.internal.b.a(w1Var.N);
                landingCollectionListingActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                landingCollectionListingActivity.p = (SharedPreferences) w1Var.f40459d.get();
                landingCollectionListingActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                landingCollectionListingActivity.r = w1Var.M0();
                landingCollectionListingActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                landingCollectionListingActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                landingCollectionListingActivity.u = dagger.internal.b.a(w1Var.t);
                landingCollectionListingActivity.v = (dagger.b) w1Var.x7.f27364a;
                landingCollectionListingActivity.A = (in.swiggy.android.commonsui.rv.b) eVar.get();
                landingCollectionListingActivity.B = (dagger.android.c) ((v3) eVar2).get();
                landingCollectionListingActivity.C = (SharedPreferences) w1Var.f40459d.get();
                landingCollectionListingActivity.D = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                break;
        }
    }

    public z3(w1 w1Var, com.moengage.core.internal.repository.e eVar, LandingCollectionListingActivity landingCollectionListingActivity) {
        this.f40687c = w1Var;
        this.b = eVar;
        this.y = landingCollectionListingActivity;
        int i2 = 10;
        this.z = new v3(w1Var, this, 1, i2);
        this.A = new v3(w1Var, this, 2, i2);
        this.B = new v3(w1Var, this, 3, i2);
        this.C = new v3(w1Var, this, 4, i2);
        this.D = new v3(w1Var, this, 5, i2);
        this.E = new v3(w1Var, this, 6, i2);
        this.F = new v3(w1Var, this, 7, i2);
        this.G = new v3(w1Var, this, 8, i2);
        this.H = new v3(w1Var, this, 9, i2);
        this.I = new v3(w1Var, this, i2, i2);
        this.J = new v3(w1Var, this, 11, i2);
        this.K = new v3(w1Var, this, 12, i2);
        int i3 = 0;
        this.L = new v3(w1Var, this, i3, i2);
        this.f40688d = dagger.internal.b.b(new v3(w1Var, this, 13, i2));
        dagger.internal.c cVarA = dagger.internal.c.a(landingCollectionListingActivity);
        this.f40689e = cVarA;
        this.f40690f = dagger.internal.b.b(cVarA);
        this.f40691g = dagger.internal.b.b(new v3(w1Var, this, 15, i2));
        this.f40692h = dagger.internal.b.b(new v3(w1Var, this, 14, i2));
        this.f40693i = dagger.internal.b.b(this.f40689e);
        this.f40694j = dagger.internal.b.b(new v3(w1Var, this, 17, i2));
        this.f40695k = dagger.internal.b.b(new v3(w1Var, this, 16, i2));
        this.f40696l = dagger.internal.b.b(new v3(w1Var, this, 19, i2));
        this.f40697m = dagger.internal.b.b(new v3(w1Var, this, 18, i2));
        this.n = dagger.internal.b.b(new v3(w1Var, this, 20, i2));
        this.o = dagger.internal.b.b(new v3(w1Var, this, 22, i2));
        this.p = dagger.internal.b.b(new v3(w1Var, this, 23, i2));
        this.q = dagger.internal.b.b(new v3(w1Var, this, 21, i2));
        this.r = dagger.internal.b.b(new v3(w1Var, this, 24, i2));
        this.s = dagger.internal.b.b(new v3(w1Var, this, 25, i2));
        this.t = dagger.internal.b.b(new v3(w1Var, this, 26, i2));
        this.u = dagger.internal.b.b(new v3(w1Var, this, 27, i2));
        this.v = dagger.internal.c.a(new in.swiggy.android.fragments.d((v3) this.L, w1Var.M7, w1Var.J6, i3));
        this.w = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((v3) this.L, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.x = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g((v3) this.L, w1Var.p5, w1Var.N, w1Var.r, 1));
    }
}
