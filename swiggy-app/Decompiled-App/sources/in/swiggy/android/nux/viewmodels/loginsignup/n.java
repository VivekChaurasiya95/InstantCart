package in.swiggy.android.nux.viewmodels.loginsignup;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.ads.y;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.tns.duplix.v1.CloningSignals;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.feature.user.r;
import in.swiggy.android.tejas.feature.user.u;
import in.swiggy.android.tejas.oldapi.network.requests.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends in.swiggy.android.nux.login.h {
    public static final /* synthetic */ int G2 = 0;
    public u A0;
    public final int A1;
    public final ObservableBoolean A2;
    public final Lazy B2;
    public r C0;
    public final ObservableField C1;
    public final ObservableInt C2;
    public final ObservableInt D2;
    public final ObservableInt E2;
    public ArrayList F2;
    public final LoginSignupServices I;
    public final in.swiggy.android.tejas.apiServices.f J;
    public final in.swiggy.android.tejas.feature.auth.a K;
    public final in.swiggy.android.commons.utils.a L;
    public final in.swiggy.android.differentialapps.b M;
    public final kotlinx.coroutines.scheduling.d N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public final ObservableBoolean S;
    public final ObservableField T;
    public final ObservableField T1;
    public final Lazy U;
    public final ObservableField U1;
    public final Lazy V;
    public final ObservableField V1;
    public final boolean W;
    public final ObservableField W1;
    public final ObservableField X;
    public final ObservableField X1;
    public in.swiggy.android.commoninterfaces.l Y;
    public final ObservableField Y1;
    public Application Z;
    public final ObservableField Z1;
    public final in.swiggy.android.commons.validation.d a2;
    public final ObservableField b2;
    public in.swiggy.android.tejas.feature.auth.b c0;
    public in.swiggy.android.analytics.gtm.b c1;
    public final ObservableField c2;
    public final ObservableField d2;
    public in.swiggy.android.feature.logout.b e1;
    public boolean e2;
    public final ObservableBoolean f2;
    public in.swiggy.android.nux.loginsignup.ephemeral.b g1;
    public boolean g2;
    public m h2;
    public boolean i2;
    public final ObservableBoolean j2;
    public final ObservableBoolean k2;
    public final ObservableBoolean l2;
    public boolean m2;
    public final int n2;
    public u1 o2;
    public in.swiggy.android.tejas.feature.otpverification.b p0;
    public dagger.a p1;
    public u1 p2;
    public l q2;
    public l r2;
    public l s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public final ObservableBoolean w2;
    public final ObservableField x1;
    public final ObservableBoolean x2;
    public final ObservableBoolean y1;
    public final ObservableBoolean y2;
    public final ObservableBoolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LoginSignupServices loginSignupServices, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.tejas.feature.auth.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.tejas.feature.home.launchconfig.d dVar, in.swiggy.android.feature.fingerprint.bureau.a aVar3, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, IFeatureFlags iFeatureFlags) {
        super(loginSignupServices, eVar, dVar, aVar3, iFeatureFlags);
        loginSignupServices.getClass();
        fVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        dVar.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.I = loginSignupServices;
        this.J = fVar;
        this.K = aVar;
        this.L = aVar2;
        this.M = bVar;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        this.N = kotlinx.coroutines.scheduling.d.f88225a;
        this.Q = "+91";
        this.S = new ObservableBoolean(false);
        this.T = new ObservableField(Haptic.None);
        this.U = LazyKt.lazy(new f(this, 0));
        this.V = LazyKt.lazy(new f(this, 1));
        this.W = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a());
        this.X = new ObservableField(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
        Boolean bool = Boolean.FALSE;
        this.x1 = new ObservableField(bool);
        this.y1 = new ObservableBoolean(false);
        this.A1 = ((in.swiggy.android.differentialapps.c) bVar).a().f41492f;
        this.C1 = new ObservableField("");
        this.T1 = new ObservableField("");
        this.U1 = new ObservableField("");
        this.V1 = new ObservableField("");
        this.W1 = new ObservableField("");
        this.X1 = new ObservableField("");
        this.Y1 = new ObservableField();
        this.Z1 = new ObservableField();
        this.a2 = new in.swiggy.android.commons.validation.d();
        this.b2 = new ObservableField("");
        this.c2 = new ObservableField(bool);
        this.d2 = new ObservableField(1);
        this.f2 = new ObservableBoolean(false);
        this.j2 = new ObservableBoolean(false);
        this.k2 = new ObservableBoolean(false);
        this.l2 = new ObservableBoolean(false);
        this.m2 = true;
        this.n2 = 4;
        this.w2 = new ObservableBoolean(false);
        this.x2 = new ObservableBoolean(false);
        this.y2 = new ObservableBoolean(false);
        this.z2 = new ObservableBoolean(false);
        this.A2 = new ObservableBoolean(false);
        this.B2 = LazyKt.lazy(new f(this, 2));
        this.C2 = new ObservableInt(0);
        this.D2 = new ObservableInt(0);
        this.E2 = new ObservableInt(0);
    }

    public static final void r4(n nVar, Response response, String str) {
        String string;
        String string2;
        nVar.getClass();
        if (!response.isSuccessful()) {
            nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
            return;
        }
        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) response.body();
        Integer statusCode = bVar != null ? bVar.getStatusCode() : null;
        if (statusCode != null && statusCode.intValue() == 0) {
            boolean zEqualsIgnoreCase = "verify_via_call".equalsIgnoreCase(str);
            nVar.K4(zEqualsIgnoreCase);
            if (zEqualsIgnoreCase) {
                u1 u1Var = nVar.p2;
                if (u1Var == null || !u1Var.a()) {
                    nVar.p2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(nVar), nVar.N, null, new ForgotPasswordOTPViewModel$pollCallVerificationStatus$1(new coil.f(a0.f87708a, 22), nVar, null), 2);
                    return;
                }
                return;
            }
            return;
        }
        if (statusCode != null && statusCode.intValue() == 9) {
            if (bVar == null || (string2 = bVar.getStatusMessage()) == null) {
                string2 = nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_limit_exceeded_try_later);
            }
            nVar.C4(string2, false);
            return;
        }
        if (bVar == null || (string = bVar.getStatusMessage()) == null) {
            string = nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message);
        }
        nVar.C4(string, true);
    }

    public final void A4(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t("otp-verify", str, "-", 9999);
        cVarT.getClass();
        b4().a(cVarT);
    }

    public final void B4() {
        z4("click-verify-via-call");
        t4();
        ArrayList arrayList = this.F2;
        if (arrayList == null) {
            Intrinsics.l("verificationOptionsList");
            throw null;
        }
        if (!arrayList.contains("verify_via_call")) {
            new b(this, 1).run();
        } else {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.N.plus(new j(this, 0)), null, new ForgotPasswordOTPViewModel$onCallClicked$1(this, null), 2);
        }
    }

    public final void C4(String str, boolean z) {
        str.getClass();
        this.x1.f(Boolean.FALSE);
        this.y1.f(true);
        ObservableBoolean observableBoolean = this.A2;
        if (z) {
            if (!observableBoolean.b) {
                J4();
            }
            u4();
        } else {
            this.w2.f(false);
            this.y2.f(false);
            this.x2.f(false);
            observableBoolean.f(false);
        }
        if (observableBoolean.b) {
            str = w.m(str, ". ", f4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
        }
        this.V1.f(str);
        Haptic haptic = Haptic.Error;
        ObservableField observableField = this.T;
        observableField.f(haptic);
        observableField.b();
        this.W1.f(x.t(o6.o(str), f4().getString(in.swiggy.android.nux_kit.c.otp_smallcase), f4().getString(in.swiggy.android.nux_kit.c.otp_content_description), false));
        this.S.f(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    public final void D4(String str) {
        n nVar;
        String str2;
        com.facebook.appevents.internal.e.P(a4(), "IS_OTP_AUTO_READ", Boolean.valueOf(str.equals("Sms-consent")));
        z4("click-verify-otp");
        this.e2 = true;
        this.x1.f(Boolean.FALSE);
        LoginSignupServices loginSignupServices = this.I;
        loginSignupServices.U();
        String str3 = (String) this.X1.b;
        if (!this.a2.b(str3) || str3 == null) {
            nVar = this;
            loginSignupServices.T("OTP cannot be left blank");
        } else {
            this.S.f(true);
            c cVar = new c(this, 8);
            int i2 = 0;
            if (x.q(this.P, "account_deletion", false)) {
                try {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().w2()), null, new ForgotPasswordOTPViewModel$sendAccountDeleteRequest$$inlined$launch$1(this, null), 2);
                } catch (Throwable th) {
                    I4(null);
                    in.swiggy.android.commons.utils.w.l("n", th);
                }
            } else if (x.q(this.P, "editAccount", true) || Intrinsics.e(this.P, "webEditProfile")) {
                nVar = this;
                String str4 = nVar.O;
                q qVar = new q();
                qVar.mOTP = str3;
                qVar.mNumber = str4;
                nVar.e4().f("otp-verify-edit-number");
                in.swiggy.android.tejas.oldapi.c cVar2 = new in.swiggy.android.tejas.oldapi.c(new c(nVar, 9), new c(nVar, i2));
                in.swiggy.android.tejas.apiServices.f fVar = nVar.J;
                io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.commons.api.models.b>> dVarE = fVar.k() ? fVar.g().e(qVar) : null;
                if (!fVar.k()) {
                    dVarE = fVar.g().e(qVar).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                }
                io.reactivex.d dVarJ = fVar.j(dVarE);
                in.swiggy.android.networkutils.e eVarI = fVar.i(cVar2, cVar, null);
                dVarJ.a(eVarI);
                fVar.b().b(eVarI);
            } else {
                String str5 = this.P;
                if (str5 != null) {
                    switch (str5) {
                        case "otpVerifySetPwd":
                            str2 = "otp-verify-create-password";
                            break;
                        case "signup":
                            str2 = "otp-verify-sign-up";
                            break;
                        case "onlyOTPVerify":
                            str2 = "otp-verify-user-verify";
                            break;
                        case "forgotPassword":
                            str2 = "otp-verify-forgot-password";
                            break;
                        default:
                            str2 = "otp-verify-other";
                            break;
                    }
                } else {
                    str2 = "otp-verify-other";
                }
                String str6 = str2;
                e4().f(str6);
                Application application = this.Z;
                if (application == null) {
                    Intrinsics.l("application");
                    throw null;
                }
                Context applicationContext = application.getApplicationContext();
                applicationContext.getClass();
                CloningSignals cloningSignalsW = h0.w(applicationContext, ((in.swiggy.android.dependencyconfig.d) this.L).a(), new d(this, 2), com.bumptech.glide.e.y(this.H));
                u1 u1Var = this.o2;
                if (u1Var == null || !u1Var.a()) {
                    nVar = this;
                    nVar.o2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ForgotPasswordOTPViewModel$doSignIn$1(cloningSignalsW, str3, str, nVar, str6, null), 3);
                }
            }
            nVar = this;
        }
        nVar.s4();
    }

    public final void E4() {
        t4();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.N.plus(new j(this, 1)), null, new ForgotPasswordOTPViewModel$requestWhatsAppOtp$1(this, null), 2);
    }

    public final void F4() {
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarG;
        if (Intrinsics.e(this.P, "account_deletion")) {
            try {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().w2()), null, new ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1(this, null), 2);
                return;
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("n", th);
                u4();
                return;
            }
        }
        boolean zY4 = y4();
        String str = this.O;
        int i2 = 7;
        in.swiggy.android.tejas.apiServices.f fVar = this.J;
        if (zY4) {
            in.swiggy.android.commoninterfaces.l lVar = this.Y;
            if (lVar == null) {
                Intrinsics.l("webConstants");
                throw null;
            }
            ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
            g gVar = new g(this, "https://profile.swiggy.comapi/v3/app/sms_otp");
            c cVar = new c(this, i2);
            in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(3);
            dVarG = fVar.k() ? fVar.g().h(str) : null;
            if (!fVar.k()) {
                dVarG = fVar.g().h(str).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar.j(dVarG);
            in.swiggy.android.networkutils.e eVarI = fVar.i(gVar, cVar, iVar);
            dVarJ.a(eVarI);
            fVar.b().b(eVarI);
            return;
        }
        in.swiggy.android.commoninterfaces.l lVar2 = this.Y;
        if (lVar2 == null) {
            Intrinsics.l("webConstants");
            throw null;
        }
        ((in.swiggy.android.feature.web.a) lVar2).f50656c.getClass();
        g gVar2 = new g(this, "https://profile.swiggy.comapi/v2/app/sms_otp");
        c cVar2 = new c(this, i2);
        in.swiggy.android.accounts.viewmodel.i iVar2 = new in.swiggy.android.accounts.viewmodel.i(3);
        dVarG = fVar.k() ? fVar.g().g(str) : null;
        if (!fVar.k()) {
            dVarG = fVar.g().g(str).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ2 = fVar.j(dVarG);
        in.swiggy.android.networkutils.e eVarI2 = fVar.i(gVar2, cVar2, iVar2);
        dVarJ2.a(eVarI2);
        fVar.b().b(eVarI2);
    }

    public final void G4() {
        String str = this.O;
        new in.swiggy.android.tejas.oldapi.network.requests.a();
        in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new c(this, 5), new c(this, 6));
        c cVar2 = new c(this, 4);
        in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(3);
        in.swiggy.android.tejas.apiServices.f fVar = this.J;
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<Object>> dVarD = fVar.k() ? fVar.g().d(new in.swiggy.android.tejas.oldapi.network.requests.r(str)) : null;
        if (!fVar.k()) {
            dVarD = fVar.g().d(new in.swiggy.android.tejas.oldapi.network.requests.r(str)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ = fVar.j(dVarD);
        in.swiggy.android.networkutils.e eVarI = fVar.i(cVar, cVar2, iVar);
        dVarJ.a(eVarI);
        fVar.b().b(eVarI);
    }

    public final void H4(String str) {
        str.getClass();
        if (this.a2.b(str)) {
            this.X1.f(str);
        }
    }

    public final void I4(String str) {
        this.S.f(false);
        if (str == null) {
            str = f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_nux);
        }
        this.V1.f(str);
        Haptic haptic = Haptic.Error;
        ObservableField observableField = this.T;
        observableField.f(haptic);
        observableField.b();
        this.y1.f(true);
        J4();
        s4();
    }

    public final void J4() {
        this.w2.f(this.t2);
        this.x2.f(this.u2);
        this.y2.f(this.v2);
        this.A2.f(this.t2 || this.u2 || this.v2);
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        String strGroup;
        LoginSignupServices loginSignupServices = this.I;
        if (i2 == 2) {
            loginSignupServices.P();
            ((in.swiggy.android.repositories.saveablecontexts.f) d4()).q0();
            return;
        }
        if (i2 == 22) {
            if (i3 != -1) {
                loginSignupServices.P();
                return;
            }
            y.f20273c = true;
            loginSignupServices.P();
            ((in.swiggy.android.repositories.saveablecontexts.f) d4()).q0();
            return;
        }
        if (i2 == 150) {
            if (i3 != -1) {
                in.swiggy.android.analytics.gtm.c cVarT = b4().t("otp-verify", "click-user-consent-request", "denied", 9999);
                cVarT.getClass();
                b4().d(cVarT);
                return;
            }
            String stringExtra = intent != null ? intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE") : null;
            String str = "";
            if (stringExtra != null) {
                Matcher matcher = in.swiggy.android.repositories.saveablecontexts.f.W.matcher(stringExtra);
                if (matcher.find() && (strGroup = matcher.group(0)) != null) {
                    str = strGroup;
                }
            }
            if (this.a2.b(str)) {
                ((in.swiggy.android.repositories.saveablecontexts.f) d4()).l0(str);
                this.i2 = true;
                this.X1.f(str);
                D4("Sms-consent");
            }
            in.swiggy.android.analytics.gtm.c cVarT2 = b4().t("otp-verify", "click-user-consent-request", "allowed", 9999);
            cVarT2.getClass();
            b4().d(cVarT2);
        }
    }

    public final void K4(boolean z) {
        t4();
        this.f2.f(false);
        this.d2.f(1);
        m mVar = new m(this, z);
        this.h2 = mVar;
        mVar.start();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        this.S.f(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:119:0x0215  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        int i2;
        String string;
        boolean z2 = this.R;
        ObservableBoolean observableBoolean = this.z2;
        int i3 = 1;
        if (z2) {
            this.t2 = false;
            this.v2 = false;
            this.u2 = true;
            observableBoolean.f(true);
        } else {
            String string2 = a4().getString("android_reverification_options_list", "[\"otp_via_sms\",\"verify_via_call\"]");
            if (string2 == null) {
                string2 = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
            this.F2 = com.facebook.internal.x.Y(string2);
            if (Intrinsics.e(this.P, "account_deletion")) {
                ArrayList arrayList = this.F2;
                if (arrayList == null) {
                    Intrinsics.l("verificationOptionsList");
                    throw null;
                }
                boolean zContains = arrayList.contains("otp_via_sms");
                this.t2 = zContains;
                observableBoolean.f(zContains);
            } else {
                boolean zE = Intrinsics.e(this.P, "webEditProfile");
                ArrayList arrayList2 = this.F2;
                if (zE) {
                    if (arrayList2 == null) {
                        Intrinsics.l("verificationOptionsList");
                        throw null;
                    }
                    boolean zContains2 = arrayList2.contains("otp_via_sms");
                    this.t2 = zContains2;
                    observableBoolean.f(zContains2);
                } else {
                    if (arrayList2 == null) {
                        Intrinsics.l("verificationOptionsList");
                        throw null;
                    }
                    this.t2 = arrayList2.contains("otp_via_sms");
                    ArrayList arrayList3 = this.F2;
                    if (arrayList3 == null) {
                        Intrinsics.l("verificationOptionsList");
                        throw null;
                    }
                    this.u2 = arrayList3.contains("whatsapp");
                    ArrayList arrayList4 = this.F2;
                    if (arrayList4 == null) {
                        Intrinsics.l("verificationOptionsList");
                        throw null;
                    }
                    if (arrayList4.contains("verify_via_call")) {
                        z = true;
                    } else {
                        ArrayList arrayList5 = this.F2;
                        if (arrayList5 == null) {
                            Intrinsics.l("verificationOptionsList");
                            throw null;
                        }
                        if (arrayList5.contains("otp_via_call")) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    this.v2 = z;
                    observableBoolean.f(this.t2 || this.u2 || z);
                }
            }
        }
        boolean zE2 = Intrinsics.e(this.P, "account_deletion");
        ObservableField observableField = this.U1;
        if (zE2) {
            observableField.f(f4().getString(in.swiggy.android.nux_kit.c.verify_deletion));
        } else {
            observableField.f(f4().getString(in.swiggy.android.nux_kit.c.verify_detail_v2));
        }
        Lazy lazy = this.B2;
        this.a2.c(new in.swiggy.android.commons.validation.b((String) lazy.getF87262a()));
        if (Intrinsics.e(this.P, "account_deletion")) {
            dagger.a aVar = this.p1;
            if (aVar == null) {
                Intrinsics.l("userDetailsUseCase");
                throw null;
            }
            this.O = ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).f();
        }
        this.T1.f(String.format(f4().getString(in.swiggy.android.nux_kit.c.forgot_password_enter_otp_received), Arrays.copyOf(new Object[]{w4()}, 1)));
        String str = this.O;
        int i4 = 29;
        LoginSignupServices loginSignupServices = this.I;
        if (str != null) {
            in.swiggy.android.mvvm.services.k kVarF4 = f4();
            int i5 = in.swiggy.android.nux_kit.c.verify_otp_header_content_description;
            String str2 = this.O;
            if (str2 != null) {
                String strT = x.t(str2, "", " ", false);
                int length = strT.length() - 1;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 > length) {
                        i2 = i3;
                        break;
                    }
                    i2 = i3;
                    int i8 = Intrinsics.f(strT.charAt(i7 == 0 ? i6 : length), 32) <= 0 ? i2 : 0;
                    if (i7 == 0) {
                        if (i8 == 0) {
                            i3 = i2;
                            i7 = i3;
                        } else {
                            i6++;
                        }
                    } else if (i8 == 0) {
                        break;
                    } else {
                        length--;
                    }
                    i3 = i2;
                }
                string = strT.subSequence(i6, length + 1).toString();
            } else {
                i2 = 1;
                string = null;
            }
            this.C1.f(kVarF4.d(i5, string));
            if (this.R) {
                E4();
            } else {
                Context context = loginSignupServices.f60999l.getF30397e();
                if (context != null) {
                    new zzab(context).startSmsUserConsent(null).d(new in.swiggy.android.docamerapaybill.fragments.a(29));
                }
                String str3 = this.P;
                if (str3 != null) {
                    switch (str3) {
                        case "otpVerifySetPwd":
                            F4();
                            break;
                        case "signup":
                            K4(false);
                            break;
                        case "webEditProfile":
                            G4();
                            break;
                        case "onlyOTPVerify":
                            F4();
                            break;
                        case "forgotPassword":
                            F4();
                            break;
                        case "editAccount":
                            F4();
                            break;
                        case "account_deletion":
                            K4(false);
                            break;
                        default:
                            loginSignupServices.W(new d(this, 3));
                            this.w2.f(false);
                            this.y2.f(false);
                            this.x2.f(false);
                            this.A2.f(false);
                            break;
                    }
                } else {
                    loginSignupServices.W(new d(this, 3));
                    this.w2.f(false);
                    this.y2.f(false);
                    this.x2.f(false);
                    this.A2.f(false);
                }
            }
        } else {
            i2 = 1;
            loginSignupServices.S(0, f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
        }
        l lVar = new l(this, 0);
        this.q2 = lVar;
        ObservableField observableField2 = this.Y1;
        observableField2.z(lVar);
        l lVar2 = new l(this, i2);
        this.r2 = lVar2;
        this.c2.z(lVar2);
        observableField2.f((String) lazy.getF87262a());
        l lVar3 = new l(this, 2);
        this.s2 = lVar3;
        this.X1.z(lVar3);
        this.v.b(((in.swiggy.android.repositories.saveablecontexts.f) d4()).P.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.menupage.provider.c(new d(this, 0), 28), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(21), i4)));
        in.swiggy.android.mvvm.services.k kVarF5 = f4();
        in.swiggy.android.commons.utils.a aVar2 = this.L;
        aVar2.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar2;
        this.C2.f(kVarF5.a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha92 : in.swiggy.android.commonsui.ui.f.blackGrape100));
        this.D2.f(f4().a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha75 : in.swiggy.android.commonsui.ui.f.blackGrape60));
        this.E2.f(f4().a(com.bumptech.glide.d.h0(dVar.a()) ? in.swiggy.android.dls.g.chalkAlpha92 : in.swiggy.android.commonsui.ui.f.blackGrape80));
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        String string;
        this.O = bundle != null ? bundle.getString("userPhoneNumber", null) : null;
        if (bundle == null || (string = bundle.getString("userCountryCode", this.Q)) == null) {
            string = this.Q;
        }
        this.Q = string;
        this.P = bundle != null ? bundle.getString("comingFrom", null) : null;
        this.R = !Intrinsics.e(this.Q, "+91");
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d("otp-verify");
        b4().h("otp-verify");
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        super.onDestroy();
        s4();
        u1 u1Var = this.p2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        LoginSignupServices loginSignupServices = this.I;
        loginSignupServices.U();
        loginSignupServices.n = null;
        io.reactivex.disposables.a aVar = loginSignupServices.f61000m;
        aVar.dispose();
        aVar.e();
        loginSignupServices.o = null;
        loginSignupServices.q = null;
        loginSignupServices.t = null;
        l lVar = this.q2;
        if (lVar != null) {
            this.Y1.y3(lVar);
        }
        l lVar2 = this.r2;
        if (lVar2 != null) {
            this.c2.y3(lVar2);
        }
        l lVar3 = this.s2;
        if (lVar3 != null) {
            this.X1.y3(lVar3);
        }
        this.q2 = null;
        this.r2 = null;
        this.s2 = null;
    }

    public final void s4() {
        m mVar = this.h2;
        if (mVar != null) {
            mVar.cancel();
        }
        this.b2.f("");
        u4();
    }

    public final void t4() {
        this.j2.f(false);
        this.k2.f(false);
        this.l2.f(false);
    }

    public final void u4() {
        if (this.w2.b) {
            this.j2.f(true);
            A4("impression-resend-sms");
        }
        if (this.y2.b) {
            this.k2.f(true);
            A4("impression-verify-via-call");
        }
        if (this.x2.b) {
            this.l2.f(true);
            A4("impression-verify-via-whatsapp");
        }
    }

    public final void v4(String str, String str2) {
        e4();
        e4().g(str);
    }

    public final String w4() {
        return w.m(this.Q, "-", this.O);
    }

    public final void x4(String str, Function0 function0) {
        str.getClass();
        in.swiggy.android.nux.feature.address.a.a(new i(new i(this.E.b(str), 0), 1), function0, new d(this, 1));
    }

    public final boolean y4() {
        return com.airbnb.lottie.compose.a.C(this.H, "login_and_signup_v3_flow", true);
    }

    public final void z4(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t("otp-verify", str, "-", 9999);
        cVarT.getClass();
        b4().d(cVarT);
    }
}
