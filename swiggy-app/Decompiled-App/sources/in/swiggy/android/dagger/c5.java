package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.fragments.SplashGenericFragment;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.splashold.fragment.SplashLocationFragment;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;

/* JADX INFO: loaded from: classes4.dex */
public final class c5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39408a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f39411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39412f;

    public c5(w1 w1Var, m3 m3Var, int i2) {
        this.f39408a = i2;
        switch (i2) {
            case 8:
                this.b = w1Var;
                this.f39410d = m3Var;
                this.f39411e = new e0(16, this, w1Var, m3Var);
                this.f39412f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.j3, w1Var.Z, 19));
                this.f39409c = dagger.internal.c.a(new in.swiggy.android.mxn.gifting.grid.viewmodel.d(w1Var.j3, w1Var.f40458c, w1Var.V2, w1Var.Z));
                break;
            case 9:
                this.b = w1Var;
                this.f39410d = m3Var;
                this.f39411e = new com.bureau.backendconfig.di.c(25, w1Var, this);
                this.f39412f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.j3, w1Var.Z, 19));
                this.f39409c = dagger.internal.c.a(new in.swiggy.android.mxn.gifting.grid.viewmodel.d(w1Var.j3, w1Var.f40458c, w1Var.V2, w1Var.Z));
                break;
            default:
                this.b = w1Var;
                this.f39410d = m3Var;
                this.f39411e = new e0(15, this, w1Var, m3Var);
                this.f39412f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.j3, w1Var.Z, 19));
                this.f39409c = dagger.internal.c.a(new in.swiggy.android.mxn.gifting.grid.viewmodel.d(w1Var.j3, w1Var.f40458c, w1Var.V2, w1Var.Z));
                break;
        }
    }

    public in.swiggy.android.mvvm.services.f a() {
        w1 w1Var = this.b;
        return new in.swiggy.android.mvvm.services.f((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39408a;
        Object obj2 = this.f39410d;
        dagger.internal.e eVar = this.f39409c;
        dagger.internal.e eVar2 = this.f39412f;
        Object obj3 = this.f39411e;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ReferralXMLActivity referralXMLActivity = (ReferralXMLActivity) obj;
                referralXMLActivity.f27359i = (dagger.android.c) ((q4) obj3).get();
                referralXMLActivity.f62677l = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                referralXMLActivity.f62678m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                referralXMLActivity.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                referralXMLActivity.o = (SharedPreferences) w1Var.f40459d.get();
                referralXMLActivity.p = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                referralXMLActivity.q = dagger.internal.b.a(w1Var.P);
                referralXMLActivity.r = (in.swiggy.android.referral.a0) eVar.get();
                break;
            case 1:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.x1 = (dagger.android.c) ((c6) obj3).f39424m.get();
                voiceSearchHalfCardFragment.A1 = (q4) eVar2;
                voiceSearchHalfCardFragment.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 2:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment2 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment2.x1 = (dagger.android.c) ((q4) ((y0) obj3).Y).get();
                voiceSearchHalfCardFragment2.A1 = (q4) eVar2;
                voiceSearchHalfCardFragment2.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment2.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment2.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 3:
                MenuComboPdpFragment menuComboPdpFragment = (MenuComboPdpFragment) obj;
                menuComboPdpFragment.x1 = (dagger.android.c) ((x2) obj2).h0.get();
                menuComboPdpFragment.A1 = (g4) eVar;
                break;
            case 4:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment3 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment3.x1 = (dagger.android.c) ((x2) obj3).h0.get();
                voiceSearchHalfCardFragment3.A1 = (q4) eVar2;
                voiceSearchHalfCardFragment3.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment3.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment3.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 5:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((d6) obj3).f39484g.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (q4) eVar2;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar.get();
                break;
            case 6:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment4 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment4.x1 = (dagger.android.c) ((q4) ((p4) obj3).u2).get();
                voiceSearchHalfCardFragment4.A1 = (q4) eVar2;
                voiceSearchHalfCardFragment4.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment4.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment4.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 7:
                SplashGenericFragment splashGenericFragment = (SplashGenericFragment) obj;
                m3 m3Var = (m3) obj2;
                splashGenericFragment.O = (dagger.android.c) m3Var.C0.get();
                splashGenericFragment.Q = (e0) obj3;
                splashGenericFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                splashGenericFragment.Y = dagger.internal.b.a(w1Var.E2);
                splashGenericFragment.p0 = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                splashGenericFragment.A0 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                splashGenericFragment.C0 = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
                break;
            case 8:
                SplashLocationFragmentRevamped splashLocationFragmentRevamped = (SplashLocationFragmentRevamped) obj;
                m3 m3Var2 = (m3) obj2;
                splashLocationFragmentRevamped.O = (dagger.android.c) m3Var2.C0.get();
                splashLocationFragmentRevamped.Q = (e0) obj3;
                splashLocationFragmentRevamped.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                splashLocationFragmentRevamped.Y = dagger.internal.b.a(w1Var.E2);
                splashLocationFragmentRevamped.p0 = (in.swiggy.android.splashcommon.b) m3Var2.C1.get();
                splashLocationFragmentRevamped.A0 = (in.swiggy.android.navigation.a) m3Var2.L3.get();
                splashLocationFragmentRevamped.C0 = (SharedPreferences) w1Var.f40459d.get();
                splashLocationFragmentRevamped.c1 = dagger.internal.b.a(w1Var.f40463h);
                splashLocationFragmentRevamped.e1 = dagger.internal.b.a(w1Var.s3);
                splashLocationFragmentRevamped.y1 = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                splashLocationFragmentRevamped.A1 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                break;
            default:
                SplashLocationFragment splashLocationFragment = (SplashLocationFragment) obj;
                m3 m3Var3 = (m3) obj2;
                splashLocationFragment.O = (dagger.android.c) m3Var3.C0.get();
                splashLocationFragment.Q = (com.bureau.backendconfig.di.c) obj3;
                splashLocationFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                splashLocationFragment.Y = dagger.internal.b.a(w1Var.E2);
                splashLocationFragment.p0 = (in.swiggy.android.splashcommon.b) m3Var3.C1.get();
                splashLocationFragment.A0 = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                splashLocationFragment.C0 = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                break;
        }
    }

    public c5(w1 w1Var, y0 y0Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39408a = 2;
        this.b = w1Var;
        this.f39411e = y0Var;
        this.f39410d = voiceSearchHalfCardFragment;
        int i2 = 13;
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f39412f = new q4(w1Var, this, 0, i2);
    }

    public c5(w1 w1Var, j1 j1Var, x2 x2Var) {
        this.f39408a = 3;
        this.b = w1Var;
        this.f39410d = x2Var;
        this.f39411e = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39412f = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(x2Var.j0, x2Var.I, w1Var.s, 2));
        this.f39409c = new g4(this, 26);
    }

    public c5(w1 w1Var, j1 j1Var, x2 x2Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39408a = 4;
        this.b = w1Var;
        this.f39411e = x2Var;
        this.f39410d = voiceSearchHalfCardFragment;
        int i2 = 15;
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f39412f = new q4(w1Var, this, 0, i2);
    }

    public c5(w1 w1Var, p4 p4Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39408a = 6;
        this.b = w1Var;
        this.f39411e = p4Var;
        this.f39410d = voiceSearchHalfCardFragment;
        int i2 = 18;
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f39412f = new q4(w1Var, this, 0, i2);
    }

    public c5(w1 w1Var, c6 c6Var, d6 d6Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f39408a = 5;
        this.b = w1Var;
        this.f39411e = d6Var;
        this.f39410d = menuItemDetailsBottomSheetV4Fragment;
        int i2 = 16;
        this.f39412f = new q4(w1Var, this, 0, i2);
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
    }

    public c5(w1 w1Var, c6 c6Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39408a = 1;
        this.b = w1Var;
        this.f39411e = c6Var;
        this.f39410d = voiceSearchHalfCardFragment;
        int i2 = 12;
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f39412f = new q4(w1Var, this, 0, i2);
    }

    public c5(w1 w1Var) {
        this.f39408a = 0;
        this.b = w1Var;
        int i2 = 8;
        this.f39410d = new q4(w1Var, this, 1, i2);
        this.f39411e = new q4(w1Var, this, 0, i2);
        this.f39412f = new q4(w1Var, this, 3, i2);
        this.f39409c = dagger.internal.b.b(new q4(w1Var, this, 2, i2));
    }
}
