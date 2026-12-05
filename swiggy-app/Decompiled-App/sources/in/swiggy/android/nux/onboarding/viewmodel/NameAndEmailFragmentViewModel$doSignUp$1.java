package in.swiggy.android.nux.onboarding.viewmodel;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import androidx.work.impl.model.t;
import androidx.work.impl.model.z;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.nux.onboarding.b0;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.oldapi.network.requests.w;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.NameAndEmailFragmentViewModel$doSignUp$1", f = "NameAndEmailFragmentViewModel.kt", l = {536}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NameAndEmailFragmentViewModel$doSignUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60920a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CloningSignals f60921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f60922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NameAndEmailFragmentViewModel$doSignUp$1(f fVar, CloningSignals cloningSignals, w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f60921c = cloningSignals;
        this.f60922d = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NameAndEmailFragmentViewModel$doSignUp$1(this.b, this.f60921c, this.f60922d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NameAndEmailFragmentViewModel$doSignUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objT;
        String statusMessage;
        f fVar = this.b;
        ObservableField observableField = fVar.L;
        ObservableBoolean observableBoolean = fVar.O;
        MutableLiveData mutableLiveData = fVar.U;
        ObservableBoolean observableBoolean2 = fVar.Y;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60920a;
        w wVar = this.f60922d;
        if (i2 == 0) {
            l.b(obj);
            observableBoolean2.f(true);
            in.swiggy.android.tejas.feature.signup.a aVar = fVar.f60973d;
            ((in.swiggy.android.commons.utils.contextservice.b) fVar.T3()).u();
            String upperCase = Build.MANUFACTURER.toUpperCase();
            upperCase.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) fVar.T3()).u();
            String strS = z.s();
            strS.getClass();
            kotlinx.coroutines.flow.g gVarB = aVar.b(new in.swiggy.android.tejas.feature.signup.models.b(this.f60921c, wVar, upperCase, strS));
            this.f60920a = 1;
            objT = kotlinx.coroutines.flow.i.t(gVarB, this);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objT = obj;
        }
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objT;
        boolean z = false;
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
            observableBoolean2.f(false);
            Integer statusCode = aVar2.getStatusCode();
            in.swiggy.android.nux.onboarding.f fVar3 = in.swiggy.android.nux.onboarding.f.f60878a;
            if (statusCode != null && statusCode.intValue() == 0) {
                mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(fVar3));
                m0 m0Var = (m0) aVar2.getData();
                if (m0Var != null) {
                    b bVar = new b(fVar, 1);
                    in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(24, fVar, aVar2);
                    in.swiggy.android.tejas.feature.address.v2.usecase.e eVar2 = fVar.f60975f;
                    String str = m0Var.mCustomerId;
                    str.getClass();
                    in.swiggy.android.nux.feature.address.a.a(new t(new coil.compose.h(eVar2.b(str), 19), 7), eVar, bVar);
                }
                in.swiggy.android.analytics.impl.a aVar3 = fVar.f60979j;
                if (aVar3 == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar3.x();
                SharedPreferences sharedPreferences = fVar.n;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                sharedPreferences.edit().putBoolean("show_onboarding_for_signup_session", true).apply();
                a0 a0Var = fVar.o;
                if (a0Var == null) {
                    Intrinsics.l("signUpNewRelicEventLogger");
                    throw null;
                }
                String str2 = fVar.y ? CTAData.TYPE_REFERRAL : "nux";
                String str3 = wVar.mEmail;
                a0Var.T(str2, !StringsKt.T(str3 != null ? str3 : ""));
            } else if (statusCode == null || statusCode.intValue() != 1) {
                mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(fVar3));
                String statusMessage2 = aVar2.getStatusMessage();
                if (statusMessage2 != null) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new b0(statusMessage2)));
                }
            }
        } else {
            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            observableBoolean2.f(false);
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar2;
            Object objD = gVar.d();
            in.swiggy.android.tejas.commons.api.models.b bVar2 = objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null;
            Integer statusCode2 = bVar2 != null ? bVar2.getStatusCode() : null;
            Object objD2 = gVar.d();
            in.swiggy.android.tejas.commons.api.models.b bVar3 = objD2 instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD2 : null;
            String statusMessage3 = bVar3 != null ? bVar3.getStatusMessage() : null;
            if (statusCode2 == null && (statusMessage3 == null || statusMessage3.length() == 0)) {
                z = true;
            }
            if (statusCode2 != null && x.U(new Integer[]{new Integer(10), new Integer(11), new Integer(12)}).contains(statusCode2)) {
                int iIntValue = statusCode2.intValue();
                in.swiggy.android.repositories.interfaces.a aVar4 = fVar.f60981l;
                if (aVar4 == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).p0(iIntValue);
                if (fVar.I == NameAndEmailFragmentViewModel$Step.ONLY_EMAIL) {
                    fVar.I = NameAndEmailFragmentViewModel$Step.ONLY_NAME;
                    fVar.d4();
                }
            } else if (!z || ((in.swiggy.android.commons.utils.contextservice.b) fVar.T3()).J()) {
                Object objD3 = gVar.d();
                in.swiggy.android.tejas.commons.api.models.a aVar5 = objD3 instanceof in.swiggy.android.tejas.commons.api.models.a ? (in.swiggy.android.tejas.commons.api.models.a) objD3 : null;
                if (aVar5 != null && (statusMessage = aVar5.getStatusMessage()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("error-code", statusCode2 != null ? String.valueOf(statusCode2.intValue()) : "");
                    jSONObject.putOpt("backend-error", statusMessage);
                    jSONObject.putOpt("user-error", statusMessage);
                    String strW = com.facebook.internal.x.W(jSONObject);
                    in.swiggy.android.analytics.interfaces.a aVarV3 = fVar.V3();
                    in.swiggy.android.repositories.interfaces.b bVar4 = fVar.f60982m;
                    if (bVar4 == null) {
                        Intrinsics.l("xpExperimentContext");
                        throw null;
                    }
                    fVar.V3().a(aVarV3.f(9999, com.facebook.appevents.internal.e.W(bVar4) ? "signup-name" : "signup", "impression-sign-up-error", "-", strW));
                    fVar.N.f(true);
                    observableBoolean.f(true);
                    observableField.f(statusMessage);
                    fVar.K.f(statusMessage);
                }
            } else {
                observableBoolean.f(true);
                observableField.f(fVar.W3().getString(in.swiggy.android.nux_kit.c.network_not_available_message));
            }
        }
        fVar.H.f(Boolean.FALSE);
        return Unit.f87273a;
    }
}
