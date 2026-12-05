package in.swiggy.android.nux.onboarding.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Patterns;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.nux.onboarding.ProgressAnimation$Progress;
import in.swiggy.android.tejas.oldapi.network.requests.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends in.swiggy.android.mvvm.aarch.a {
    public u1 A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public NameAndEmailFragmentViewModel$Step I;
    public String J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableBoolean M;
    public final ObservableBoolean N;
    public final ObservableBoolean O;
    public String P;
    public String Q;
    public final ObservableField R;
    public final ObservableField S;
    public final Lazy T;
    public final MutableLiveData U;
    public final MutableLiveData V;
    public final MutableLiveData W;
    public final ObservableBoolean X;
    public final ObservableBoolean Y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.signup.a f60973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Application f60974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.e f60975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f60976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f60977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f60978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.impl.a f60979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f60980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f60981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f60982m;
    public SharedPreferences n;
    public a0 o;
    public dagger.a p;
    public IFeatureFlags q;
    public String r;
    public String s;
    public final ObservableField t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public boolean y;
    public boolean z;

    public f(in.swiggy.android.tejas.feature.signup.a aVar, Application application, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar) {
        application.getClass();
        this.f60973d = aVar;
        this.f60974e = application;
        this.f60975f = eVar;
        this.t = new ObservableField("");
        this.u = new ObservableBoolean(true);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean(false);
        this.B = new ObservableField("");
        this.C = new ObservableField("");
        Boolean bool = Boolean.FALSE;
        this.D = new ObservableField(bool);
        this.E = new ObservableField(bool);
        this.F = new ObservableField("");
        this.G = new ObservableField(bool);
        this.H = new ObservableField(bool);
        this.I = NameAndEmailFragmentViewModel$Step.ONLY_NAME;
        this.K = new ObservableField();
        this.L = new ObservableField();
        this.M = new ObservableBoolean(false);
        this.N = new ObservableBoolean(false);
        this.O = new ObservableBoolean(false);
        this.R = new ObservableField();
        this.S = new ObservableField();
        this.T = LazyKt.lazy(new a(this, 1));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.U = mutableLiveData;
        this.V = mutableLiveData;
        this.W = new MutableLiveData(ProgressAnimation$Progress.ONE);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
    }

    public static final void R3(f fVar) {
        String str = (String) fVar.B.b;
        boolean z = Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.T(str) ^ true) : null, Boolean.TRUE) && !fVar.Y3(str);
        fVar.M.f(z);
        fVar.O.f(z);
        if (z) {
            String str2 = fVar.J;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("error_message", str2);
            String strW = x.W(jSONObject);
            in.swiggy.android.analytics.interfaces.a aVarV3 = fVar.V3();
            in.swiggy.android.repositories.interfaces.b bVar = fVar.f60982m;
            if (bVar != null) {
                fVar.V3().a(aVarV3.f(9999, com.facebook.appevents.internal.e.W(bVar) ? "signup-name" : "signup", "impression-signup-name-error", "-", strW));
            } else {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
        }
    }

    public static boolean X3(String str) {
        return Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.T(str) ^ true) : null, Boolean.TRUE) && Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    public final void S3() {
        this.H.f(Boolean.FALSE);
        if (a4()) {
            String str = (String) this.B.b;
            w wVar = new w(str != null ? StringsKt.u0(str).toString() : null, this.r, (String) this.C.b, null);
            Context applicationContext = this.f60974e.getApplicationContext();
            applicationContext.getClass();
            in.swiggy.android.commons.utils.a aVar = this.f60980k;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
            b bVar = new b(this, 0);
            IFeatureFlags iFeatureFlags = this.q;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlag");
                throw null;
            }
            CloningSignals cloningSignalsW = h0.w(applicationContext, appTypeA, bVar, com.bumptech.glide.e.y(iFeatureFlags));
            u1 u1Var = this.A;
            if (u1Var == null || !u1Var.a()) {
                this.A = n.w(ViewModelKt.getViewModelScope(this), new d(this), null, new NameAndEmailFragmentViewModel$doSignUp$1(this, cloningSignalsW, wVar, null), 2);
            }
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f60977h;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final MutableLiveData U3() {
        return this.V;
    }

    public final in.swiggy.android.analytics.interfaces.a V3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f60978i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final k W3() {
        k kVar = this.f60976g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public abstract boolean Y3(String str);

    public final boolean Z3(String str) {
        String string;
        return str != null && (string = StringsKt.u0(str).toString()) != null && com.facebook.appevents.j.D(1, Integer.valueOf(string.length())) && Y3(str);
    }

    public final boolean a4() {
        String str;
        boolean z = this.X.b;
        ObservableField observableField = this.B;
        ObservableField observableField2 = this.C;
        if (z && (str = (String) observableField2.b) != null && StringsKt.T(str)) {
            return Z3((String) observableField.b);
        }
        return Z3((String) observableField.b) && X3((String) observableField2.b);
    }

    public final void b4() throws JSONException {
        V3().d(V3().f(9999, "signup", "click-signup-verify", "-", JSONObjectInstrumentation.toString(com.appsflyer.internal.k.p("OnboardingFlowType", "ExpressOnboarding"))));
    }

    public final void c4() throws JSONException {
        String name;
        in.swiggy.android.analytics.interfaces.a aVarV3 = V3();
        in.swiggy.android.repositories.interfaces.b bVar = this.f60982m;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        String str = com.facebook.appevents.internal.e.W(bVar) ? "signup-name" : "signup";
        JSONObject jSONObject = new JSONObject();
        if (this.X.b) {
            try {
                jSONObject.putOpt("mobile-number", this.r);
                jSONObject.putOpt("name", (String) this.B.b);
                jSONObject.putOpt("email", (String) this.C.b);
            } catch (JSONException e2) {
                if (getClass().isAnonymousClass()) {
                    name = getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
        jSONObject.put("signup_email_id_optional", "true");
        V3().p(aVarV3.f(9999, str, "-", "-", a1.o(jSONObject, jSONObject, "signup_launch_screen", this.s)));
    }

    public final void d4() {
        int i2;
        Boolean boolValueOf;
        String string;
        int i3 = c.f60970a[this.I.ordinal()];
        ObservableField observableField = this.B;
        ObservableField observableField2 = this.D;
        ObservableField observableField3 = this.F;
        ObservableBoolean observableBoolean = this.v;
        ObservableBoolean observableBoolean2 = this.u;
        ObservableBoolean observableBoolean3 = this.w;
        ObservableField observableField4 = this.t;
        if (i3 == 1) {
            c4();
            observableField4.f(W3().getString(in.swiggy.android.nux_kit.c.help_us_get_to_know_you));
            observableBoolean2.f(false);
            observableBoolean.f(false);
            observableBoolean3.f(true);
            observableField3.f(W3().getString(in.swiggy.android.nux_kit.c.confirm_details));
            observableField2.f(Boolean.TRUE);
            observableField.z(new e(this, 0));
            n.w(ViewModelKt.getViewModelScope(this), null, null, new NameAndEmailFragmentViewModel$emailValidation$1(this, null), 3);
            return;
        }
        ObservableField observableField5 = this.E;
        MutableLiveData mutableLiveData = this.W;
        ObservableField observableField6 = this.H;
        ObservableField observableField7 = this.G;
        if (i3 != 2) {
            if (i3 != 3) {
                p.j();
                return;
            }
            in.swiggy.android.repositories.interfaces.b bVar = this.f60982m;
            if (bVar == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            if (!com.facebook.appevents.internal.e.W(bVar)) {
                c4();
            }
            Boolean bool = Boolean.FALSE;
            observableField7.f(bool);
            observableField6.f(bool);
            mutableLiveData.setValue(ProgressAnimation$Progress.TWO);
            observableField4.f(W3().getString(in.swiggy.android.nux_kit.c.help_us_with_your_email));
            observableBoolean3.f(false);
            observableBoolean2.f(false);
            observableBoolean.f(true);
            observableField3.f(W3().getString(in.swiggy.android.nux_kit.c.next));
            observableField5.f(Boolean.TRUE);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new NameAndEmailFragmentViewModel$emailValidation$1(this, null), 3);
            return;
        }
        c4();
        mutableLiveData.setValue(ProgressAnimation$Progress.ONE);
        observableField4.f(W3().getString(in.swiggy.android.nux_kit.c.help_us_with_your_name));
        observableBoolean3.f(false);
        observableBoolean.f(false);
        Boolean bool2 = Boolean.FALSE;
        observableField5.f(bool2);
        observableField6.f(bool2);
        this.C.f("");
        this.N.f(false);
        observableBoolean2.f(true);
        observableField3.f(W3().getString(in.swiggy.android.nux_kit.c.next));
        observableField2.f(Boolean.TRUE);
        String str = (String) observableField.b;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            i2 = 1;
            boolValueOf = null;
        } else {
            i2 = 1;
            boolValueOf = Boolean.valueOf(!StringsKt.T(string));
        }
        observableField7.f(boolValueOf);
        observableField.z(new e(this, i2));
    }

    public final void e4(boolean z) {
        this.y = z;
    }

    public final void f4(String str) {
        this.r = str;
    }

    public final void g4(String str) {
        this.s = str;
    }
}
