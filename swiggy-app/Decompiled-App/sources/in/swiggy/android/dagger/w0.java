package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40454a = 1;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40456d;

    public w0(w1 w1Var, j1 j1Var) {
        this.b = w1Var;
        this.f40455c = dagger.internal.b.b(new o0(w1Var, j1Var, this, 1, 5));
        this.f40456d = dagger.internal.b.b(new o0(w1Var, j1Var, this, 0, 5));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40454a;
        dagger.internal.e eVar = this.f40456d;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV2 = (MenuItemDetailsBottomSheetFragmentV2) obj;
                menuItemDetailsBottomSheetFragmentV2.getClass();
                menuItemDetailsBottomSheetFragmentV2.c1 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                menuItemDetailsBottomSheetFragmentV2.e1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                menuItemDetailsBottomSheetFragmentV2.g1 = (SharedPreferences) w1Var.f40459d.get();
                menuItemDetailsBottomSheetFragmentV2.p1 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                menuItemDetailsBottomSheetFragmentV2.x1 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                menuItemDetailsBottomSheetFragmentV2.y1 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                menuItemDetailsBottomSheetFragmentV2.A1 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                menuItemDetailsBottomSheetFragmentV2.C1 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                menuItemDetailsBottomSheetFragmentV2.T1 = (ICartServiceProvider) eVar.get();
                menuItemDetailsBottomSheetFragmentV2.U1 = new in.swiggy.android.customisationsheets.cart.b();
                menuItemDetailsBottomSheetFragmentV2.V1 = (IFeatureFlags) w1Var.f40463h.get();
                break;
            default:
                ScratchCardsActivity scratchCardsActivity = (ScratchCardsActivity) obj;
                scratchCardsActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                scratchCardsActivity.f57505k = this.f40455c;
                scratchCardsActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar.get();
                scratchCardsActivity.r = dagger.internal.b.a(w1Var.f40463h);
                scratchCardsActivity.s = dagger.internal.b.a(w1Var.E2);
                scratchCardsActivity.t = dagger.internal.b.a(w1Var.t);
                scratchCardsActivity.v = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                scratchCardsActivity.w = dagger.internal.b.a(w1Var.f40467l);
                break;
        }
    }

    public w0(w1 w1Var) {
        this.b = w1Var;
        this.f40455c = dagger.internal.b.b(new u3(w1Var, 0, 1));
        this.f40456d = dagger.internal.b.b(new u3(w1Var, 1, 1));
    }
}
