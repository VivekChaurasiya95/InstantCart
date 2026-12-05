package in.swiggy.android.nux.loginsignup;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.nux.services.LoginSignupServices;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends in.swiggy.android.nux.login.h {
    public static final /* synthetic */ int o2 = 0;
    public final ObservableField A0;
    public final ObservableBoolean A1;
    public final ObservableBoolean C0;
    public final ObservableBoolean C1;
    public final LoginSignupServices I;
    public final in.swiggy.android.tejas.apiServices.f J;
    public final in.swiggy.android.commons.utils.a K;
    public final in.swiggy.android.nux.databinding.a0 L;
    public String M;
    public String N;
    public String O;
    public boolean P;
    public Application Q;
    public in.swiggy.android.tejas.feature.signup.a R;
    public dagger.a S;
    public String T;
    public final ObservableBoolean T1;
    public String U;
    public final ObservableBoolean U1;
    public String V;
    public final ObservableBoolean V1;
    public String W;
    public u1 W1;
    public String X;
    public final kotlinx.coroutines.d0 X1;
    public final ObservableField Y;
    public final in.swiggy.android.commons.validation.d Y1;
    public final ObservableField Z;
    public final in.swiggy.android.commons.validation.d Z1;
    public final in.swiggy.android.commons.validation.d a2;
    public final in.swiggy.android.commons.validation.d b2;
    public final ObservableField c0;
    public final ObservableBoolean c1;
    public final MutableLiveData c2;
    public final MutableLiveData d2;
    public final ObservableBoolean e1;
    public final Lazy e2;
    public final Lazy f2;
    public final ObservableBoolean g1;
    public final Lazy g2;
    public final boolean h2;
    public final ObservableInt i2;
    public final ObservableInt j2;
    public final ObservableInt k2;
    public final int l2;
    public final ObservableField m2;
    public final ObservableBoolean n2;
    public final ObservableField p0;
    public final ObservableBoolean p1;
    public final ObservableBoolean x1;
    public final ObservableBoolean y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LoginSignupServices loginSignupServices, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.nux.databinding.a0 a0Var, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.tejas.feature.home.launchconfig.d dVar, in.swiggy.android.feature.fingerprint.bureau.a aVar2, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, IFeatureFlags iFeatureFlags) {
        super(loginSignupServices, eVar, dVar, aVar2, iFeatureFlags);
        loginSignupServices.getClass();
        fVar.getClass();
        aVar.getClass();
        bVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.I = loginSignupServices;
        this.J = fVar;
        this.K = aVar;
        this.L = a0Var;
        this.Y = new ObservableField();
        this.Z = new ObservableField();
        this.c0 = new ObservableField();
        this.p0 = new ObservableField();
        this.A0 = new ObservableField();
        final int i2 = 0;
        this.C0 = new ObservableBoolean(false);
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableBoolean(false);
        this.g1 = new ObservableBoolean(false);
        this.p1 = new ObservableBoolean(false);
        this.x1 = new ObservableBoolean(false);
        final int i3 = 1;
        this.y1 = new ObservableBoolean(true);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableBoolean(false);
        this.V1 = new ObservableBoolean(false);
        this.X1 = ViewModelKt.getViewModelScope(this);
        this.Y1 = new in.swiggy.android.commons.validation.d();
        this.Z1 = new in.swiggy.android.commons.validation.d();
        this.a2 = new in.swiggy.android.commons.validation.d();
        this.b2 = new in.swiggy.android.commons.validation.d();
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.c2 = mutableLiveData;
        this.d2 = mutableLiveData;
        this.e2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.a0
            public final /* synthetic */ e0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i4 = i2;
                e0 e0Var = this.b;
                switch (i4) {
                    case 0:
                        iA = e0Var.f4().a(e0Var.h2 ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonsui.ui.f.candy_blue08);
                        break;
                    case 1:
                        iA = e0Var.f4().n(e0Var.h2 ? in.swiggy.android.commonsui.ui.g.dimen_44dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        break;
                    default:
                        iA = e0Var.f4().p();
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
        this.f2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.a0
            public final /* synthetic */ e0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i4 = i3;
                e0 e0Var = this.b;
                switch (i4) {
                    case 0:
                        iA = e0Var.f4().a(e0Var.h2 ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonsui.ui.f.candy_blue08);
                        break;
                    case 1:
                        iA = e0Var.f4().n(e0Var.h2 ? in.swiggy.android.commonsui.ui.g.dimen_44dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        break;
                    default:
                        iA = e0Var.f4().p();
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
        final int i4 = 2;
        this.g2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.a0
            public final /* synthetic */ e0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int i5 = i4;
                e0 e0Var = this.b;
                switch (i5) {
                    case 0:
                        iA = e0Var.f4().a(e0Var.h2 ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonsui.ui.f.candy_blue08);
                        break;
                    case 1:
                        iA = e0Var.f4().n(e0Var.h2 ? in.swiggy.android.commonsui.ui.g.dimen_44dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        break;
                    default:
                        iA = e0Var.f4().p();
                        break;
                }
                return Integer.valueOf(iA);
            }
        });
        in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar;
        this.h2 = com.bumptech.glide.d.h0(dVar2.a());
        this.i2 = new ObservableInt(0);
        this.j2 = new ObservableInt(0);
        this.k2 = new ObservableInt(0);
        this.l2 = ((in.swiggy.android.differentialapps.c) bVar).a().f41491e;
        this.m2 = new ObservableField(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
        this.n2 = new ObservableBoolean(com.bumptech.glide.d.h0(dVar2.a()));
    }

    public static final boolean r4(e0 e0Var) {
        String str;
        in.swiggy.android.commons.validation.d dVar = e0Var.a2;
        ObservableField observableField = e0Var.Z;
        in.swiggy.android.commons.validation.d dVar2 = e0Var.Z1;
        ObservableField observableField2 = e0Var.A0;
        in.swiggy.android.commons.validation.d dVar3 = e0Var.Y1;
        if (!dVar3.b(e0Var.Y.b)) {
            observableField2.f(dVar3.f32045a);
            e0Var.s4();
            return true;
        }
        if (!dVar.b(e0Var.c0.b)) {
            observableField2.f(dVar.f32045a);
            e0Var.s4();
            return true;
        }
        if (e0Var.v4() && (str = (String) observableField.b) != null && str.length() > 0 && !dVar2.b(observableField.b)) {
            observableField2.f(dVar2.f32045a);
            e0Var.s4();
            return true;
        }
        if (e0Var.v4() || dVar2.b(observableField.b)) {
            observableField2.f(null);
            e0Var.m2.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_1_5dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
            return false;
        }
        observableField2.f(dVar2.f32045a);
        e0Var.s4();
        return true;
    }

    public static String t4(Integer num, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("error-code", num != null ? String.valueOf(num.intValue()) : "");
        jSONObject.putOpt("backend-error", str);
        jSONObject.putOpt("user-error", str);
        return in.swiggy.android.network.interceptors.v.q(jSONObject);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.T = f4().getString(in.swiggy.android.nux_kit.c.invalid_phone_number_error_message);
        this.U = f4().getString(in.swiggy.android.nux_kit.c.invalid_email_address_error_message);
        this.X = v4() ? androidx.camera.camera2.internal.l.o(f4().getString(in.swiggy.android.nux_kit.c.email_hint), " (Optional)") : f4().getString(in.swiggy.android.nux_kit.c.email_hint);
        this.V = f4().getString(in.swiggy.android.nux_kit.c.name_error_msg);
        this.W = f4().getString(in.swiggy.android.nux_kit.c.referrer_not_valid);
        this.C0.f(false);
        this.Y1.c(new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint)}, 1)), 1), new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.valid), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint)}, 1)), 4));
        this.Z1.c(new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.email_hint)}, 1)), 1), new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.valid), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.email_hint)}, 1)), 0));
        this.b2.c(new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.referrer_code_hint)}, 1)), 1));
        this.a2.c(new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.sign_up_name_hint)}, 1)), 1), new in.swiggy.android.commons.validation.b(String.format(f4().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{f4().getString(in.swiggy.android.nux_kit.c.sign_up_name_hint)}, 1)), 3));
        in.swiggy.android.mvvm.services.k kVarF4 = f4();
        in.swiggy.android.commons.utils.a aVar = this.K;
        aVar.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        this.i2.f(kVarF4.a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha92 : in.swiggy.android.commonsui.ui.f.blackGrape100));
        this.j2.f(f4().a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha75 : in.swiggy.android.commonsui.ui.f.blackGrape60));
        this.k2.f(f4().a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha92 : in.swiggy.android.commonsui.ui.f.blackGrape80));
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        this.M = bundle != null ? bundle.getString("userPhoneNumber") : null;
        this.N = bundle != null ? bundle.getString("userName") : null;
        this.O = bundle != null ? bundle.getString("userEmail") : null;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("isSignupPoweredViaTruecaller")) : null;
        Boolean bool = Boolean.TRUE;
        this.P = Intrinsics.e(boolValueOf, bool);
        String str = this.M;
        ObservableField observableField = this.Y;
        observableField.f(str);
        String str2 = this.N;
        ObservableField observableField2 = this.c0;
        if (str2 != null && str2.length() > 0) {
            observableField2.f(this.N);
        }
        String str3 = this.O;
        ObservableField observableField3 = this.Z;
        if (str3 != null && str3.length() > 0) {
            observableField3.f(str3);
        }
        observableField.z(new d0(this, 0));
        observableField3.z(new d0(this, 1));
        if (Build.VERSION.SDK_INT < 26) {
            this.c2.setValue(bool);
        }
        observableField2.z(new d0(this, 2));
        this.p0.z(new d0(this, 3));
        this.A0.z(new d0(this, 4));
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d("signup");
        in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, "signup", "-", "-", u4());
        cVarF.getClass();
        b4().p(cVarF);
    }

    public final void s4() {
        this.m2.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
    }

    public final String u4() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("mobile-number", this.Y.b);
            jSONObject.putOpt("email-address", this.Z.b);
            jSONObject.putOpt("name", this.c0.b);
            if (this.e1.b && this.y1.b) {
                jSONObject.putOpt("referral-code", this.p0.b);
            }
            jSONObject.put("truecaller-signup-flow", this.P);
            String str = in.swiggy.android.analytics.gtm.b.f30011c;
            str.getClass();
            jSONObject.put("signup_launch_screen", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("e0", e2);
            return "-";
        }
    }

    public final boolean v4() {
        return com.airbnb.lottie.compose.a.C(this.H, "login_and_signup_v3_flow", true);
    }

    public final void w4(String str) {
        in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, "signup", "impression-sign-up-error", "-", str);
        cVarF.getClass();
        b4().a(cVarF);
    }

    public final void x4() {
        String str;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.o;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            this.I.T(Y3().getString(in.swiggy.android.nux_kit.c.network_not_available_message));
            return;
        }
        if (!this.g1.b) {
            this.A1.f(true);
            w4(this.T);
            return;
        }
        if (!this.x1.b) {
            this.T1.f(true);
            w4(this.V);
            return;
        }
        boolean zV4 = v4();
        ObservableBoolean observableBoolean = this.C1;
        ObservableBoolean observableBoolean2 = this.p1;
        ObservableField observableField = this.Z;
        if (zV4 && (str = (String) observableField.b) != null && str.length() > 0 && !observableBoolean2.b) {
            observableBoolean.f(true);
            w4(this.U);
            return;
        }
        if (!v4() && !observableBoolean2.b) {
            observableBoolean.f(true);
            w4(this.U);
            return;
        }
        ObservableBoolean observableBoolean3 = this.e1;
        if (observableBoolean3.b && !this.y1.b) {
            this.U1.f(true);
            w4(this.W);
            return;
        }
        this.c1.f(true);
        String str2 = (String) this.c0.b;
        String string = str2 != null ? StringsKt.u0(str2).toString() : null;
        String str3 = (String) this.Y.b;
        String str4 = (String) observableField.b;
        in.swiggy.android.tejas.oldapi.network.requests.w wVar = new in.swiggy.android.tejas.oldapi.network.requests.w(string, str3, str4 != null ? StringsKt.u0(str4).toString() : null, observableBoolean3.b ? (String) this.p0.b : null);
        int i2 = 19;
        if (v4()) {
            u1 u1Var = this.W1;
            if (u1Var == null || !u1Var.a()) {
                this.W1 = kotlinx.coroutines.n.w(this.X1, new coil.f(kotlinx.coroutines.a0.f87708a, i2), null, new SignUpViewModel$fireSignUpRequest$1(this, wVar, null), 2);
            }
        } else {
            c0 c0Var = new c0(this, wVar.mEmail);
            in.swiggy.android.menupage.provider.c cVar2 = new in.swiggy.android.menupage.provider.c(this, i2);
            in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(2);
            in.swiggy.android.tejas.apiServices.f fVar = this.J;
            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarB = fVar.k() ? fVar.g().b(wVar) : null;
            if (!fVar.k()) {
                dVarB = fVar.g().b(wVar).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar.j(dVarB);
            in.swiggy.android.networkutils.e eVarI = fVar.i(c0Var, cVar2, iVar);
            dVarJ.a(eVarI);
            fVar.b().b(eVarI);
        }
        in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, "signup", "click-signup-verify", "-", u4());
        cVarF.getClass();
        b4().d(cVarF);
    }
}
