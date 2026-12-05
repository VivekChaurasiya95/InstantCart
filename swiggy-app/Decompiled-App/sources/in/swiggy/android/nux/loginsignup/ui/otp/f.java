package in.swiggy.android.nux.loginsignup.ui.otp;

import android.app.Application;
import android.content.Intent;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.onboarding.o;
import in.swiggy.android.nux.onboarding.s;
import in.swiggy.android.nux.onboarding.u;
import in.swiggy.android.nux.onboarding.viewmodel.j;
import in.swiggy.android.nux.onboarding.x;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends j {
    public final ObservableField A2;
    public IFeatureFlags B2;
    public final MutableLiveData C2;
    public final MutableLiveData D2;
    public final in.swiggy.android.differentialapps.b u2;
    public final in.swiggy.android.commons.utils.a v2;
    public final ObservableField w2;
    public final ObservableField x2;
    public final ObservableField y2;
    public final ObservableField z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.tejas.feature.auth.b bVar, in.swiggy.android.tejas.feature.otprequest.usecase.c cVar, in.swiggy.android.tejas.feature.otprequest.usecase.d dVar, in.swiggy.android.tejas.feature.otprequest.usecase.b bVar2, in.swiggy.android.tejas.feature.otprequest.usecase.a aVar, Application application, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar2, in.swiggy.android.differentialapps.b bVar3, in.swiggy.android.commons.utils.a aVar3) {
        super(bVar, cVar, dVar, bVar2, aVar, application, eVar, aVar2, aVar3);
        application.getClass();
        aVar2.getClass();
        bVar3.getClass();
        aVar3.getClass();
        this.u2 = bVar3;
        this.v2 = aVar3;
        this.w2 = new ObservableField("");
        this.x2 = new ObservableField(Integer.valueOf(((in.swiggy.android.differentialapps.c) bVar3).a().b));
        this.y2 = new ObservableField(0);
        this.z2 = new ObservableField(0);
        this.A2 = new ObservableField("");
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.C2 = mutableLiveData;
        this.D2 = mutableLiveData;
    }

    @Override // in.swiggy.android.nux.onboarding.viewmodel.j
    public final void H4(String str) {
        str.getClass();
        this.g2.f(true);
        this.C0.postValue(new in.swiggy.android.composer.feature.onboarding.compose.data.e(str));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        String strGroup;
        MutableLiveData mutableLiveData = this.Z;
        if (i2 == 2) {
            mutableLiveData.postValue(new l(u.f60906a));
            ((in.swiggy.android.repositories.saveablecontexts.f) b4()).q0();
        } else if (i2 == 21) {
            if (i3 == -1) {
                k4();
            } else {
                mutableLiveData.postValue(new l(s.f60892a));
            }
        } else if (i2 == 150) {
            if (i3 == -1) {
                String stringExtra = intent != null ? intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE") : null;
                if (stringExtra != null) {
                    Matcher matcher = in.swiggy.android.repositories.saveablecontexts.f.W.matcher(stringExtra);
                    if (!matcher.find() || (strGroup = matcher.group(0)) == null) {
                        strGroup = "";
                    }
                } else {
                    strGroup = "";
                }
                if (this.O.b(strGroup)) {
                    ((in.swiggy.android.repositories.saveablecontexts.f) b4()).l0(strGroup);
                    this.U = true;
                    A4(strGroup);
                    t4("Sms-consent");
                }
                in.swiggy.android.analytics.gtm.c cVarT = a4().t("otp-verify", "click-user-consent-request", "allowed", 9999);
                cVarT.getClass();
                a4().d(cVarT);
            } else {
                in.swiggy.android.analytics.gtm.c cVarT2 = a4().t("otp-verify", "click-user-consent-request", "denied", 9999);
                cVarT2.getClass();
                a4().d(cVarT2);
            }
        }
        if (i2 != 151 || i3 != -1) {
            if (i2 == 151 && i3 == 0) {
                mutableLiveData.setValue(new l(in.swiggy.android.nux.onboarding.e.f60877a));
                return;
            }
            return;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) Y3()).K()) {
            mutableLiveData.setValue(new l(new o(this.k2, in.swiggy.android.nux.f.otpFragmentV3, in.swiggy.android.nux.f.action_otpFragmentV3_to_notificationPermission)));
        } else {
            this.u2.getClass();
            mutableLiveData.setValue(new l(x.f60997a));
        }
    }

    public final MutableLiveData L4() {
        return this.D2;
    }

    public final void M4(String str) throws JSONException {
        a4().d(a4().f(9999, "otp-verify", "click_get_otp", str, JSONObjectInstrumentation.toString(k.p("OnboardingFlowType", "ExpressOnboarding"))));
    }

    public final void N4() {
        a4().p(a4().f(9999, "otp-verify", "impression-otp-input", "-", JSONObjectInstrumentation.toString(k.p("OnboardingFlowType", "ExpressOnboarding"))));
    }

    @Override // in.swiggy.android.nux.onboarding.viewmodel.j, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.i2 = true;
        super.init();
        this.A2.f(d4().getString(this.D ? in.swiggy.android.nux_kit.c.enter_verification_code_whats_app : in.swiggy.android.nux_kit.c.enter_verification_code));
        boolean z = this.D;
        String str = this.z;
        this.w2.f(z ? w.k("Sent to ", str) : w.k("Sent to +91 ", str));
        int iC = ((in.swiggy.android.commons.utils.contextservice.b) Y3()).b.c();
        in.swiggy.android.mvvm.services.k kVarD4 = d4();
        float fC = ((in.swiggy.android.commons.utils.contextservice.b) Y3()).b.c() / ((in.swiggy.android.commons.utils.contextservice.b) Y3()).t();
        IFeatureFlags iFeatureFlags = this.B2;
        if (iFeatureFlags != null) {
            com.facebook.appevents.internal.e.H(iC, null, this.y2, this.x2, this.z2, kVarD4, fC, this.v2, iFeatureFlags, this.u2);
        } else {
            Intrinsics.l("featureFlags");
            throw null;
        }
    }

    @Override // in.swiggy.android.nux.onboarding.viewmodel.j
    public final void p4() throws JSONException {
        M4("via_Call");
        super.p4();
    }
}
