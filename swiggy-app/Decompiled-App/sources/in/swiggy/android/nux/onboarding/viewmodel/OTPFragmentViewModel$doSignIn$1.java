package in.swiggy.android.nux.onboarding.viewmodel;

import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import androidx.work.impl.model.z;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.nux.onboarding.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$doSignIn$1", f = "OTPFragmentViewModel.kt", l = {568}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$doSignIn$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60930a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CloningSignals f60931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$doSignIn$1(j jVar, CloningSignals cloningSignals, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f60931c = cloningSignals;
        this.f60932d = str;
        this.f60933e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$doSignIn$1(this.b, this.f60931c, this.f60932d, this.f60933e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$doSignIn$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String statusMessage;
        j jVar = this.b;
        MutableLiveData mutableLiveData = jVar.Z;
        MutableLiveData mutableLiveData2 = jVar.C0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60930a;
        if (i2 == 0) {
            l.b(obj);
            OTPFragmentViewModel$Loader.OtpVerify.getClass();
            jVar.s2.f(true);
            jVar.g2.f(true);
            mutableLiveData2.setValue(new in.swiggy.android.composer.feature.onboarding.compose.data.d(jVar.d4().getString(in.swiggy.android.nux_kit.c.verifying_otp)));
            jVar.G4(true);
            in.swiggy.android.tejas.feature.auth.b bVar = jVar.f60987d;
            boolean z = jVar.e2;
            String strConcat = jVar.D ? "Whatsapp" : this.f60933e;
            if (z) {
                strConcat = strConcat.concat("-reverification");
            }
            ((in.swiggy.android.commons.utils.contextservice.b) jVar.Y3()).u();
            String upperCase = Build.MANUFACTURER.toUpperCase();
            upperCase.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) jVar.Y3()).u();
            String strS = z.s();
            strS.getClass();
            kotlinx.coroutines.flow.g gVarB = bVar.b(new in.swiggy.android.tejas.feature.auth.models.b(this.f60931c, this.f60932d, strConcat, upperCase, strS));
            this.f60930a = 1;
            obj = kotlinx.coroutines.flow.i.t(gVarB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
            jVar.h4();
            Integer statusCode = aVar.getStatusCode();
            in.swiggy.android.nux.onboarding.f fVar2 = in.swiggy.android.nux.onboarding.f.f60878a;
            if (statusCode != null && statusCode.intValue() == 0) {
                mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(fVar2));
                jVar.X3("success");
                jVar.o4(aVar);
            } else if (statusCode != null && statusCode.intValue() == 1) {
                String statusMessage2 = aVar.getStatusMessage();
                if (statusMessage2 != null) {
                    jVar.l4(statusMessage2, statusMessage2, "", "verify", aVar.getStatusCode());
                    j.q4(jVar, statusMessage2);
                    jVar.X3("failure-1");
                }
            } else {
                mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(fVar2));
                String statusMessage3 = aVar.getStatusMessage();
                if (statusMessage3 != null) {
                    jVar.J4(statusMessage3);
                    mutableLiveData2.setValue(new in.swiggy.android.composer.feature.onboarding.compose.data.c(statusMessage3));
                    jVar.G4(false);
                }
                jVar.X3("failure-" + aVar.getStatusMessage());
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            jVar.h4();
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            Object objD = gVar.d();
            in.swiggy.android.tejas.commons.api.models.b bVar2 = objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null;
            Integer statusCode2 = bVar2 != null ? bVar2.getStatusCode() : null;
            if (statusCode2 != null && x.U(new Integer[]{new Integer(10), new Integer(11), new Integer(12)}).contains(statusCode2)) {
                ((in.swiggy.android.repositories.saveablecontexts.f) jVar.b4()).p0(statusCode2.intValue());
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new n(false, false, false, false, true)));
            } else if (((in.swiggy.android.commons.utils.contextservice.b) jVar.Y3()).J()) {
                Object objD2 = gVar.d();
                in.swiggy.android.tejas.commons.api.models.a aVar2 = objD2 instanceof in.swiggy.android.tejas.commons.api.models.a ? (in.swiggy.android.tejas.commons.api.models.a) objD2 : null;
                if (aVar2 != null && (statusMessage = aVar2.getStatusMessage()) != null) {
                    jVar.l4(statusMessage, statusMessage, "", "verify", aVar2.getStatusCode());
                    j.q4(jVar, statusMessage);
                }
            } else {
                jVar.Q.f("");
                jVar.F4(true);
                jVar.H.f(jVar.d4().getString(in.swiggy.android.nux_kit.c.network_not_available_message));
                mutableLiveData2.setValue(new in.swiggy.android.composer.feature.onboarding.compose.data.c(jVar.d4().getString(in.swiggy.android.nux_kit.c.network_not_available_message)));
                jVar.G4(false);
            }
        }
        return Unit.f87273a;
    }
}
