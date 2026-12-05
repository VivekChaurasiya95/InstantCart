package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class e1 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39501a = 0;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f39504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f39509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f39510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f39511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BaseFragment f39512m;
    public final dagger.android.b n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;

    public e1(w1 w1Var, s0 s0Var, PrintPreviewFragment printPreviewFragment) {
        this.b = w1Var;
        this.n = s0Var;
        this.f39512m = printPreviewFragment;
        int i2 = 21;
        this.o = new f3(w1Var, s0Var, this, 1, i2);
        this.p = new f3(w1Var, s0Var, this, 0, i2);
        this.f39502c = dagger.internal.b.b(new f3(w1Var, s0Var, this, 4, i2));
        this.f39503d = dagger.internal.b.b(new f3(w1Var, s0Var, this, 3, i2));
        f3 f3Var = new f3(w1Var, s0Var, this, 5, i2);
        this.q = f3Var;
        this.f39504e = dagger.internal.c.a(new in.swiggy.android.feature.print.viewmodels.c0(f3Var, w1Var.K7, w1Var.L7));
        int i3 = 21;
        this.f39505f = dagger.internal.f.a(new f3(w1Var, s0Var, this, 7, i3));
        this.f39506g = dagger.internal.f.a(new f3(w1Var, s0Var, this, 8, i3));
        dagger.internal.e eVarB = dagger.internal.b.b(new f3(w1Var, s0Var, this, 6, i3));
        this.f39507h = eVarB;
        this.f39508i = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.N, eVarB, this.f39503d, w1Var.f40467l, 11));
        this.f39509j = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f39503d, w1Var.N, this.f39507h, 8));
        this.f39510k = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.q, w1Var.f40467l, w1Var.I, s0Var.f40257j, w1Var.E3, w1Var.f40463h, w1Var.N, w1Var.r, this.f39503d, 1));
        this.f39511l = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.r = new f3(w1Var, s0Var, this, 2, 21);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39501a;
        w1 w1Var = this.b;
        dagger.internal.e eVar = this.r;
        switch (i2) {
            case 0:
                CameraFragment cameraFragment = (CameraFragment) obj;
                f0 f0Var = (f0) this.n;
                cameraFragment.O = (dagger.android.c) ((q4) f0Var.f39574e).get();
                cameraFragment.Q = (k) eVar;
                cameraFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                cameraFragment.Y = dagger.internal.b.a(w1Var.E2);
                cameraFragment.c0 = (SharedPreferences) w1Var.f40459d.get();
                break;
            default:
                PrintPreviewFragment printPreviewFragment = (PrintPreviewFragment) obj;
                printPreviewFragment.O = (dagger.android.c) ((f3) this.p).get();
                printPreviewFragment.Q = (f3) eVar;
                printPreviewFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                printPreviewFragment.Y = dagger.internal.b.a(w1Var.E2);
                printPreviewFragment.c0 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                printPreviewFragment.p0 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
        }
    }

    public e1(w1 w1Var, f0 f0Var, CameraFragment cameraFragment) {
        this.b = w1Var;
        this.n = f0Var;
        this.f39512m = cameraFragment;
        int i2 = 1;
        int i3 = 12;
        this.f39502c = dagger.internal.b.b(new k(w1Var, this, i2, i3));
        int i4 = 2;
        this.f39503d = dagger.internal.b.b(new k(w1Var, this, i4, i3));
        int i5 = 3;
        this.f39505f = dagger.internal.f.a(new k(w1Var, this, i5, i3));
        this.f39506g = dagger.internal.f.a(new k(w1Var, this, 4, i3));
        this.f39504e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.N, w1Var.f40465j, i5));
        this.f39507h = dagger.internal.b.b(new k(w1Var, this, 6, i3));
        dagger.internal.e eVarB = dagger.internal.b.b(new k(w1Var, this, 5, i3));
        this.o = eVarB;
        this.f39508i = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, eVarB, w1Var.U7, 2));
        this.f39509j = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, w1Var.L7, w1Var.N, w1Var.Tb, 3));
        this.f39510k = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(this.o, w1Var.N, i4));
        this.f39511l = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.N, i2));
        this.p = dagger.internal.b.b(new k(w1Var, this, 7, i3));
        this.q = dagger.internal.b.b(new k(w1Var, this, 8, i3));
        this.r = new k(w1Var, this, 0, i3);
    }
}
