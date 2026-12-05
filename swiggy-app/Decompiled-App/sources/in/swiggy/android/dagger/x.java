package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.nux.fragments.V2SignUpFragment;
import in.swiggy.android.nux.login.LoginFragment;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40520a = 11;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fragment f40522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.android.b f40523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40527i;

    public x(w1 w1Var, l lVar, LoginFragment loginFragment) {
        this.b = w1Var;
        this.f40523e = lVar;
        this.f40522d = loginFragment;
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.f40465j, w1Var.f40463h, w1Var.f40467l, w1Var.f40459d, w1Var.r, w1Var.j8, lVar.f39855j, w1Var.M5, w1Var.X, w1Var.P, 1));
        this.f40521c = dagger.internal.b.b(new v3(w1Var, this, 1, 13));
        this.f40524f = dagger.internal.b.b(new v3(w1Var, this, 2, 13));
        this.f40526h = new v3(w1Var, this, 3, 13);
        this.f40527i = new v3(w1Var, this, 0, 13);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40520a;
        dagger.internal.e eVar = this.f40525g;
        dagger.internal.e eVar2 = this.f40521c;
        dagger.internal.e eVar3 = this.f40526h;
        w1 w1Var = this.b;
        dagger.internal.e eVar4 = this.f40527i;
        dagger.android.b bVar = this.f40523e;
        switch (i2) {
            case 0:
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) obj;
                alternativeSelectionFragment.N = (dagger.android.c) ((y1) bVar).p.get();
                alternativeSelectionFragment.R = new in.swiggy.android.dash.alternativeselection.f((ArrayList) eVar2.get(), (DashItem) this.f40524f.get(), (String) eVar.get(), (String) eVar3.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new com.google.android.exoplayer2.text.pgs.c((AlternativeSelectionFragment) this.f40522d), new in.swiggy.android.tejas.feature.statusupdate.a(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) eVar4.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                break;
            case 1:
                LocationAddressHalfFragment locationAddressHalfFragment = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment.x1 = (dagger.android.c) ((g1) bVar).K.get();
                locationAddressHalfFragment.A1 = (k) eVar4;
                locationAddressHalfFragment.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                locationAddressHalfFragment.a2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                locationAddressHalfFragment.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                locationAddressHalfFragment.c2 = (in.swiggy.android.locationhalfcard.a) eVar2.get();
                locationAddressHalfFragment.d2 = (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var.J7.get();
                break;
            case 2:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.x1 = (dagger.android.c) ((g1) bVar).K.get();
                menuOutletSelectorFragment.A1 = (k) eVar4;
                menuOutletSelectorFragment.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar3.get();
                menuOutletSelectorFragment.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 3:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment.x1 = (dagger.android.c) ((g1) bVar).K.get();
                voucherDetailCardFragment.A1 = (k) eVar4;
                voucherDetailCardFragment.a2 = (in.swiggy.android.discovery.services.a) eVar3.get();
                voucherDetailCardFragment.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 4:
                VoucherDetailCardFragment voucherDetailCardFragment2 = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment2.x1 = (dagger.android.c) ((a2) ((n) bVar).p).get();
                voucherDetailCardFragment2.A1 = (k) eVar4;
                voucherDetailCardFragment2.a2 = (in.swiggy.android.discovery.services.a) eVar3.get();
                voucherDetailCardFragment2.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 5:
                LocationAddressHalfFragment locationAddressHalfFragment2 = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment2.x1 = (dagger.android.c) ((m3) bVar).C0.get();
                locationAddressHalfFragment2.A1 = (a2) eVar4;
                locationAddressHalfFragment2.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                locationAddressHalfFragment2.a2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                locationAddressHalfFragment2.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                locationAddressHalfFragment2.c2 = (in.swiggy.android.locationhalfcard.a) eVar2.get();
                locationAddressHalfFragment2.d2 = (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var.J7.get();
                break;
            case 6:
                LocationAddressHalfFragment locationAddressHalfFragment3 = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment3.x1 = (dagger.android.c) ((v3) ((z3) bVar).K).get();
                locationAddressHalfFragment3.A1 = (a2) eVar4;
                locationAddressHalfFragment3.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                locationAddressHalfFragment3.a2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                locationAddressHalfFragment3.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                locationAddressHalfFragment3.c2 = (in.swiggy.android.locationhalfcard.a) eVar2.get();
                locationAddressHalfFragment3.d2 = (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var.J7.get();
                break;
            case 7:
                LocationAddressHalfFragment locationAddressHalfFragment4 = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment4.x1 = (dagger.android.c) ((v3) ((z3) bVar).L).get();
                locationAddressHalfFragment4.A1 = (v3) eVar4;
                locationAddressHalfFragment4.Z1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                locationAddressHalfFragment4.a2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                locationAddressHalfFragment4.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                locationAddressHalfFragment4.c2 = (in.swiggy.android.locationhalfcard.a) eVar2.get();
                locationAddressHalfFragment4.d2 = (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var.J7.get();
                break;
            case 8:
                LoginFragment loginFragment = (LoginFragment) obj;
                loginFragment.O = (dagger.android.c) ((v3) ((l) bVar).f39851f).get();
                loginFragment.Q = (v3) eVar4;
                loginFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                loginFragment.Y = dagger.internal.b.a(w1Var.E2);
                loginFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
            case 9:
                NotificationPermissionFragment notificationPermissionFragment = (NotificationPermissionFragment) obj;
                notificationPermissionFragment.O = (dagger.android.c) ((e4) bVar).f39544i.get();
                notificationPermissionFragment.Q = (v3) eVar4;
                notificationPermissionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                notificationPermissionFragment.Y = dagger.internal.b.a(w1Var.E2);
                notificationPermissionFragment.c0 = (in.swiggy.android.nux.onboarding.services.c) eVar.get();
                notificationPermissionFragment.p0 = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var.i9.get();
                notificationPermissionFragment.A0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar3.get();
                notificationPermissionFragment.C0 = (SharedPreferences) w1Var.f40459d.get();
                notificationPermissionFragment.c1 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 10:
                MenuOutletSelectorFragment menuOutletSelectorFragment2 = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment2.x1 = (dagger.android.c) ((q4) ((y0) bVar).Y).get();
                menuOutletSelectorFragment2.A1 = (q4) eVar4;
                menuOutletSelectorFragment2.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar3.get();
                menuOutletSelectorFragment2.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            default:
                V2SignUpFragment v2SignUpFragment = (V2SignUpFragment) obj;
                v2SignUpFragment.O = (dagger.android.c) ((q4) ((a0) bVar).f39301e).get();
                v2SignUpFragment.Q = (b6) eVar4;
                v2SignUpFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                v2SignUpFragment.Y = dagger.internal.b.a(w1Var.E2);
                v2SignUpFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
        }
    }

    public x(w1 w1Var, y0 y0Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.b = w1Var;
        this.f40523e = y0Var;
        this.f40522d = menuOutletSelectorFragment;
        this.f40521c = dagger.internal.f.a(new q4(w1Var, this, 1, 11));
        this.f40524f = dagger.internal.f.a(new q4(w1Var, this, 2, 11));
        this.f40525g = dagger.internal.f.a(new q4(w1Var, this, 3, 11));
        this.f40527i = new q4(w1Var, this, 0, 11);
        this.f40526h = dagger.internal.b.b(new q4(w1Var, this, 4, 11));
    }

    public x(w1 w1Var, g1 g1Var, VoucherDetailCardFragment voucherDetailCardFragment) {
        this.b = w1Var;
        this.f40523e = g1Var;
        this.f40522d = voucherDetailCardFragment;
        this.f40521c = dagger.internal.f.a(new k(w1Var, this, 1, 11));
        this.f40524f = dagger.internal.f.a(new k(w1Var, this, 2, 11));
        this.f40525g = dagger.internal.b.b(new k(w1Var, this, 3, 11));
        this.f40527i = new k(w1Var, this, 0, 11);
        this.f40526h = dagger.internal.b.b(new k(w1Var, this, 4, 11));
    }

    public x(w1 w1Var, g1 g1Var, LocationAddressHalfFragment locationAddressHalfFragment) {
        this.b = w1Var;
        this.f40523e = g1Var;
        this.f40522d = locationAddressHalfFragment;
        this.f40524f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.v, w1Var.x1, w1Var.r, w1Var.f40467l, 16));
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 8));
        this.f40526h = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.r, w1Var.f40468m, 14));
        this.f40527i = new k(w1Var, this, 0, 7);
        this.f40521c = dagger.internal.b.b(new k(w1Var, this, 1, 7));
    }

    public x(w1 w1Var, g1 g1Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.b = w1Var;
        this.f40523e = g1Var;
        this.f40522d = menuOutletSelectorFragment;
        this.f40521c = dagger.internal.f.a(new k(w1Var, this, 1, 10));
        this.f40524f = dagger.internal.f.a(new k(w1Var, this, 2, 10));
        this.f40525g = dagger.internal.f.a(new k(w1Var, this, 3, 10));
        this.f40527i = new k(w1Var, this, 0, 10);
        this.f40526h = dagger.internal.b.b(new k(w1Var, this, 4, 10));
    }

    public x(w1 w1Var, z3 z3Var, LocationAddressHalfFragment locationAddressHalfFragment) {
        this.b = w1Var;
        this.f40523e = z3Var;
        this.f40522d = locationAddressHalfFragment;
        this.f40524f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.v, w1Var.x1, w1Var.r, w1Var.f40467l, 16));
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 8));
        this.f40526h = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.r, w1Var.f40468m, 14));
        this.f40527i = new a2(w1Var, this, 0, 24);
        this.f40521c = dagger.internal.b.b(new a2(w1Var, this, 1, 24));
    }

    public x(w1 w1Var, z3 z3Var, LocationAddressHalfFragment locationAddressHalfFragment, byte b) {
        this.b = w1Var;
        this.f40523e = z3Var;
        this.f40522d = locationAddressHalfFragment;
        this.f40524f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.v, w1Var.x1, w1Var.r, w1Var.f40467l, 16));
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 8));
        this.f40526h = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.r, w1Var.f40468m, 14));
        this.f40527i = new v3(w1Var, this, 0, 9);
        this.f40521c = dagger.internal.b.b(new v3(w1Var, this, 1, 9));
    }

    public x(w1 w1Var, n nVar, VoucherDetailCardFragment voucherDetailCardFragment) {
        this.b = w1Var;
        this.f40523e = nVar;
        this.f40522d = voucherDetailCardFragment;
        this.f40521c = dagger.internal.f.a(new k(w1Var, this, 1, 24));
        this.f40524f = dagger.internal.f.a(new k(w1Var, this, 2, 24));
        this.f40525g = dagger.internal.b.b(new k(w1Var, this, 3, 24));
        this.f40527i = new k(w1Var, this, 0, 24);
        this.f40526h = dagger.internal.b.b(new k(w1Var, this, 4, 24));
    }

    public x(w1 w1Var, a0 a0Var, V2SignUpFragment v2SignUpFragment) {
        this.b = w1Var;
        this.f40523e = a0Var;
        this.f40522d = v2SignUpFragment;
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.f40465j, w1Var.f40463h, w1Var.f40467l, w1Var.f40459d, w1Var.r, w1Var.j8, a0Var.f39300d, w1Var.M5, w1Var.X, w1Var.P, 1));
        this.f40521c = dagger.internal.b.b(new b6(w1Var, this, 1, 6));
        this.f40524f = dagger.internal.b.b(new b6(w1Var, this, 2, 6));
        this.f40526h = new b6(w1Var, this, 3, 6);
        this.f40527i = new b6(w1Var, this, 0, 6);
    }

    public x(w1 w1Var, e4 e4Var, NotificationPermissionFragment notificationPermissionFragment) {
        this.b = w1Var;
        this.f40523e = e4Var;
        this.f40522d = notificationPermissionFragment;
        this.f40527i = new v3(w1Var, this, 0, 28);
        this.f40521c = dagger.internal.b.b(new v3(w1Var, this, 3, 28));
        this.f40524f = dagger.internal.b.b(new v3(w1Var, this, 2, 28));
        this.f40525g = dagger.internal.b.b(new v3(w1Var, this, 1, 28));
        this.f40526h = dagger.internal.b.b(new v3(w1Var, this, 4, 28));
    }

    public x(w1 w1Var, m3 m3Var, LocationAddressHalfFragment locationAddressHalfFragment) {
        this.b = w1Var;
        this.f40523e = m3Var;
        this.f40522d = locationAddressHalfFragment;
        this.f40524f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.v, w1Var.x1, w1Var.r, w1Var.f40467l, 16));
        this.f40525g = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 8));
        this.f40526h = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.r, w1Var.f40468m, 14));
        this.f40527i = new a2(w1Var, this, 0, 19);
        this.f40521c = dagger.internal.b.b(new a2(w1Var, this, 1, 19));
    }

    public x(w1 w1Var, y1 y1Var, AlternativeSelectionFragment alternativeSelectionFragment) {
        this.b = w1Var;
        this.f40523e = y1Var;
        this.f40522d = alternativeSelectionFragment;
        int i2 = 1;
        this.f40521c = dagger.internal.b.b(new p(this, 0, i2));
        this.f40524f = dagger.internal.b.b(new p(this, i2, i2));
        this.f40525g = dagger.internal.b.b(new p(this, 2, i2));
        this.f40526h = dagger.internal.b.b(new p(this, 3, i2));
        this.f40527i = dagger.internal.b.b(new p(this, 4, i2));
    }
}
