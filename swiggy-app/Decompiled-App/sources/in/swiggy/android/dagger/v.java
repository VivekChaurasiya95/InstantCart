package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.reels.fragment.ReelsFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40398a = 0;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40409m;
    public final dagger.internal.e n;
    public final Object o;
    public final Object p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;

    public v(w1 w1Var, n nVar, ReelsFragment reelsFragment) {
        this.b = w1Var;
        this.p = nVar;
        this.o = reelsFragment;
        int i2 = 23;
        this.f40399c = dagger.internal.f.a(new f3(w1Var, nVar, this, 2, i2));
        this.f40400d = dagger.internal.f.a(new f3(w1Var, nVar, this, 3, i2));
        this.f40401e = dagger.internal.f.a(new f3(w1Var, nVar, this, 4, i2));
        this.q = new f3(w1Var, nVar, this, 1, i2);
        this.f40402f = dagger.internal.b.b(new f3(w1Var, nVar, this, 5, i2));
        this.f40403g = dagger.internal.b.b(new f3(w1Var, nVar, this, 6, i2));
        this.r = new f3(w1Var, nVar, this, 7, i2);
        this.s = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.t = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.L7, w1Var.K7, w1Var.o, w1Var.r, 25));
        this.u = l0.t(w1Var.L7, w1Var.K7, nVar.f40013g);
        int i3 = 23;
        this.f40404h = dagger.internal.b.b(new f3(w1Var, nVar, this, 11, i3));
        this.f40405i = dagger.internal.b.b(new f3(w1Var, nVar, this, 10, i3));
        this.f40406j = dagger.internal.b.b(new f3(w1Var, nVar, this, 12, i3));
        this.f40407k = dagger.internal.b.b(new f3(w1Var, nVar, this, 13, i3));
        this.f40408l = dagger.internal.b.b(new f3(w1Var, nVar, this, 14, i3));
        this.f40409m = dagger.internal.b.b(new f3(w1Var, nVar, this, 15, i3));
        this.n = dagger.internal.b.b(new f3(w1Var, nVar, this, 9, i3));
        this.v = new f3(w1Var, nVar, this, 8, i3);
        v1 v1Var = w1Var.r;
        this.w = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        this.x = new f3(w1Var, nVar, this, 0, 23);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40398a;
        w1 w1Var = this.b;
        dagger.internal.e eVar = this.x;
        switch (i2) {
            case 0:
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) obj;
                addressFormActivityV2.f27359i = (dagger.android.c) w1Var.o5.get();
                addressFormActivityV2.f27801k = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                addressFormActivityV2.f27802l = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                addressFormActivityV2.f27803m = (k) eVar;
                addressFormActivityV2.n = new in.swiggy.android.mxn.feature.floatingwidget.view.a(9);
                break;
            default:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                n nVar = (n) this.p;
                reelsFragment.O = (dagger.android.c) ((q4) nVar.p).get();
                reelsFragment.Q = (f3) eVar;
                reelsFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                reelsFragment.Y = dagger.internal.b.a(w1Var.E2);
                reelsFragment.c0 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                reelsFragment.C0 = new in.swiggy.android.reels.player.impl.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (Context) w1Var.f40460e.f27364a, in.swiggy.android.dagger.appanalytics.b.n((ReelsFragment) this.o), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get());
                reelsFragment.c1 = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                reelsFragment.e1 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
                reelsFragment.g1 = (SharedPreferences) w1Var.f40459d.get();
                reelsFragment.x1 = (ObservableBoolean) this.f40406j.get();
                reelsFragment.T1 = (in.swiggy.android.dynamicwidget.a) nVar.t.get();
                break;
        }
    }

    public v(w1 w1Var, AddressFormActivityV2 addressFormActivityV2) {
        this.b = w1Var;
        this.o = addressFormActivityV2;
        this.f40399c = dagger.internal.b.b(new k(w1Var, this, 2, 3));
        this.f40400d = dagger.internal.b.b(new k(w1Var, this, 3, 3));
        this.f40401e = dagger.internal.b.b(new k(w1Var, this, 1, 3));
        this.f40402f = dagger.internal.b.b(new k(w1Var, this, 5, 3));
        this.f40403g = dagger.internal.b.b(new k(w1Var, this, 4, 3));
        this.f40404h = dagger.internal.b.b(new k(w1Var, this, 7, 3));
        this.f40405i = dagger.internal.b.b(new k(w1Var, this, 8, 3));
        this.f40406j = dagger.internal.b.b(new k(w1Var, this, 6, 3));
        this.f40407k = dagger.internal.b.b(new k(w1Var, this, 10, 3));
        this.f40408l = dagger.internal.b.b(new k(w1Var, this, 11, 3));
        this.f40409m = dagger.internal.b.b(new k(w1Var, this, 9, 3));
        this.n = dagger.internal.b.b(new k(w1Var, this, 13, 3));
        this.p = dagger.internal.b.b(new k(w1Var, this, 12, 3));
        this.q = dagger.internal.b.b(new k(w1Var, this, 14, 3));
        this.r = dagger.internal.b.b(new k(w1Var, this, 15, 3));
        this.s = dagger.internal.b.b(new k(w1Var, this, 16, 3));
        this.t = dagger.internal.b.b(new k(w1Var, this, 17, 3));
        this.u = dagger.internal.b.b(new k(w1Var, this, 20, 3));
        this.v = dagger.internal.b.b(new k(w1Var, this, 19, 3));
        this.w = dagger.internal.b.b(new k(w1Var, this, 18, 3));
        this.x = new k(w1Var, this, 0, 3);
    }
}
