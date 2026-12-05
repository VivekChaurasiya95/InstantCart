package in.swiggy.android.nux.login;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.oldapi.network.responses.t;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends h {
    public final ObservableField A0;
    public String A1;
    public final ObservableField C0;
    public boolean C1;
    public final LoginSignupServices I;
    public final in.swiggy.android.tejas.apiServices.f J;
    public final l K;
    public final in.swiggy.android.commons.utils.a L;
    public final in.swiggy.android.differentialapps.b M;
    public final kotlinx.coroutines.scheduling.e N;
    public final kotlinx.coroutines.scheduling.d O;
    public final ObservableBoolean P;
    public final ObservableBoolean Q;
    public final in.swiggy.android.feature.offerPopup.c R;
    public final ObservableField S;
    public final ObservableField T;
    public boolean T1;
    public final ObservableField U;
    public String U1;
    public final ObservableField V;
    public final ObservableBoolean V1;
    public final in.swiggy.android.commons.validation.d W;
    public final ObservableField W1;
    public final ObservableBoolean X;
    public final boolean X1;
    public String Y;
    public final ObservableInt Y1;
    public String Z;
    public boolean c0;
    public final Lazy c1;
    public final ObservableField e1;
    public final ObservableField g1;
    public in.swiggy.android.logincommon.viewmodels.b p0;
    public final ObservableArrayList p1;
    public Map x1;
    public List y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LoginSignupServices loginSignupServices, in.swiggy.android.tejas.apiServices.f fVar, l lVar, in.swiggy.android.tejas.feature.home.launchconfig.d dVar, in.swiggy.android.feature.fingerprint.bureau.a aVar, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        super(loginSignupServices, eVar, dVar, aVar, iFeatureFlags);
        loginSignupServices.getClass();
        fVar.getClass();
        lVar.getClass();
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.I = loginSignupServices;
        this.J = fVar;
        this.K = lVar;
        this.L = aVar2;
        this.M = bVar;
        this.N = o0.f88175a;
        this.O = kotlinx.coroutines.scheduling.d.f88225a;
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        this.R = new in.swiggy.android.feature.offerPopup.c(true);
        this.S = new ObservableField("");
        this.T = new ObservableField("");
        this.U = new ObservableField(Boolean.FALSE);
        this.V = new ObservableField();
        this.W = new in.swiggy.android.commons.validation.d();
        this.X = new ObservableBoolean(false);
        this.Y = "LoginControllerViewModelLogin";
        this.Z = "";
        this.A0 = new ObservableField("");
        this.C0 = new ObservableField("");
        this.c1 = LazyKt.lazy(new in.swiggy.android.accounts.instamart.a(3, iFeatureFlags));
        this.e1 = new ObservableField("🇮🇳");
        ObservableField observableField = new ObservableField("+91");
        this.g1 = observableField;
        this.p1 = new ObservableArrayList();
        this.x1 = p0.c();
        this.y1 = EmptyList.f87280a;
        this.C1 = true;
        this.U1 = (String) observableField.b;
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableField(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
        this.X1 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a());
        this.Y1 = new ObservableInt(0);
    }

    public static final void r4(f fVar) {
        ObservableField observableField = fVar.W1;
        ObservableBoolean observableBoolean = fVar.P;
        if (fVar.W.b(fVar.S.b)) {
            String str = (String) fVar.g1.b;
            Object obj = null;
            String string = str != null ? StringsKt.u0(str).toString() : null;
            if (string != null) {
                for (Object obj2 : fVar.x1.values()) {
                    if (x4(((in.swiggy.android.nux.onboarding.d) obj2).f60874a).equals(string)) {
                        obj = obj2;
                        break;
                    }
                }
                if (obj != null) {
                    fVar.T.f("");
                    observableBoolean.f(true);
                    observableField.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_1_5dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
                    return;
                }
            }
        }
        observableBoolean.f(false);
        observableField.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
    }

    public static String x4(int i2) {
        return androidx.camera.camera2.internal.l.i(i2, "+");
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 == 2) {
            ObservableField observableField = this.S;
            if (i3 == -1) {
                in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, "login-half-card", "click-smart-lock-save-click", (String) observableField.b, s4());
                cVarF.getClass();
                b4().a(cVarF);
            } else if (i3 != 0) {
                in.swiggy.android.analytics.gtm.c cVarF2 = b4().f(9999, "login-half-card", "click-smart-lock-never-save-click", (String) observableField.b, s4());
                cVarF2.getClass();
                b4().a(cVarF2);
            } else {
                in.swiggy.android.analytics.gtm.c cVarF3 = b4().f(9999, "login-half-card", "click-smart-lock-back-click", (String) observableField.b, s4());
                cVarF3.getClass();
                b4().a(cVarF3);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n.w(ViewModelKt.getViewModelScope(this), this.N, null, new LoginFragmentViewModel$loadAllCountryCodes$1(this, new in.swiggy.android.mvvm.viewmodels.address.e(this, 5), null), 2);
        this.X.f(true);
        n.w(ViewModelKt.getViewModelScope(this), this.O, null, new LoginFragmentViewModel$showLoginHalfCard$1(this, null), 2);
        this.M.getClass();
        int i2 = 0;
        this.p0 = new in.swiggy.android.logincommon.viewmodels.b(this.K, new b(this, i2));
        this.W.c(new e(this));
        this.S.z(new d(this, i2));
        this.T.z(new d(this, 1));
        this.V.z(new d(this, 2));
        this.g1.z(new d(this, 3));
        k kVarF4 = f4();
        in.swiggy.android.commons.utils.a aVar = this.L;
        aVar.getClass();
        this.Y1.f(kVarF4.n(com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        String string;
        String string2;
        if (bundle != null && (string2 = bundle.getString("LoginControllerViewModellaunchScenario")) != null && com.bumptech.glide.d.e0(string2)) {
            this.Y = string2;
        }
        if (bundle != null && (string = bundle.getString("comingFrom")) != null && com.bumptech.glide.d.e0(string)) {
            this.Z = string;
        }
        String str = this.Y;
        LoginSignupServices loginSignupServices = this.I;
        loginSignupServices.getClass();
        if (str == null || StringsKt.T(str)) {
            return;
        }
        loginSignupServices.s = str;
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d("login-half-card");
        b4().p(b4().f(9999, "login-half-card", "-", "-", s4()));
    }

    public final String s4() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (com.google.android.play.core.appupdate.b.t0(this.Z)) {
                String str = in.swiggy.android.analytics.gtm.b.f30011c;
                str.getClass();
                this.Z = str;
            }
            jSONObject.put("login_launch_screen", this.Z);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("LoginControllerViewModel", e2);
            return "-";
        }
    }

    public final int t4() {
        String string;
        Object next;
        String str = (String) this.g1.b;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            return 10;
        }
        Iterator it = this.x1.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x4(((in.swiggy.android.nux.onboarding.d) next).f60874a).equals(string));
        in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
        if (dVar != null) {
            return dVar.f60875c;
        }
        return 10;
    }

    public final int u4() {
        String string;
        Object next;
        String str = (String) this.g1.b;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            return 10;
        }
        Iterator it = this.x1.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x4(((in.swiggy.android.nux.onboarding.d) next).f60874a).equals(string));
        in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
        if (dVar != null) {
            return dVar.f60876d;
        }
        return 10;
    }

    public final void v4(String str) {
        String str2 = this.A1;
        if (str2 != null) {
            this.A1 = null;
        } else {
            if (!StringsKt.T(str)) {
                Map map = this.x1;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.e(String.valueOf(((in.swiggy.android.nux.onboarding.d) entry.getValue()).f60874a), str)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                str = (String) CollectionsKt.V(linkedHashMap.keySet());
                if (str == null) {
                    str = "XX";
                }
            }
            str2 = str;
        }
        this.e1.f(j.u(str2));
    }

    public final void w4(in.swiggy.android.tejas.commons.api.models.a aVar) {
        aVar.getClass();
        this.Q.f(false);
        t tVar = (t) aVar.getData();
        boolean zQ = x.q(tVar != null ? tVar.mRegistered : null, "true", true);
        LoginSignupServices loginSignupServices = this.I;
        ObservableField observableField = this.S;
        if (!zQ) {
            p4();
            loginSignupServices.O((String) observableField.b, (String) this.A0.b, (String) this.C0.b, this.V1.b);
            return;
        }
        t tVar2 = (t) aVar.getData();
        if (x.q(tVar2 != null ? tVar2.mVerified : null, "true", true)) {
            String str = (String) observableField.b;
            in.swiggy.android.nux.services.d dVar = loginSignupServices.w;
            if (dVar != null) {
                com.bumptech.glide.f.g(dVar);
            } else {
                loginSignupServices.P();
            }
            int i2 = ForgotPasswordOTPActivityV2.D;
            in.swiggy.android.base.services.uicomponent.a aVar2 = loginSignupServices.f60999l;
            aVar2.getClass();
            Intent intent = new Intent(aVar2.getActivity(), (Class<?>) ForgotPasswordOTPActivityV2.class);
            intent.putExtra("userPhoneNumber", str);
            intent.putExtra("comingFrom", "otpVerifySetPwd");
            aVar2.startActivity(intent);
            return;
        }
        String str2 = (String) observableField.b;
        in.swiggy.android.nux.services.d dVar2 = loginSignupServices.w;
        if (dVar2 != null) {
            com.bumptech.glide.f.g(dVar2);
        } else {
            loginSignupServices.P();
        }
        int i3 = ForgotPasswordOTPActivityV2.D;
        in.swiggy.android.base.services.uicomponent.a aVar3 = loginSignupServices.f60999l;
        aVar3.getClass();
        Intent intent2 = new Intent(aVar3.getActivity(), (Class<?>) ForgotPasswordOTPActivityV2.class);
        intent2.putExtra("userPhoneNumber", str2);
        intent2.putExtra("comingFrom", "onlyOTPVerify");
        aVar3.startActivity(intent2);
    }
}
