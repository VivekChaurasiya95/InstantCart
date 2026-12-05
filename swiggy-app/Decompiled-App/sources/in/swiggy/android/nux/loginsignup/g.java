package in.swiggy.android.nux.loginsignup;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends in.swiggy.android.base.g {
    public final in.swiggy.android.nux.network.b D;
    public final Function0 E;
    public final Function0 F;
    public String G;
    public String H;
    public in.swiggy.android.tejas.feature.referee.b I;
    public in.swiggy.android.tejas.feature.giftreveal.b J;
    public io.reactivex.processors.a K;
    public in.swiggy.android.systemcheck.g L;
    public final MutableLiveData M;
    public final MutableLiveData N;
    public final MutableLiveData O;
    public final MutableLiveData P;
    public final MutableLiveData Q;
    public final MutableLiveData R;
    public final io.reactivex.disposables.a S;

    public g(in.swiggy.android.nux.network.b bVar, Function0 function0, Function0 function1) {
        bVar.getClass();
        this.D = bVar;
        this.E = function0;
        this.F = function1;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.M = mutableLiveData;
        this.N = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.O = mutableLiveData2;
        this.P = mutableLiveData2;
        new MutableLiveData();
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.Q = mutableLiveData3;
        this.R = mutableLiveData3;
        this.S = new io.reactivex.disposables.a();
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).M(g.class, f4().getString(in.swiggy.android.nux_kit.c.announce_login_page_content_description));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        s4();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LoginActivityViewModel$checkForTamper$1(this, null), 2);
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.S.e();
    }

    public final void p4() {
        in.swiggy.android.tejas.feature.giftreveal.b bVar = this.J;
        if (bVar != null) {
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(bVar.b(""), new LoginActivityViewModel$activateGiftRevealReward$1(this, null), 3), ViewModelKt.getViewModelScope(this));
        } else {
            Intrinsics.l("giftRevealReward");
            throw null;
        }
    }

    public final void q4() {
        if (t4()) {
            String str = this.H;
            if (str == null) {
                str = "";
            }
            String str2 = this.G;
            in.swiggy.android.tejas.feature.referee.models.a aVar = new in.swiggy.android.tejas.feature.referee.models.a(str, str2 != null ? str2 : "");
            in.swiggy.android.tejas.feature.referee.b bVar = this.I;
            if (bVar != null) {
                kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(bVar.b(aVar), new LoginActivityViewModel$fetchGiftRevealDataIfLaunchFromReferral$1(this, null), 3), ViewModelKt.getViewModelScope(this));
            } else {
                Intrinsics.l("giftRevealUseCase");
                throw null;
            }
        }
    }

    public final void r4() {
        LatLng latLng = new LatLng(12.9352d, 77.6245d);
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LoginActivityViewModel$fetchPostSignUpData$1(this, latLng, null), 2);
    }

    public final void s4() {
        io.reactivex.processors.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("deeplinkProcessor");
            throw null;
        }
        if (aVar.s() != null) {
            io.reactivex.processors.a aVar2 = this.K;
            if (aVar2 == null) {
                Intrinsics.l("deeplinkProcessor");
                throw null;
            }
            in.swiggy.android.apputils.deeplink.a aVar3 = (in.swiggy.android.apputils.deeplink.a) aVar2.s();
            String strA = aVar3 != null ? aVar3.a() : null;
            if (strA == null || strA.length() <= 0 || !StringsKt.K(strA, "new_referral", false)) {
                return;
            }
            try {
                Uri uri = Uri.parse(strA);
                this.H = uri.getQueryParameter("referral_code");
                this.G = uri.getQueryParameter(FirebaseAnalytics.Param.CAMPAIGN_ID);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("g", e2);
            }
        }
    }

    public final boolean t4() {
        String str;
        s4();
        String str2 = this.G;
        return (str2 == null || str2.length() == 0 || (str = this.H) == null || str.length() == 0) ? false : true;
    }
}
