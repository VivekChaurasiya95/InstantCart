package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;

/* JADX INFO: loaded from: classes4.dex */
public final class c2 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39382a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.c f39386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39393m;
    public final DaggerAppCompatActivity n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;

    public c2(w1 w1Var, DineoutScenesActivity dineoutScenesActivity) {
        int i2 = 0;
        this.f39382a = 0;
        this.b = w1Var;
        this.n = dineoutScenesActivity;
        int i3 = 2;
        this.o = new a2(w1Var, this, 1, i3);
        this.p = new a2(w1Var, this, i3, i3);
        this.q = new a2(w1Var, this, i2, i3);
        this.f39383c = dagger.internal.b.b(new a2(w1Var, this, 4, i3));
        this.f39384d = dagger.internal.b.b(new a2(w1Var, this, 3, i3));
        this.f39385e = dagger.internal.b.b(new a2(w1Var, this, 5, i3));
        this.f39387g = dagger.internal.b.b(new a2(w1Var, this, 6, i3));
        this.f39388h = dagger.internal.b.b(new a2(w1Var, this, 7, i3));
        this.f39389i = dagger.internal.b.b(dagger.internal.c.a(dineoutScenesActivity));
        this.f39390j = dagger.internal.b.b(new a2(w1Var, this, 9, i3));
        this.r = dagger.internal.b.b(new a2(w1Var, this, 10, i3));
        this.s = dagger.internal.b.b(new a2(w1Var, this, 8, i3));
        this.t = dagger.internal.b.b(new a2(w1Var, this, 12, i3));
        this.u = dagger.internal.b.b(new a2(w1Var, this, 11, i3));
        this.v = dagger.internal.b.b(new a2(w1Var, this, 13, i3));
        this.w = dagger.internal.b.b(new a2(w1Var, this, 14, i3));
        this.f39386f = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g((a2) this.q, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.f39391k = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((a2) this.q, w1Var.s5, w1Var.t, w1Var.j3, w1Var.N, 0));
        this.f39392l = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((a2) this.q, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.f39393m = dagger.internal.c.a(new in.swiggy.android.fragments.d((a2) this.q, w1Var.M7, w1Var.J6, i2));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39382a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((DineoutScenesActivity) obj).f27359i = (dagger.android.c) ((a2) this.q).get();
                break;
            case 1:
                ShoppingListActivity shoppingListActivity = (ShoppingListActivity) obj;
                shoppingListActivity.f27359i = (dagger.android.c) ((q4) this.t).get();
                shoppingListActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                shoppingListActivity.n = dagger.internal.b.a(w1Var.N);
                shoppingListActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                shoppingListActivity.p = (SharedPreferences) w1Var.f40459d.get();
                shoppingListActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                shoppingListActivity.r = w1Var.M0();
                shoppingListActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                shoppingListActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                shoppingListActivity.u = dagger.internal.b.a(w1Var.t);
                shoppingListActivity.v = (dagger.b) w1Var.x7.f27364a;
                break;
            default:
                ShoppingListV2Activity shoppingListV2Activity = (ShoppingListV2Activity) obj;
                shoppingListV2Activity.f27359i = (dagger.android.c) ((q4) this.u).get();
                shoppingListV2Activity.f57505k = (q4) this.v;
                shoppingListV2Activity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.f39384d.get();
                shoppingListV2Activity.r = dagger.internal.b.a(w1Var.f40463h);
                shoppingListV2Activity.s = dagger.internal.b.a(w1Var.E2);
                shoppingListV2Activity.t = dagger.internal.b.a(w1Var.t);
                shoppingListV2Activity.v = dagger.internal.b.a(this.f39388h);
                shoppingListV2Activity.w = dagger.internal.b.a(w1Var.r);
                break;
        }
    }

    public c2(w1 w1Var, ShoppingListV2Activity shoppingListV2Activity) {
        this.f39382a = 2;
        this.b = w1Var;
        this.n = shoppingListV2Activity;
        int i2 = 27;
        this.o = new q4(w1Var, this, 1, i2);
        this.p = new q4(w1Var, this, 2, i2);
        this.q = new q4(w1Var, this, 3, i2);
        this.r = new q4(w1Var, this, 4, i2);
        this.s = new q4(w1Var, this, 5, i2);
        this.t = new q4(w1Var, this, 6, i2);
        this.u = new q4(w1Var, this, 0, i2);
        this.f39383c = dagger.internal.b.b(new q4(w1Var, this, 8, i2));
        this.v = new q4(w1Var, this, 7, i2);
        this.f39384d = dagger.internal.b.b(new q4(w1Var, this, 9, i2));
        this.f39385e = dagger.internal.b.b(new q4(w1Var, this, 11, i2));
        this.f39387g = dagger.internal.b.b(new q4(w1Var, this, 12, i2));
        this.f39388h = dagger.internal.b.b(new q4(w1Var, this, 10, i2));
        this.f39389i = dagger.internal.b.b(new q4(w1Var, this, 13, i2));
        this.w = new q4(w1Var, this, 14, i2);
        this.f39390j = dagger.internal.b.b(new q4(w1Var, this, 16, i2));
        this.f39391k = new q4(w1Var, this, 17, i2);
        this.f39386f = dagger.internal.c.a(dagger.internal.d.a());
        this.f39392l = new q4(w1Var, this, 15, i2);
        this.f39393m = new q4(w1Var, this, 18, i2);
    }

    public c2(w1 w1Var, ShoppingListActivity shoppingListActivity) {
        this.f39382a = 1;
        this.b = w1Var;
        this.n = shoppingListActivity;
        int i2 = 25;
        this.o = new q4(w1Var, this, 1, i2);
        this.p = new q4(w1Var, this, 2, i2);
        this.q = new q4(w1Var, this, 3, i2);
        this.r = new q4(w1Var, this, 4, i2);
        this.s = new q4(w1Var, this, 5, i2);
        int i3 = 0;
        this.t = new q4(w1Var, this, i3, i2);
        this.f39383c = dagger.internal.b.b(new q4(w1Var, this, 9, i2));
        this.f39384d = dagger.internal.b.b(new q4(w1Var, this, 8, i2));
        this.f39385e = dagger.internal.b.b(new q4(w1Var, this, 7, i2));
        this.u = new q4(w1Var, this, 10, i2);
        this.f39386f = dagger.internal.c.a(dagger.internal.d.a());
        this.v = new q4(w1Var, this, 6, i2);
        this.f39387g = dagger.internal.b.b(new q4(w1Var, this, 11, i2));
        this.f39388h = dagger.internal.b.b(new q4(w1Var, this, 13, i2));
        this.f39389i = dagger.internal.b.b(new q4(w1Var, this, 14, i2));
        this.f39390j = dagger.internal.b.b(new q4(w1Var, this, 12, i2));
        this.f39391k = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g((q4) this.t, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.f39392l = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((q4) this.t, w1Var.s5, w1Var.t, w1Var.j3, w1Var.N, 0));
        this.f39393m = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b((q4) this.t, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.w = dagger.internal.c.a(new in.swiggy.android.fragments.d((q4) this.t, w1Var.M7, w1Var.J6, i3));
    }
}
