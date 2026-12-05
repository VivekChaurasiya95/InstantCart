package in.swiggy.android.dagger;

import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.feature.search.srp.improductdescription.InstamartProductDescriptionFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40528a = 2;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f40530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f40532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40538l;

    public x0(w1 w1Var, a0 a0Var, InstamartProductDescriptionFragment instamartProductDescriptionFragment) {
        this.b = w1Var;
        this.f40532f = a0Var;
        this.f40531e = instamartProductDescriptionFragment;
        this.f40529c = dagger.internal.b.b(new v3(w1Var, this, 2, 3));
        this.f40530d = dagger.internal.b.b(new v3(w1Var, this, 1, 3));
        this.f40533g = dagger.internal.b.b(new v3(w1Var, this, 4, 3));
        dagger.internal.e eVarB = dagger.internal.b.b(new v3(w1Var, this, 3, 3));
        this.f40534h = eVarB;
        this.f40535i = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.U8, w1Var.N, eVarB, w1Var.t, w1Var.f40466k, w1Var.f40459d, this.f40529c, w1Var.f40467l, 2));
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        this.f40536j = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.K7, w1Var.L7, 3));
        this.f40537k = dagger.internal.b.b(new v3(w1Var, this, 5, 3));
        this.f40538l = new v3(w1Var, this, 0, 3);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40528a;
        Object obj2 = this.f40530d;
        Object obj3 = this.f40531e;
        Object obj4 = this.f40532f;
        w1 w1Var = this.b;
        dagger.internal.e eVar = this.f40538l;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((j1) obj4).B.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (o0) eVar;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) ((dagger.internal.e) obj2).get();
                break;
            case 1:
                CombinedInventoryActivity combinedInventoryActivity = (CombinedInventoryActivity) obj;
                combinedInventoryActivity.f27359i = (dagger.android.c) ((k) this.f40533g).get();
                combinedInventoryActivity.f45723l = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 2:
                InstamartProductDescriptionFragment instamartProductDescriptionFragment = (InstamartProductDescriptionFragment) obj;
                a0 a0Var = (a0) obj4;
                instamartProductDescriptionFragment.O = (dagger.android.c) ((v3) a0Var.f39301e).get();
                instamartProductDescriptionFragment.Q = (v3) eVar;
                instamartProductDescriptionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                instamartProductDescriptionFragment.Y = dagger.internal.b.a(w1Var.E2);
                instamartProductDescriptionFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                instamartProductDescriptionFragment.A0 = new in.swiggy.android.customisationsheets.cart.b();
                instamartProductDescriptionFragment.C0 = (ICartServiceProvider) a0Var.f39300d.get();
                break;
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment2 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment2.x1 = (dagger.android.c) ((l4) obj2).o.get();
                menuItemDetailsBottomSheetV4Fragment2.A1 = (v3) eVar;
                menuItemDetailsBottomSheetV4Fragment2.Z1 = (in.swiggy.android.widgetitem.dishfirst.kit.c) ((n4) obj4).H.get();
                menuItemDetailsBottomSheetV4Fragment2.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment2.h2 = (in.swiggy.android.menupage.menuclickservice.a) this.f40529c.get();
                break;
            case 4:
                MiniOverlayFragment miniOverlayFragment = (MiniOverlayFragment) obj;
                miniOverlayFragment.x1 = (dagger.android.c) ((v3) ((w3) obj3).D).get();
                miniOverlayFragment.A1 = (v3) eVar;
                break;
            default:
                MiniOverlayFragment miniOverlayFragment2 = (MiniOverlayFragment) obj;
                miniOverlayFragment2.x1 = (dagger.android.c) ((q4) ((c2) obj3).u).get();
                miniOverlayFragment2.A1 = (q4) eVar;
                break;
        }
    }

    public x0(w1 w1Var, j1 j1Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.b = w1Var;
        this.f40532f = j1Var;
        this.f40531e = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 6;
        this.f40529c = dagger.internal.b.b(new o0(w1Var, j1Var, this, 1, i2));
        this.f40533g = new o0(w1Var, j1Var, this, 2, i2);
        this.f40534h = new o0(w1Var, j1Var, this, 3, i2);
        this.f40535i = new o0(w1Var, j1Var, this, 4, i2);
        this.f40536j = new o0(w1Var, j1Var, this, 5, i2);
        this.f40537k = new o0(w1Var, j1Var, this, 6, i2);
        this.f40538l = new o0(w1Var, j1Var, this, 0, i2);
        this.f40530d = dagger.internal.b.b(new o0(w1Var, j1Var, this, 7, i2));
    }

    public x0(w1 w1Var, c2 c2Var) {
        this.b = w1Var;
        this.f40531e = c2Var;
        int i2 = 19;
        this.f40529c = dagger.internal.f.a(new q4(w1Var, this, 2, i2));
        this.f40530d = dagger.internal.f.a(new q4(w1Var, this, 3, i2));
        this.f40532f = new q4(w1Var, this, 1, i2);
        this.f40533g = new q4(w1Var, this, 4, i2);
        this.f40534h = new q4(w1Var, this, 6, i2);
        this.f40535i = new q4(w1Var, this, 7, i2);
        this.f40536j = new q4(w1Var, this, 5, i2);
        this.f40537k = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f40538l = new q4(w1Var, this, 0, i2);
    }

    public x0(w1 w1Var, w3 w3Var) {
        this.b = w1Var;
        this.f40531e = w3Var;
        this.f40529c = dagger.internal.f.a(new v3(w1Var, this, 2, 22));
        this.f40530d = dagger.internal.f.a(new v3(w1Var, this, 3, 22));
        this.f40532f = new v3(w1Var, this, 1, 22);
        this.f40533g = new v3(w1Var, this, 4, 22);
        this.f40534h = new v3(w1Var, this, 6, 22);
        this.f40535i = new v3(w1Var, this, 7, 22);
        this.f40536j = new v3(w1Var, this, 5, 22);
        this.f40537k = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f40538l = new v3(w1Var, this, 0, 22);
    }

    public x0(w1 w1Var, n4 n4Var, l4 l4Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.b = w1Var;
        this.f40532f = n4Var;
        this.f40530d = l4Var;
        this.f40531e = menuItemDetailsBottomSheetV4Fragment;
        this.f40533g = new v3(w1Var, this, 1, 19);
        this.f40534h = new v3(w1Var, this, 2, 19);
        this.f40535i = new v3(w1Var, this, 3, 19);
        this.f40536j = new v3(w1Var, this, 4, 19);
        this.f40537k = new v3(w1Var, this, 5, 19);
        this.f40538l = new v3(w1Var, this, 0, 19);
        this.f40529c = dagger.internal.b.b(new v3(w1Var, this, 6, 19));
    }

    public x0(w1 w1Var, CombinedInventoryActivity combinedInventoryActivity) {
        this.b = w1Var;
        this.f40531e = new k(w1Var, this, 1, 15);
        this.f40532f = new k(w1Var, this, 2, 15);
        this.f40533g = new k(w1Var, this, 0, 15);
        this.f40529c = dagger.internal.b.b(new k(w1Var, this, 3, 15));
        this.f40530d = dagger.internal.b.b(dagger.internal.c.a(combinedInventoryActivity));
        this.f40534h = dagger.internal.b.b(new k(w1Var, this, 5, 15));
        this.f40535i = dagger.internal.b.b(new k(w1Var, this, 6, 15));
        this.f40536j = dagger.internal.b.b(new k(w1Var, this, 4, 15));
        this.f40537k = dagger.internal.b.b(new k(w1Var, this, 7, 15));
        this.f40538l = dagger.internal.b.b(new k(w1Var, this, 8, 15));
    }
}
