package in.swiggy.android.nux.loginsignup.ui.username;

import android.app.Application;
import android.content.Intent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.loginsignup.j;
import in.swiggy.android.nux.onboarding.o;
import in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$Step;
import in.swiggy.android.nux.onboarding.x;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.nux.onboarding.viewmodel.f {
    public final ObservableField A0;
    public final ObservableField C0;
    public final in.swiggy.android.differentialapps.b Z;
    public final ObservableField c0;
    public final ObservableField c1;
    public final ObservableInt e1;
    public final Lazy g1;
    public final ObservableField p0;
    public k p1;
    public IFeatureFlags x1;
    public int y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.tejas.feature.signup.a aVar, Application application, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, j jVar, in.swiggy.android.differentialapps.b bVar) {
        super(aVar, application, eVar);
        application.getClass();
        jVar.getClass();
        bVar.getClass();
        this.Z = bVar;
        this.c0 = new ObservableField();
        this.p0 = new ObservableField(Boolean.FALSE);
        this.A0 = new ObservableField(0);
        this.C0 = new ObservableField(Integer.valueOf(((in.swiggy.android.differentialapps.c) bVar).a().b));
        this.c1 = new ObservableField(0);
        this.e1 = new ObservableInt(in.swiggy.android.nux.c.swiggy_one_button_color);
        this.g1 = LazyKt.lazy(new c(this, 2));
        i4(false);
        this.H.z(new e(this, 0));
        this.B.z(new e(this, 1));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        MutableLiveData mutableLiveData = this.U;
        if (i2 != 151 || i3 != -1) {
            if (i2 == 151 && i3 == 0) {
                mutableLiveData.setValue(new l(in.swiggy.android.nux.onboarding.e.f60877a));
                return;
            }
            return;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) T3()).K()) {
            mutableLiveData.setValue(new l(new o(this.y, in.swiggy.android.nux.f.signUpFragmentV3, in.swiggy.android.nux.f.action_signUpFragmentV3_to_notificationPermission)));
        } else {
            mutableLiveData.postValue(new l(in.swiggy.android.nux.onboarding.k.f60881a));
            mutableLiveData.setValue(new l(x.f60997a));
        }
    }

    @Override // in.swiggy.android.nux.onboarding.viewmodel.f
    public final boolean Y3(String str) {
        if (str != null && str.length() != 0 && str.charAt(0) == ' ') {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[\\p{L} ]+$", 2);
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        return matcher.find();
    }

    public final void h4() throws JSONException {
        V3().p(V3().f(9999, "signup", "impression-name-input", "-", JSONObjectInstrumentation.toString(com.appsflyer.internal.k.p("OnboardingFlowType", "ExpressOnboarding"))));
    }

    public final void i4(boolean z) {
        this.c0.f(new in.swiggy.android.dls.button.c(ButtonType.Primary, "Continue", null, null, z, null, 224));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z = true;
        this.z = true;
        this.K.f(W3().getString(in.swiggy.android.nux_kit.c.email_error_msg));
        this.J = W3().getString(in.swiggy.android.nux_kit.c.name_error_msg);
        ObservableField observableField = this.R;
        observableField.f("login_signup");
        this.S.f(observableField.b + "/scissors.json");
        ObservableBoolean observableBoolean = this.X;
        observableBoolean.f(true);
        if (observableBoolean.b) {
            this.I = NameAndEmailFragmentViewModel$Step.BOTH_NAME_AND_EMAIL;
        }
        d4();
        in.swiggy.android.repositories.interfaces.b bVar = this.f60982m;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        boolean zW = com.facebook.appevents.internal.e.W(bVar);
        ObservableBoolean observableBoolean2 = this.x;
        if (zW) {
            observableBoolean2.f(false);
        } else {
            if (!this.w.b && !this.v.b) {
                z = false;
            }
            observableBoolean2.f(z);
        }
        in.swiggy.android.repositories.interfaces.b bVar2 = this.f60982m;
        if (bVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        if (com.facebook.appevents.internal.e.W(bVar2)) {
            V3().a(V3().t("signup-name", "impression-name-input", "-", 9999));
        }
        this.y1 = ((in.swiggy.android.commons.utils.contextservice.b) T3()).b.c();
        k kVar = this.p1;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        in.swiggy.android.commons.utils.a aVar = this.f60980k;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        this.e1.f(kVar.a(com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? g.darkSpringGreen : in.swiggy.android.nux.c.swiggy_one_button_color));
        int i2 = this.y1;
        k kVarW3 = W3();
        float fC = ((in.swiggy.android.commons.utils.contextservice.b) T3()).b.c() / ((in.swiggy.android.commons.utils.contextservice.b) T3()).t();
        in.swiggy.android.commons.utils.a aVar2 = this.f60980k;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        IFeatureFlags iFeatureFlags = this.q;
        if (iFeatureFlags != null) {
            com.facebook.appevents.internal.e.H(i2, null, this.A0, this.C0, this.c1, kVarW3, fC, aVar2, iFeatureFlags, this.Z);
        } else {
            Intrinsics.l("featureFlag");
            throw null;
        }
    }
}
