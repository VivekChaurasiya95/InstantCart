package in.swiggy.android.nux.onboarding.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.appsflyer.AppsFlyerProperties;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.onboarding.a0;
import in.swiggy.android.nux.onboarding.b0;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ int t2 = 0;
    public String A;
    public final MutableLiveData A0;
    public final ObservableBoolean A1;
    public String B;
    public boolean C;
    public final MutableLiveData C0;
    public final ObservableBoolean C1;
    public boolean D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final in.swiggy.android.commons.validation.d O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public h T;
    public u1 T1;
    public boolean U;
    public boolean U1;
    public boolean V;
    public boolean V1;
    public final int W;
    public boolean W1;
    public final io.reactivex.disposables.a X;
    public final ObservableBoolean X1;
    public LambdaSubscriber Y;
    public final ObservableBoolean Y1;
    public final MutableLiveData Z;
    public final ObservableBoolean Z1;
    public final ObservableBoolean a2;
    public final ObservableBoolean b2;
    public final MutableLiveData c0;
    public final MutableLiveData c1;
    public final ObservableBoolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.auth.b f60987d;
    public final ObservableBoolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.otprequest.usecase.c f60988e;
    public final MutableLiveData e1;
    public boolean e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.otprequest.usecase.d f60989f;
    public final ObservableBoolean f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.otprequest.usecase.b f60990g;
    public final MutableLiveData g1;
    public final ObservableBoolean g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.otprequest.usecase.a f60991h;
    public final ObservableBoolean h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Application f60992i;
    public boolean i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.e f60993j;
    public m0 j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.analytics.loginsingup.a f60994k;
    public boolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60995l;
    public u1 l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f60996m;
    public ArrayList m2;
    public SharedPreferences n;
    public final h1 n2;
    public l o;
    public final h1 o2;
    public in.swiggy.android.commons.utils.contextservice.c p;
    public final MutableLiveData p0;
    public final ObservableBoolean p1;
    public final h1 p2;
    public in.swiggy.android.analytics.gtm.b q;
    public final h1 q2;
    public in.swiggy.android.analytics.interfaces.a r;
    public final Lazy r2;
    public in.swiggy.android.analytics.newrelic.b s;
    public final ObservableBoolean s2;
    public in.swiggy.android.repositories.interfaces.a t;
    public in.swiggy.android.repositories.interfaces.b u;
    public io.reactivex.processors.c v;
    public in.swiggy.android.nux.loginsignup.ephemeral.b w;
    public in.swiggy.android.differentialapps.b x;
    public final ObservableBoolean x1;
    public IFeatureFlags y;
    public final ObservableBoolean y1;
    public String z;

    public j(in.swiggy.android.tejas.feature.auth.b bVar, in.swiggy.android.tejas.feature.otprequest.usecase.c cVar, in.swiggy.android.tejas.feature.otprequest.usecase.d dVar, in.swiggy.android.tejas.feature.otprequest.usecase.b bVar2, in.swiggy.android.tejas.feature.otprequest.usecase.a aVar, Application application, in.swiggy.android.tejas.feature.address.v2.usecase.e eVar, in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar2, in.swiggy.android.commons.utils.a aVar3) {
        application.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f60987d = bVar;
        this.f60988e = cVar;
        this.f60989f = dVar;
        this.f60990g = bVar2;
        this.f60991h = aVar;
        this.f60992i = application;
        this.f60993j = eVar;
        this.f60994k = aVar2;
        this.f60995l = aVar3;
        Boolean bool = Boolean.FALSE;
        this.E = new ObservableField(bool);
        this.F = new ObservableField("");
        this.G = new ObservableField("");
        this.H = new ObservableField("");
        this.I = new ObservableField("");
        this.J = new ObservableField("");
        this.K = new ObservableField("");
        this.L = new ObservableField("");
        this.M = new ObservableField();
        this.N = new ObservableField();
        this.O = new in.swiggy.android.commons.validation.d();
        this.P = new ObservableField("");
        this.Q = new ObservableField("");
        this.R = new ObservableField(bool);
        this.S = new ObservableField(1);
        this.V = true;
        this.W = 4;
        this.X = new io.reactivex.disposables.a();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.Z = mutableLiveData;
        this.c0 = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.p0 = mutableLiveData2;
        this.A0 = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.C0 = mutableLiveData3;
        this.c1 = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.e1 = mutableLiveData4;
        this.g1 = mutableLiveData4;
        this.p1 = new ObservableBoolean(false);
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableBoolean(false);
        this.X1 = new ObservableBoolean(false);
        this.Y1 = new ObservableBoolean(false);
        this.Z1 = new ObservableBoolean(false);
        this.a2 = new ObservableBoolean(false);
        this.b2 = new ObservableBoolean(false);
        this.c2 = new ObservableBoolean(false);
        this.d2 = new ObservableBoolean(false);
        this.f2 = new ObservableBoolean(false);
        this.g2 = new ObservableBoolean(false);
        this.h2 = new ObservableBoolean(false);
        this.n2 = t.p(bool);
        this.o2 = t.p(bool);
        this.p2 = t.p("");
        this.q2 = t.p(bool);
        this.r2 = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 1));
        this.s2 = new ObservableBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r4, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object R3(j jVar, ContinuationImpl continuationImpl) {
        OTPFragmentViewModel$fetchCallVerificationStatus$1 oTPFragmentViewModel$fetchCallVerificationStatus$1;
        jVar.getClass();
        if (continuationImpl instanceof OTPFragmentViewModel$fetchCallVerificationStatus$1) {
            oTPFragmentViewModel$fetchCallVerificationStatus$1 = (OTPFragmentViewModel$fetchCallVerificationStatus$1) continuationImpl;
            int i2 = oTPFragmentViewModel$fetchCallVerificationStatus$1.f60935c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oTPFragmentViewModel$fetchCallVerificationStatus$1.f60935c = i2 - Integer.MIN_VALUE;
            } else {
                oTPFragmentViewModel$fetchCallVerificationStatus$1 = new OTPFragmentViewModel$fetchCallVerificationStatus$1(jVar, continuationImpl);
            }
        } else {
            oTPFragmentViewModel$fetchCallVerificationStatus$1 = new OTPFragmentViewModel$fetchCallVerificationStatus$1(jVar, continuationImpl);
        }
        Object objT = oTPFragmentViewModel$fetchCallVerificationStatus$1.f60934a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = oTPFragmentViewModel$fetchCallVerificationStatus$1.f60935c;
        if (i3 == 0) {
            kotlin.l.b(objT);
            kotlinx.coroutines.flow.g gVarB = jVar.f60991h.b(null);
            oTPFragmentViewModel$fetchCallVerificationStatus$1.f60935c = 1;
            objT = kotlinx.coroutines.flow.i.t(gVarB, oTPFragmentViewModel$fetchCallVerificationStatus$1);
            if (objT != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(objT);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objT);
        }
        return Unit.f87273a;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objT;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
            jVar.U3();
            u1 u1Var = jVar.T1;
            if (u1Var != null) {
                u1Var.e(null);
            }
            if (aVar.getData() != null) {
                jVar.o4(aVar);
            } else {
                jVar.l4(aVar.getStatusMessage(), jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_whatsapp_failed), "call", "verify", aVar.getStatusCode());
                jVar.r4(jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed), true);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (gVar.a() instanceof r) {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = m.f88127a;
                OTPFragmentViewModel$fetchCallVerificationStatus$2 oTPFragmentViewModel$fetchCallVerificationStatus$2 = new OTPFragmentViewModel$fetchCallVerificationStatus$2(jVar, gVar, null);
                oTPFragmentViewModel$fetchCallVerificationStatus$1.f60935c = 2;
            }
        }
        return Unit.f87273a;
    }

    public static final void S3(in.swiggy.android.nux.loginsignup.ui.otp.f fVar, in.swiggy.android.tejas.commons.api.models.b bVar) {
        String string;
        Integer statusCode = bVar != null ? bVar.getStatusCode() : null;
        String statusMessage = bVar != null ? bVar.getStatusMessage() : null;
        boolean z = true;
        if (statusCode != null && statusCode.intValue() == 1) {
            string = fVar.d4().getString(in.swiggy.android.nux_kit.c.call_not_placed_try_later);
        } else if (statusCode != null && statusCode.intValue() == 9) {
            fVar.f2.f(true);
            string = fVar.d4().getString(in.swiggy.android.nux_kit.c.verification_limit_exceeded_try_later);
            z = false;
        } else if (statusCode != null && statusCode.intValue() == 400) {
            string = fVar.d4().getString(in.swiggy.android.nux_kit.c.invalid_mobile_number);
        } else {
            string = fVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed);
            fVar.W3();
        }
        String str = string;
        fVar.r4(statusMessage == null ? str : statusMessage, z);
        fVar.l4(statusMessage, str, "call", "send", statusCode);
    }

    public static final void T3(j jVar, in.swiggy.android.tejas.commons.api.models.b bVar, String str) {
        int i2;
        Integer statusCode = bVar != null ? bVar.getStatusCode() : null;
        String statusMessage = bVar != null ? bVar.getStatusMessage() : null;
        boolean z = true;
        if (statusCode != null && statusCode.intValue() == 9) {
            jVar.f2.f(true);
            z = false;
        } else if (statusCode == null || statusCode.intValue() != 400) {
            jVar.W3();
        }
        k kVarD4 = jVar.d4();
        if (statusCode != null && statusCode.intValue() == 9) {
            i2 = in.swiggy.android.nux_kit.c.verification_limit_exceeded_try_later;
        } else {
            i2 = (statusCode != null && statusCode.intValue() == 400) ? in.swiggy.android.nux_kit.c.invalid_mobile_number : in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later;
        }
        String string = kVarD4.getString(i2);
        jVar.r4(statusMessage == null ? string : statusMessage, z);
        jVar.l4(statusMessage, string, str, "send", statusCode);
    }

    public static void q4(j jVar, String str) {
        ObservableField observableField = jVar.P;
        ObservableField observableField2 = jVar.Q;
        ObservableBoolean observableBoolean = jVar.b2;
        str.getClass();
        jVar.g2.f(true);
        jVar.C0.setValue(new in.swiggy.android.composer.feature.onboarding.compose.data.c(str));
        jVar.G4(false);
        jVar.E.f(Boolean.FALSE);
        jVar.F4(true);
        if (!observableBoolean.b) {
            jVar.I4();
        }
        jVar.W3();
        observableField2.f("");
        observableField.f(jVar.i2 ? "" : jVar.d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
        ObservableField observableField3 = jVar.H;
        boolean z = observableBoolean.b;
        observableField3.f(str);
        jVar.I.f(x.t(o6.o(str), jVar.d4().getString(in.swiggy.android.nux_kit.c.otp_smallcase), jVar.d4().getString(in.swiggy.android.nux_kit.c.otp_content_description), false));
        ((w2) jVar.n2).setValue(Boolean.TRUE);
    }

    public final void A4(String str) {
        ((w2) this.p2).setValue(str);
    }

    public final void B4(String str) {
        this.z = str;
    }

    public final void C4(boolean z) {
        this.g2.f(z);
        this.C1.f(z);
        if (Boolean.valueOf(z).equals(Boolean.TRUE)) {
            u4();
        }
    }

    public final void D4(String str) {
        this.A = str;
    }

    public final void E4(String str) {
        this.B = str;
    }

    public final void F4(boolean z) {
        this.g2.f(z);
        this.A1.f(z);
        if (Boolean.valueOf(z).equals(Boolean.TRUE)) {
            u4();
        }
    }

    public final void G4(boolean z) {
        ((w2) this.q2).setValue(Boolean.valueOf(z));
    }

    public abstract void H4(String str);

    public final void I4() {
        boolean z = this.U1;
        ObservableBoolean observableBoolean = this.X1;
        observableBoolean.f(z);
        boolean z2 = this.V1;
        ObservableBoolean observableBoolean2 = this.Y1;
        observableBoolean2.f(z2);
        boolean z3 = this.W1;
        ObservableBoolean observableBoolean3 = this.Z1;
        observableBoolean3.f(z3);
        this.b2.f(observableBoolean.b || observableBoolean2.b || observableBoolean3.b);
        this.e1.postValue(Boolean.FALSE);
        u4();
    }

    public final void J4(String str) {
        this.Z.setValue(new in.swiggy.android.commons.utils.l(new b0(str)));
    }

    public final void K4(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.p0.setValue(in.swiggy.android.dls.compose.superbutton.d.f44487a);
        V3();
        this.S.f(1);
        h hVar = new h(this, str, str2, 25000L);
        this.T = hVar;
        hVar.start();
    }

    public final void U3() {
        h hVar = this.T;
        if (hVar != null) {
            hVar.cancel();
        }
        this.Q.f("");
        this.P.f("");
        W3();
    }

    public final void V3() {
        this.p1.f(false);
        this.x1.f(false);
        this.y1.f(false);
    }

    public final void W3() {
        this.p0.postValue(in.swiggy.android.dls.compose.superbutton.e.f44492a);
        if (this.X1.b) {
            this.p1.f(true);
            n4("impression-resend-sms");
        }
        if (this.Z1.b) {
            this.x1.f(true);
            n4("impression-verify-via-call");
        }
        if (this.Y1.b) {
            this.y1.f(true);
            n4("impression-verify-via-whatsapp");
        }
    }

    public final void X3(String str) {
        in.swiggy.android.analytics.newrelic.b bVar = this.s;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        if (bVar != null) {
            bVar.g("otp-verify-nux");
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c Y3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.p;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final MutableLiveData Z3() {
        return this.c0;
    }

    public final in.swiggy.android.analytics.interfaces.a a4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a b4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final String c4() {
        return (String) ((w2) this.p2).getValue();
    }

    public final k d4() {
        k kVar = this.f60996m;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final float e4(int i2) {
        return in.swiggy.android.utils.k.o(((i2 - (in.swiggy.android.utils.k.d(12.0f, Y3()) * 5.0f)) - in.swiggy.android.utils.k.d(32.0f, Y3())) / 6.0f, Y3());
    }

    public final MutableLiveData f4() {
        return this.g1;
    }

    public final void g4(String str, String str2, String str3, Integer num) {
        str.getClass();
        l4(str2, str, str3, "send", num);
        q4(this, str);
        W3();
        w.h("j", str2);
    }

    public final void h4() {
        this.s2.f(false);
    }

    public final boolean i4() {
        return ((Boolean) ((w2) this.o2).getValue()).booleanValue();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        String string;
        String str;
        this.p0.setValue(in.swiggy.android.dls.compose.superbutton.d.f44487a);
        SharedPreferences sharedPreferences = this.n;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string2 = sharedPreferences.getString("android_reverification_options_list", "[\"otp_via_sms\",\"verify_via_call\"]");
        if (string2 == null) {
            string2 = APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        ArrayList arrayListY = com.facebook.internal.x.Y(string2);
        this.m2 = arrayListY;
        this.U1 = arrayListY.contains("otp_via_sms");
        ArrayList arrayList = this.m2;
        if (arrayList == null) {
            Intrinsics.l("verificationOptionsList");
            throw null;
        }
        this.V1 = arrayList.contains("whatsapp");
        ArrayList arrayList2 = this.m2;
        if (arrayList2 == null) {
            Intrinsics.l("verificationOptionsList");
            throw null;
        }
        boolean zContains = arrayList2.contains("verify_via_call");
        this.W1 = zContains;
        this.a2.f(this.U1 || this.V1 || zContains);
        this.O.c(new in.swiggy.android.commons.validation.b(d4().getString(in.swiggy.android.nux_kit.c.enter_otp)));
        if (this.z != null) {
            k kVarD4 = d4();
            int i2 = in.swiggy.android.nux_kit.c.verify_otp_header_content_description;
            String str2 = this.z;
            if (str2 != null) {
                String strT = x.t(str2, "", " ", false);
                int length = strT.length() - 1;
                int i3 = 0;
                boolean z = false;
                while (i3 <= length) {
                    boolean z2 = Intrinsics.f(strT.charAt(!z ? i3 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i3++;
                    } else {
                        z = true;
                    }
                }
                string = strT.subSequence(i3, length + 1).toString();
            } else {
                string = null;
            }
            this.F.f(kVarD4.d(i2, string));
            this.G.f(this.z);
            String strM = defpackage.w.m(d4().getString(in.swiggy.android.nux_kit.c.didnt_receive_it), " ", d4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text));
            String string3 = d4().getString(in.swiggy.android.nux_kit.c.retry_via_text);
            if (this.i2) {
                strM = d4().getString(in.swiggy.android.nux_kit.c.get_verification_code_again_in_timer);
                str = "";
            } else {
                str = string3;
            }
            String str3 = strM;
            if (this.i2 || !this.C) {
                String str4 = str;
                this.Z.setValue(new in.swiggy.android.commons.utils.l(new a0(new OTPFragmentViewModel$sendOtp$1(0, this, j.class, "smsRetrieverRegistrationSuccessAction", "smsRetrieverRegistrationSuccessAction()V", 0), new OTPFragmentViewModel$sendOtp$2(0, this, j.class, "smsRetrieverRegistrationFailureAction", "smsRetrieverRegistrationFailureAction()V", 0))));
                Bundle bundle = this.f57508a;
                if (!(bundle != null ? bundle.getBoolean("skipSmsTrigger", false) : false)) {
                    w4(str3, str4);
                } else if (this.i2) {
                    K4(str3, str4);
                } else {
                    K4(defpackage.w.m(d4().getString(in.swiggy.android.nux_kit.c.otp_has_been_sent_by_sms), " \n", d4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text)), d4().getString(in.swiggy.android.nux_kit.c.otp_has_been_sent_by_sms) + " \n" + d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
                }
            } else {
                String str5 = this.z;
                if (str5 != null) {
                    n.w(ViewModelKt.getViewModelScope(this), null, null, new OTPFragmentViewModel$sendWhatsappOtp$1$1(this, str5, str3, str, null), 3);
                }
            }
        } else {
            J4(d4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
        }
        i iVar = new i(this, 0);
        ObservableField observableField = this.M;
        observableField.z(iVar);
        this.R.z(new i(this, 1));
        observableField.f(d4().getString(in.swiggy.android.nux_kit.c.continue_btn));
        this.L.z(new i(this, 2));
        io.reactivex.disposables.b bVarL = ((in.swiggy.android.repositories.saveablecontexts.f) b4()).P.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.menupage.provider.c(new g(this, 2), 24), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(19), 25));
        io.reactivex.disposables.a aVar = this.X;
        aVar.b(bVarL);
        io.reactivex.processors.c cVar = this.v;
        if (cVar != null) {
            aVar.b(cVar.k(new in.swiggy.android.menupage.provider.c(new g(this, 0), 23)));
        } else {
            Intrinsics.l("limitErrorProcessor");
            throw null;
        }
    }

    public final boolean j4() {
        return ((Boolean) ((w2) this.n2).getValue()).booleanValue();
    }

    public final void k4() {
        m0 m0Var = this.j2;
        if (m0Var != null) {
            String str = m0Var.mCustomerId;
            MutableLiveData mutableLiveData = this.Z;
            if (str == null || StringsKt.T(str)) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.t(this.z)));
            } else {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.n(false, false, false, false, true)));
            }
        }
    }

    public final void l4(String str, String str2, String str3, String str4, Integer num) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("error-code", num != null ? String.valueOf(num.intValue()) : "");
        jSONObject.putOpt("backend-error", str);
        jSONObject.putOpt("user-error", str2);
        jSONObject.putOpt(AppsFlyerProperties.CHANNEL, str3);
        jSONObject.putOpt("end-point", str4);
        a4().a(a4().q("otp-verify", "impression-error-msg", "-", "-", com.facebook.internal.x.W(jSONObject)));
    }

    public final void m4(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = a4().t("otp-verify", str, "-", 9999);
        cVarT.getClass();
        a4().d(cVarT);
    }

    public final void n4(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = a4().t("otp-verify", str, "-", 9999);
        cVarT.getClass();
        a4().a(cVarT);
    }

    public final void o4(in.swiggy.android.tejas.commons.api.models.a aVar) {
        this.g2.f(true);
        this.C0.postValue(new in.swiggy.android.composer.feature.onboarding.compose.data.e(d4().getString(in.swiggy.android.nux_kit.c.verification_successful)));
        G4(false);
        if (this.i2) {
            a4().a(a4().f(9999, "otp-verify", "impression_otp_verification_successfull", "-", JSONObjectInstrumentation.toString(com.appsflyer.internal.k.p("OnboardingFlowType", "ExpressOnboarding"))));
        }
        this.j2 = (m0) aVar.getData();
        g gVar = new g(this, 3);
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(25, aVar, this);
        m0 m0Var = (m0) aVar.getData();
        String str = m0Var != null ? m0Var.mCustomerId : null;
        if (str != null) {
            in.swiggy.android.nux.feature.address.a.a(new androidx.work.impl.model.t(new coil.compose.h(this.f60993j.b(str), 20), 8), eVar, gVar);
        } else {
            eVar.invoke();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.disposables.a aVar = this.X;
        if (!com.facebook.appevents.j.C(aVar != null ? Boolean.valueOf(aVar.b) : null) || aVar == null) {
            return;
        }
        aVar.dispose();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        U3();
        u1 u1Var = this.T1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        LambdaSubscriber lambdaSubscriber = this.Y;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }

    public void p4() {
        this.p0.setValue(in.swiggy.android.dls.compose.superbutton.d.f44487a);
        this.e2 = true;
        v4();
        m4("click-verify-via-call");
        V3();
        String str = this.z;
        if (str != null) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new OTPFragmentViewModel$initiateCallVerification$1$1((in.swiggy.android.nux.loginsignup.ui.otp.f) this, str, null), 3);
        }
    }

    public final void r4(String str, boolean z) {
        str.getClass();
        this.E.f(Boolean.FALSE);
        C4(true);
        ObservableBoolean observableBoolean = this.b2;
        ObservableField observableField = this.P;
        ObservableField observableField2 = this.Q;
        if (z) {
            if (!observableBoolean.b) {
                I4();
            }
            W3();
            observableField2.f("");
            observableField.f(this.i2 ? "" : d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
        } else {
            this.p0.setValue(in.swiggy.android.dls.compose.superbutton.d.f44487a);
            this.X1.f(false);
            this.Z1.f(false);
            this.Y1.f(false);
            observableBoolean.f(false);
            observableField2.f("");
            observableField.f("");
        }
        this.C0.setValue(new in.swiggy.android.composer.feature.onboarding.compose.data.c(str));
        G4(false);
        this.J.f(str);
        this.K.f(str);
        if (StringsKt.T(c4())) {
            return;
        }
        ((w2) this.n2).setValue(Boolean.TRUE);
    }

    public final void s4() {
        String strM;
        String strM2;
        this.e2 = true;
        v4();
        m4("click-verify-via-whatsapp");
        V3();
        OTPFragmentViewModel$Loader.WhatsApp.getClass();
        this.s2.f(true);
        if (this.i2) {
            strM = d4().getString(in.swiggy.android.nux_kit.c.get_verification_code_again_in_timer);
            strM2 = "";
        } else {
            strM = defpackage.w.m(d4().getString(in.swiggy.android.nux_kit.c.otp_sent_via_whatsapp), " \n", d4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text));
            strM2 = defpackage.w.m(d4().getString(in.swiggy.android.nux_kit.c.otp_sent_via_whatsapp), " \n", d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
        }
        String str = strM;
        String str2 = strM2;
        String str3 = this.z;
        if (str3 != null) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new OTPFragmentViewModel$sendWhatsappOtp$1$1(this, str3, str, str2, null), 3);
        }
    }

    public final void t4(String str) {
        j jVar;
        SharedPreferences sharedPreferences = this.n;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        com.facebook.appevents.internal.e.P(sharedPreferences, "IS_OTP_AUTO_READ", Boolean.valueOf(str.equals("Sms-automatic")));
        String strC4 = c4();
        if (strC4 == null) {
            return;
        }
        A4(strC4);
        this.E.f(Boolean.FALSE);
        if (this.O.b(strC4)) {
            in.swiggy.android.analytics.newrelic.b bVar = this.s;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar.f("otp-verify-nux");
            Context applicationContext = this.f60992i.getApplicationContext();
            applicationContext.getClass();
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.f60995l).a();
            g gVar = new g(this, 1);
            IFeatureFlags iFeatureFlags = this.y;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlag");
                throw null;
            }
            CloningSignals cloningSignalsW = h0.w(applicationContext, appTypeA, gVar, com.bumptech.glide.e.y(iFeatureFlags));
            u1 u1Var = this.l2;
            if (u1Var == null || !u1Var.a()) {
                jVar = this;
                jVar.l2 = n.w(ViewModelKt.getViewModelScope(this), null, null, new OTPFragmentViewModel$doSignIn$1(jVar, cloningSignalsW, strC4, str, null), 3);
            } else {
                jVar = this;
            }
        } else {
            jVar = this;
            jVar.J4("OTP cannot be left blank");
        }
        jVar.U3();
        in.swiggy.android.analytics.gtm.c cVarT = jVar.a4().t("otp-verify", "click-verify-otp", "-", 9999);
        cVarT.getClass();
        jVar.a4().d(cVarT);
    }

    public final void u4() {
        ((w2) this.o2).setValue(Boolean.FALSE);
        this.d2.f(false);
        this.c2.f(false);
    }

    public final void v4() {
        ((w2) this.n2).setValue(Boolean.FALSE);
        A4("");
        F4(false);
        C4(false);
        this.g2.f(false);
    }

    public final void w4(String str, String str2) {
        String str3 = this.z;
        if (str3 != null) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new OTPFragmentViewModel$sendSmsOtp$1$1(this, str3, str, str2, null), 3);
        }
    }

    public final void x4(boolean z) {
        this.D = z;
    }

    public final void y4(boolean z) {
        this.k2 = z;
    }

    public final void z4(boolean z) {
        this.C = z;
    }
}
