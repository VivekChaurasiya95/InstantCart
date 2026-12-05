package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.dash.additionaldetail.AdditionalDetailFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.referral.ReferralActivity;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40159a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f40163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40164g;

    public q(w1 w1Var, p4 p4Var) {
        this.f40159a = 9;
        this.b = w1Var;
        this.f40162e = p4Var;
        int i2 = 26;
        this.f40163f = new f3(w1Var, p4Var, this, 1, i2);
        this.f40160c = new f3(w1Var, p4Var, this, 2, i2);
        this.f40161d = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f40164g = new f3(w1Var, p4Var, this, 0, 26);
    }

    public in.swiggy.android.mvvm.services.f a() {
        w1 w1Var = this.b;
        return new in.swiggy.android.mvvm.services.f((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40159a;
        dagger.internal.e eVar = this.f40160c;
        dagger.internal.e eVar2 = this.f40161d;
        dagger.internal.e eVar3 = this.f40164g;
        Object obj2 = this.f40163f;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AdditionalDetailFragment additionalDetailFragment = (AdditionalDetailFragment) obj;
                additionalDetailFragment.N = (dagger.android.c) ((y1) obj2).p.get();
                additionalDetailFragment.T = new in.swiggy.android.dash.additionaldetail.a((String) eVar.get(), (String) eVar2.get(), (String) eVar3.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                break;
            case 1:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                menuOutletSelectorFragment.A1 = (a2) eVar3;
                menuOutletSelectorFragment.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                menuOutletSelectorFragment.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 2:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                voucherDetailCardFragment.A1 = (a2) eVar3;
                voucherDetailCardFragment.a2 = (in.swiggy.android.discovery.services.a) eVar2.get();
                voucherDetailCardFragment.b2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((x5) obj2).f40573i.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (a2) eVar3;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar.get();
                break;
            case 4:
                InstamartRatingActivity instamartRatingActivity = (InstamartRatingActivity) obj;
                instamartRatingActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                instamartRatingActivity.f49972k = (v3) eVar3;
                instamartRatingActivity.f49974m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 5:
                MenuComboPdpFragment menuComboPdpFragment = (MenuComboPdpFragment) obj;
                menuComboPdpFragment.x1 = (dagger.android.c) ((l4) obj2).o.get();
                menuComboPdpFragment.A1 = (g4) eVar3;
                break;
            case 6:
                MenuOutletSelectorFragment menuOutletSelectorFragment2 = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment2.x1 = (dagger.android.c) ((l4) obj2).o.get();
                menuOutletSelectorFragment2.A1 = (v3) eVar3;
                menuOutletSelectorFragment2.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                menuOutletSelectorFragment2.c2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 7:
                ReferralActivity referralActivity = (ReferralActivity) obj;
                referralActivity.f27359i = (dagger.android.c) ((q4) obj2).get();
                referralActivity.f62520l = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                referralActivity.f62521m = (in.swiggy.android.apputils.e) w1Var.F3.get();
                referralActivity.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                referralActivity.o = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                referralActivity.p = (SharedPreferences) w1Var.f40459d.get();
                referralActivity.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                referralActivity.r = dagger.internal.b.a(w1Var.P);
                referralActivity.s = (in.swiggy.android.referral.a0) eVar.get();
                referralActivity.t = (in.swiggy.android.referral.landing.b) eVar2.get();
                break;
            case 8:
                MenuComboPdpFragment menuComboPdpFragment2 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment2.x1 = (dagger.android.c) ((d6) obj2).f39484g.get();
                menuComboPdpFragment2.A1 = (g4) eVar3;
                break;
            case 9:
                MiniOverlayFragment miniOverlayFragment = (MiniOverlayFragment) obj;
                miniOverlayFragment.x1 = (dagger.android.c) ((q4) ((p4) this.f40162e).u2).get();
                miniOverlayFragment.A1 = (f3) eVar3;
                break;
            default:
                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) obj;
                userPhoneNumberConsentActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                userPhoneNumberConsentActivity.f57505k = eVar;
                userPhoneNumberConsentActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar2.get();
                userPhoneNumberConsentActivity.r = dagger.internal.b.a(w1Var.f40463h);
                userPhoneNumberConsentActivity.s = dagger.internal.b.a(w1Var.E2);
                userPhoneNumberConsentActivity.t = dagger.internal.b.a(w1Var.t);
                userPhoneNumberConsentActivity.v = dagger.internal.b.a(w1Var.f40467l);
                dagger.internal.b.a(w1Var.P);
                userPhoneNumberConsentActivity.w = dagger.internal.b.a((dagger.internal.e) obj2);
                userPhoneNumberConsentActivity.x = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                userPhoneNumberConsentActivity.y = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
                break;
        }
    }

    public q(w1 w1Var, n4 n4Var, l4 l4Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.f40159a = 6;
        this.b = w1Var;
        this.f40163f = l4Var;
        this.f40162e = menuOutletSelectorFragment;
        this.f40160c = dagger.internal.f.a(new v3(w1Var, this, 1, 21));
        this.f40164g = new v3(w1Var, this, 0, 21);
        this.f40161d = dagger.internal.b.b(new v3(w1Var, this, 2, 21));
    }

    public q(w1 w1Var, n4 n4Var, l4 l4Var) {
        this.f40159a = 5;
        this.b = w1Var;
        this.f40162e = n4Var;
        this.f40163f = l4Var;
        this.f40160c = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f40161d = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(l4Var.p, n4Var.z, w1Var.s, 2));
        this.f40164g = new g4(this, 6);
    }

    public q(w1 w1Var, c6 c6Var, d6 d6Var) {
        this.f40159a = 8;
        this.b = w1Var;
        this.f40162e = c6Var;
        this.f40163f = d6Var;
        this.f40160c = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f40161d = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(c6Var.w, c6Var.s, w1Var.s, 2));
        this.f40164g = new g4(this, 27);
    }

    public q(w1 w1Var, UserPhoneNumberConsentActivity userPhoneNumberConsentActivity) {
        this.f40159a = 10;
        this.b = w1Var;
        this.f40162e = userPhoneNumberConsentActivity;
        int i2 = 5;
        this.f40160c = dagger.internal.b.b(new b6(w1Var, this, 0, i2));
        this.f40161d = dagger.internal.b.b(new b6(w1Var, this, 1, i2));
        this.f40164g = dagger.internal.b.b(new b6(w1Var, this, 3, i2));
        this.f40163f = dagger.internal.b.b(new b6(w1Var, this, 2, i2));
    }

    public q(w1 w1Var, in.swiggy.android.mxn_common.helpers.b bVar) {
        int i2 = 7;
        this.f40159a = 7;
        this.b = w1Var;
        this.f40162e = new q4(w1Var, this, 1, i2);
        this.f40163f = new q4(w1Var, this, 0, i2);
        this.f40164g = new q4(w1Var, this, 3, i2);
        this.f40160c = dagger.internal.b.b(new q4(w1Var, this, 2, i2));
        this.f40161d = dagger.internal.b.b(new q4(w1Var, this, 4, i2));
    }

    public q(w1 w1Var, x5 x5Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f40159a = 3;
        this.b = w1Var;
        this.f40163f = x5Var;
        this.f40162e = menuItemDetailsBottomSheetV4Fragment;
        this.f40161d = new a2(w1Var, this, 1, 27);
        this.f40164g = new a2(w1Var, this, 0, 27);
        this.f40160c = dagger.internal.b.b(new a2(w1Var, this, 2, 27));
    }

    public q(w1 w1Var, m3 m3Var, MenuOutletSelectorFragment menuOutletSelectorFragment) {
        this.f40159a = 1;
        this.b = w1Var;
        this.f40163f = m3Var;
        this.f40162e = menuOutletSelectorFragment;
        this.f40160c = dagger.internal.f.a(new a2(w1Var, this, 1, 20));
        this.f40164g = new a2(w1Var, this, 0, 20);
        this.f40161d = dagger.internal.b.b(new a2(w1Var, this, 2, 20));
    }

    public q(w1 w1Var, m3 m3Var, VoucherDetailCardFragment voucherDetailCardFragment) {
        this.f40159a = 2;
        this.b = w1Var;
        this.f40163f = m3Var;
        this.f40162e = voucherDetailCardFragment;
        this.f40160c = dagger.internal.b.b(new a2(w1Var, this, 1, 22));
        this.f40164g = new a2(w1Var, this, 0, 22);
        this.f40161d = dagger.internal.b.b(new a2(w1Var, this, 2, 22));
    }

    public q(w1 w1Var, InstamartRatingActivity instamartRatingActivity) {
        this.f40159a = 4;
        this.b = w1Var;
        this.f40162e = instamartRatingActivity;
        this.f40160c = dagger.internal.b.b(new v3(w1Var, this, 2, 4));
        this.f40161d = dagger.internal.b.b(new v3(w1Var, this, 1, 4));
        this.f40163f = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f40164g = new v3(w1Var, this, 0, 4);
    }

    public q(w1 w1Var, y1 y1Var, AdditionalDetailFragment additionalDetailFragment) {
        int i2 = 0;
        this.f40159a = 0;
        this.b = w1Var;
        this.f40163f = y1Var;
        this.f40162e = additionalDetailFragment;
        this.f40160c = dagger.internal.b.b(new p(this, i2, i2));
        this.f40161d = dagger.internal.b.b(new p(this, 1, i2));
        this.f40164g = dagger.internal.b.b(new p(this, 2, i2));
    }
}
