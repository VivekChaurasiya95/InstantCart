package in.swiggy.android.dagger;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.transformer.DineoutDigitalMenuConfigTransformer;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class e2 implements dagger.android.b {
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoDigitalMenuActivity f39513a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d2 f39514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d2 f39515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d2 f39516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d2 f39517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d2 f39518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d2 f39519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d2 f39520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d2 f39521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d2 f39522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39524m;
    public final d2 n;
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

    public e2(w1 w1Var, DoDigitalMenuActivity doDigitalMenuActivity) {
        this.b = w1Var;
        this.f39513a = doDigitalMenuActivity;
        this.f39514c = new d2(w1Var, this, 1);
        this.f39515d = new d2(w1Var, this, 2);
        this.f39516e = new d2(w1Var, this, 3);
        this.f39517f = new d2(w1Var, this, 4);
        this.f39518g = new d2(w1Var, this, 5);
        this.f39519h = new d2(w1Var, this, 6);
        this.f39520i = new d2(w1Var, this, 7);
        this.f39521j = new d2(w1Var, this, 8);
        this.f39522k = new d2(w1Var, this, 0);
        this.f39523l = dagger.internal.f.a(new d2(w1Var, this, 11));
        this.f39524m = dagger.internal.f.a(new d2(w1Var, this, 12));
        this.n = new d2(w1Var, this, 10);
        this.o = n0.j(w1Var, this, 9);
        this.p = n0.j(w1Var, this, 13);
        this.q = n0.j(w1Var, this, 15);
        this.r = n0.j(w1Var, this, 14);
        this.s = dagger.internal.b.b(dagger.internal.c.a(doDigitalMenuActivity));
        this.t = n0.j(w1Var, this, 18);
        this.u = n0.j(w1Var, this, 19);
        this.v = n0.j(w1Var, this, 21);
        this.w = n0.j(w1Var, this, 20);
        this.x = n0.j(w1Var, this, 22);
        this.y = n0.j(w1Var, this, 17);
        this.z = n0.j(w1Var, this, 24);
        this.A = n0.j(w1Var, this, 23);
        this.B = n0.j(w1Var, this, 25);
        this.C = n0.j(w1Var, this, 26);
        this.D = n0.j(w1Var, this, 27);
        this.E = n0.j(w1Var, this, 28);
        this.F = n0.j(w1Var, this, 16);
        this.G = n0.j(w1Var, this, 29);
        this.H = n0.j(w1Var, this, 31);
        this.I = n0.j(w1Var, this, 32);
        this.J = n0.j(w1Var, this, 30);
        this.K = n0.j(w1Var, this, 33);
    }

    public final in.swiggy.android.dodigitalmenu.repository.a a() {
        w1 w1Var = this.b;
        int i2 = 0;
        return new in.swiggy.android.dodigitalmenu.repository.a((in.swiggy.android.dodigitalmenu.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dodigitalmenu.api.b.class), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.tejas.api.c) this.f39523l.get(), new in.swiggy.android.dodigitalmenu.transformers.e(), new in.swiggy.android.dodigitalmenu.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.f39524m.get()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), new in.swiggy.android.dodigitalmenu.transformers.b(new DineoutDigitalMenuConfigTransformer()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), new in.swiggy.android.dodigitalmenu.transformers.f(i2), new in.swiggy.android.dodigitalmenu.transformers.c(i2), new in.swiggy.android.dodigitalmenu.transformers.f(1), new in.swiggy.android.dodigitalmenu.transformers.c(i2), new in.swiggy.android.dodigitalmenu.transformers.f(4), new in.swiggy.android.dodigitalmenu.transformers.c(0), new in.swiggy.android.dodigitalmenu.transformers.f(3), new in.swiggy.android.dodigitalmenu.transformers.c(0), new in.swiggy.android.dodigitalmenu.transformers.f(2), new in.swiggy.android.dodigitalmenu.transformers.c(0), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DoDigitalMenuActivity doDigitalMenuActivity = (DoDigitalMenuActivity) obj;
        doDigitalMenuActivity.f27359i = (dagger.android.c) this.f39522k.get();
        doDigitalMenuActivity.f46082l = (ViewModelProvider.Factory) this.o.get();
        doDigitalMenuActivity.f46083m = (in.swiggy.android.navigation.a) this.p.get();
        w1 w1Var = this.b;
        doDigitalMenuActivity.n = (ICartOperationsService) w1Var.A0.get();
        doDigitalMenuActivity.o = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        doDigitalMenuActivity.p = (in.swiggy.android.apputils.f) w1Var.H5.get();
        doDigitalMenuActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
    }
}
