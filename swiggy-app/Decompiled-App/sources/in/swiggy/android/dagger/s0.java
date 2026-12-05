package in.swiggy.android.dagger;

import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.tejas.feature.otprequest.api.IRequestOtpApi;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40249a = 5;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40258k;

    public s0(w1 w1Var, e4 e4Var, OtpFragmentV3 otpFragmentV3) {
        this.f40250c = w1Var;
        this.f40252e = e4Var;
        this.b = otpFragmentV3;
        this.f40251d = dagger.internal.b.b(new r4(w1Var, this, 1));
        this.f40253f = dagger.internal.b.b(new r4(w1Var, this, 2));
        this.f40254g = new r4(w1Var, this, 0);
        this.f40255h = dagger.internal.b.b(new r4(w1Var, this, 5));
        this.f40256i = dagger.internal.b.b(new r4(w1Var, this, 4));
        this.f40257j = dagger.internal.b.b(new r4(w1Var, this, 3));
        this.f40258k = dagger.internal.b.b(new r4(w1Var, this, 6));
    }

    public in.swiggy.android.tejas.feature.otprequest.repository.b a() {
        Retrofit retrofit = (Retrofit) this.f40250c.G3.get();
        in.swiggy.android.tejas.feature.otprequest.di.b.Companion.getClass();
        retrofit.getClass();
        IRequestOtpApi iRequestOtpApi = (IRequestOtpApi) retrofit.create(IRequestOtpApi.class);
        com.facebook.appevents.internal.e.i(iRequestOtpApi);
        return new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40249a;
        dagger.internal.e eVar = this.f40254g;
        dagger.internal.e eVar2 = this.f40251d;
        dagger.internal.e eVar3 = this.f40258k;
        Object obj2 = this.f40252e;
        w1 w1Var = this.f40250c;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (k) eVar3;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            case 1:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment2 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment2.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                menuItemDetailsBottomSheetV4Fragment2.A1 = (a2) eVar3;
                menuItemDetailsBottomSheetV4Fragment2.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment2.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment2.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            case 2:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment3 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment3.x1 = (dagger.android.c) ((v3) ((z3) obj2).K).get();
                menuItemDetailsBottomSheetV4Fragment3.A1 = (a2) eVar3;
                menuItemDetailsBottomSheetV4Fragment3.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment3.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment3.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment4 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment4.x1 = (dagger.android.c) ((v3) ((z3) obj2).L).get();
                menuItemDetailsBottomSheetV4Fragment4.A1 = (v3) eVar3;
                menuItemDetailsBottomSheetV4Fragment4.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment4.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment4.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            case 4:
                OtpFragmentV3 otpFragmentV3 = (OtpFragmentV3) obj;
                otpFragmentV3.O = (dagger.android.c) ((e4) obj2).f39544i.get();
                otpFragmentV3.Q = (r4) eVar;
                otpFragmentV3.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                otpFragmentV3.Y = dagger.internal.b.a(w1Var.E2);
                otpFragmentV3.p0 = (in.swiggy.android.nux.onboarding.services.c) this.f40257j.get();
                otpFragmentV3.A0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar3.get();
                otpFragmentV3.C0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                otpFragmentV3.c1 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 5:
                PrintActivity printActivity = (PrintActivity) obj;
                printActivity.f27359i = (dagger.android.c) ((q4) eVar).get();
                printActivity.f57505k = (q4) this.f40255h;
                printActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar2.get();
                printActivity.r = dagger.internal.b.a(w1Var.f40463h);
                printActivity.s = dagger.internal.b.a(w1Var.E2);
                printActivity.t = dagger.internal.b.a(w1Var.t);
                break;
            case 6:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment5 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment5.x1 = (dagger.android.c) ((q4) ((n) obj2).p).get();
                menuItemDetailsBottomSheetV4Fragment5.A1 = (q4) eVar3;
                menuItemDetailsBottomSheetV4Fragment5.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment5.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment5.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            default:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment6 = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment6.x1 = (dagger.android.c) ((q4) ((y0) obj2).Y).get();
                menuItemDetailsBottomSheetV4Fragment6.A1 = (q4) eVar3;
                menuItemDetailsBottomSheetV4Fragment6.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment6.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment6.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
        }
    }

    public s0(w1 w1Var, g1 g1Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40250c = w1Var;
        this.f40252e = g1Var;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 9;
        this.f40253f = new k(w1Var, this, 1, i2);
        this.f40254g = new k(w1Var, this, 2, i2);
        this.f40255h = new k(w1Var, this, 3, i2);
        this.f40256i = new k(w1Var, this, 4, i2);
        this.f40257j = new k(w1Var, this, 5, i2);
        this.f40258k = new k(w1Var, this, 0, i2);
        this.f40251d = dagger.internal.b.b(new k(w1Var, this, 6, i2));
    }

    public s0(w1 w1Var, z3 z3Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40250c = w1Var;
        this.f40252e = z3Var;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        this.f40253f = new a2(w1Var, this, 1, 23);
        this.f40254g = new a2(w1Var, this, 2, 23);
        this.f40255h = new a2(w1Var, this, 3, 23);
        this.f40256i = new a2(w1Var, this, 4, 23);
        this.f40257j = new a2(w1Var, this, 5, 23);
        this.f40258k = new a2(w1Var, this, 0, 23);
        this.f40251d = dagger.internal.b.b(new a2(w1Var, this, 6, 23));
    }

    public s0(w1 w1Var, z3 z3Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment, byte b) {
        this.f40250c = w1Var;
        this.f40252e = z3Var;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        this.f40253f = new v3(w1Var, this, 1, 8);
        this.f40254g = new v3(w1Var, this, 2, 8);
        this.f40255h = new v3(w1Var, this, 3, 8);
        this.f40256i = new v3(w1Var, this, 4, 8);
        this.f40257j = new v3(w1Var, this, 5, 8);
        this.f40258k = new v3(w1Var, this, 0, 8);
        this.f40251d = dagger.internal.b.b(new v3(w1Var, this, 6, 8));
    }

    public s0(w1 w1Var, PrintActivity printActivity) {
        this.f40250c = w1Var;
        this.b = printActivity;
        int i2 = 2;
        this.f40252e = new q4(w1Var, this, 1, i2);
        this.f40253f = new q4(w1Var, this, i2, i2);
        this.f40254g = new q4(w1Var, this, 0, i2);
        this.f40255h = new q4(w1Var, this, 3, i2);
        this.f40251d = dagger.internal.b.b(new q4(w1Var, this, 4, i2));
        this.f40256i = dagger.internal.b.b(new q4(w1Var, this, 6, i2));
        this.f40257j = dagger.internal.b.b(new q4(w1Var, this, 5, i2));
        this.f40258k = dagger.internal.b.b(new q4(w1Var, this, 7, i2));
    }

    public s0(w1 w1Var, y0 y0Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40250c = w1Var;
        this.f40252e = y0Var;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 10;
        this.f40253f = new q4(w1Var, this, 1, i2);
        this.f40254g = new q4(w1Var, this, 2, i2);
        this.f40255h = new q4(w1Var, this, 3, i2);
        this.f40256i = new q4(w1Var, this, 4, i2);
        this.f40257j = new q4(w1Var, this, 5, i2);
        this.f40258k = new q4(w1Var, this, 0, i2);
        this.f40251d = dagger.internal.b.b(new q4(w1Var, this, 6, i2));
    }

    public s0(w1 w1Var, n nVar, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40250c = w1Var;
        this.f40252e = nVar;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 5;
        this.f40253f = new q4(w1Var, this, 1, i2);
        this.f40254g = new q4(w1Var, this, 2, i2);
        this.f40255h = new q4(w1Var, this, 3, i2);
        this.f40256i = new q4(w1Var, this, 4, i2);
        this.f40257j = new q4(w1Var, this, i2, i2);
        this.f40258k = new q4(w1Var, this, 0, i2);
        this.f40251d = dagger.internal.b.b(new q4(w1Var, this, 6, i2));
    }

    public s0(w1 w1Var, m3 m3Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40250c = w1Var;
        this.f40252e = m3Var;
        this.b = menuItemDetailsBottomSheetV4Fragment;
        this.f40253f = new a2(w1Var, this, 1, 18);
        this.f40254g = new a2(w1Var, this, 2, 18);
        this.f40255h = new a2(w1Var, this, 3, 18);
        this.f40256i = new a2(w1Var, this, 4, 18);
        this.f40257j = new a2(w1Var, this, 5, 18);
        this.f40258k = new a2(w1Var, this, 0, 18);
        this.f40251d = dagger.internal.b.b(new a2(w1Var, this, 6, 18));
    }
}
