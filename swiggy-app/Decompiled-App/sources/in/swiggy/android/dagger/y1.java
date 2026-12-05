package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.view.Transition;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;

/* JADX INFO: loaded from: classes4.dex */
public final class y1 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DashActivity f40596a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f40598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f40599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f40600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f40601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f40602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f40603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f40604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f40605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f40606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f40607m;
    public final k n;
    public final k o;
    public final k p;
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

    public y1(w1 w1Var, DashActivity dashActivity) {
        this.b = w1Var;
        this.f40596a = dashActivity;
        int i2 = 25;
        this.f40597c = new k(w1Var, this, 1, i2);
        this.f40598d = new k(w1Var, this, 2, i2);
        this.f40599e = new k(w1Var, this, 3, i2);
        this.f40600f = new k(w1Var, this, 4, i2);
        this.f40601g = new k(w1Var, this, 5, i2);
        this.f40602h = new k(w1Var, this, 6, i2);
        this.f40603i = new k(w1Var, this, 7, i2);
        this.f40604j = new k(w1Var, this, 8, i2);
        this.f40605k = new k(w1Var, this, 9, i2);
        this.f40606l = new k(w1Var, this, 10, i2);
        this.f40607m = new k(w1Var, this, 11, i2);
        this.n = new k(w1Var, this, 12, i2);
        this.o = new k(w1Var, this, 13, i2);
        this.p = new k(w1Var, this, 0, i2);
        this.q = dagger.internal.b.b(new k(w1Var, this, 15, i2));
        this.r = dagger.internal.b.b(new k(w1Var, this, 14, i2));
        this.s = dagger.internal.b.b(new k(w1Var, this, 16, i2));
        this.t = dagger.internal.b.b(new k(w1Var, this, 17, i2));
        this.u = dagger.internal.b.b(new k(w1Var, this, 18, i2));
        this.v = dagger.internal.b.b(new k(w1Var, this, 19, i2));
        this.w = dagger.internal.b.b(new k(w1Var, this, 20, i2));
        this.x = dagger.internal.b.b(new k(w1Var, this, 21, i2));
        this.y = dagger.internal.b.b(new k(w1Var, this, 22, i2));
        this.z = dagger.internal.b.b(new k(w1Var, this, 23, i2));
        this.A = dagger.internal.b.b(new k(w1Var, this, 24, i2));
        this.B = dagger.internal.b.b(new k(w1Var, this, i2, i2));
        this.C = dagger.internal.b.b(new k(w1Var, this, 26, i2));
        this.D = dagger.internal.b.b(new k(w1Var, this, 29, i2));
        this.E = dagger.internal.b.b(new k(w1Var, this, 28, i2));
        this.F = dagger.internal.b.b(new k(w1Var, this, 27, i2));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DashActivity dashActivity = (DashActivity) obj;
        dashActivity.f27359i = (dagger.android.c) this.p.get();
        in.swiggy.android.dash.activity.a aVar = (in.swiggy.android.dash.activity.a) this.r.get();
        int iIntValue = ((Integer) this.s.get()).intValue();
        String str = (String) this.t.get();
        DashOrderDetails dashOrderDetails = (DashOrderDetails) this.u.get();
        SharedPreferences sharedPreferences = (SharedPreferences) this.b.f40459d.get();
        FeedbackLaunchItem feedbackLaunchItem = (FeedbackLaunchItem) this.v.get();
        Integer num = (Integer) this.w.get();
        dashActivity.f40719k = new in.swiggy.android.dash.activity.b(aVar, iIntValue, str, dashOrderDetails, sharedPreferences, feedbackLaunchItem, num, (String) this.y.get(), (Boolean) this.z.get());
        dashActivity.f40720l = (Transition) this.A.get();
        dashActivity.f40721m = (Transition) this.B.get();
    }
}
