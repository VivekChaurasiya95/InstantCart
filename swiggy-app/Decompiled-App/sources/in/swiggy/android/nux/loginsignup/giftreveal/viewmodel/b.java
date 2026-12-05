package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.viewmodelfactoryutils.f;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public dagger.b A;
    public final f B;
    public in.swiggy.android.viewmodelfactoryutils.error.e C;
    public final j0 D;
    public final d0 E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f60685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f60686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.referee.a f60687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f60688h;
    public String s;
    public String t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public dagger.b z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a f60684d = new in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f60689i = new ObservableField();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f60690j = new ObservableField();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f60691k = new ObservableField("");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f60692l = new ObservableField("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f60693m = new ObservableField("");
    public final ObservableField n = new ObservableField("");
    public final ObservableField o = new ObservableField(8);
    public final ObservableField p = new ObservableField(8);
    public final ObservableField q = new ObservableField(8);
    public final ObservableField r = new ObservableField(8);

    public b() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        this.w = new ObservableField(EmptyList.f87280a);
        this.x = new ObservableField(8);
        this.y = new ObservableField(8);
        this.B = new f(h.connection_error, null);
        j0 j0VarB = k.b(0, 0, null, 7);
        this.D = j0VarB;
        this.E = i.c(j0VarB);
    }

    public final MutableLiveData R3() {
        return this.v;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f60685e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void T3(String str, String str2, String str3, String str4) {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        str2.getClass();
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar2 = this.f60684d;
        aVar2.getClass();
        String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "offer_type", str), "message", str2), "referral_code", str3), FirebaseAnalytics.Param.CAMPAIGN_ID, str4);
        in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f39125a;
        if (aVar3 == null || (cVarF = aVar3.f(9999, "onboarding-upcoming-gift", "-", "-", strH)) == null || (aVar = aVar2.f39125a) == null) {
            return;
        }
        aVar.p(cVarF);
    }

    public final void U3(in.swiggy.android.analytics.interfaces.a aVar) {
        this.f60684d.f39125a = aVar;
    }

    public final boolean V3() {
        String str;
        String str2 = this.t;
        return (str2 == null || str2.length() == 0 || (str = this.s) == null || str.length() == 0) ? false : true;
    }

    public final void W3() {
        ObservableField observableField = this.f60689i;
        observableField.f("gift_intrigue_lottie");
        this.f60690j.f(observableField.b + "/gift_intrigue.json");
        SharedPreferences sharedPreferences = this.f60686f;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean("signupGiftJourneyInProgress", true).apply();
        } else {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
    }

    public final void X3() {
        if (V3()) {
            return;
        }
        S3().p(S3().t("onboarding-upcoming-gift", "-", "-", 9999));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.b bVar = this.z;
        if (bVar == null) {
            Intrinsics.l("illustrationsVmMembersInjector");
            throw null;
        }
        f fVar = this.B;
        bVar.injectMembers(fVar);
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar, new in.swiggy.android.mxn.grid.nativemxn.i(14), new GiftIntrigueFragmentViewModel$baseInit$2(0, this, b.class, "retryBtnClick", "retryBtnClick()V", 0), "GiftRevealFragmentViewModel");
        this.C = eVar;
        dagger.b bVar2 = this.A;
        if (bVar2 == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw null;
        }
        bVar2.injectMembers(eVar);
        if (V3()) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1(this, this.t, this.s, null), 3);
        } else {
            W3();
            this.o.f(8);
            this.p.f(0);
        }
    }
}
