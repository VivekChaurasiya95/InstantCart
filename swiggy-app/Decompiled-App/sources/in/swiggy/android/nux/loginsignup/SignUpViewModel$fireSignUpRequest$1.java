package in.swiggy.android.nux.loginsignup;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.SignUpViewModel$fireSignUpRequest$1", f = "SignUpViewModel.kt", l = {567}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SignUpViewModel$fireSignUpRequest$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60640a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.requests.w f60641c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpViewModel$fireSignUpRequest$1(e0 e0Var, in.swiggy.android.tejas.oldapi.network.requests.w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f60641c = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SignUpViewModel$fireSignUpRequest$1(this.b, this.f60641c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SignUpViewModel$fireSignUpRequest$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String statusMessage;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60640a;
        e0 e0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.feature.signup.a aVar = e0Var.R;
            if (aVar == null) {
                Intrinsics.l("signUpUseCaseV3");
                throw null;
            }
            Application application = e0Var.Q;
            if (application == null) {
                Intrinsics.l("application");
                throw null;
            }
            Context applicationContext = application.getApplicationContext();
            applicationContext.getClass();
            CloningSignals cloningSignalsW = in.swiggy.android.dish.dishviewmodels.h0.w(applicationContext, ((in.swiggy.android.dependencyconfig.d) e0Var.K).a(), new in.swiggy.android.nux.login.b(e0Var, 2), com.bumptech.glide.e.y(e0Var.H));
            ((in.swiggy.android.commons.utils.contextservice.b) e0Var.V3()).u();
            String upperCase = Build.MANUFACTURER.toUpperCase();
            upperCase.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) e0Var.V3()).u();
            String strS = androidx.work.impl.model.z.s();
            strS.getClass();
            kotlinx.coroutines.flow.g gVarB = aVar.b(new in.swiggy.android.tejas.feature.signup.models.b(cloningSignalsW, this.f60641c, upperCase, strS));
            this.f60640a = 1;
            obj = kotlinx.coroutines.flow.i.t(gVarB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
            LoginSignupServices loginSignupServices = e0Var.I;
            e0Var.c1.f(false);
            Integer statusCode = aVar2.getStatusCode();
            if (statusCode != null && statusCode.intValue() == 0) {
                loginSignupServices.getClass();
                String str = e0Var.M;
                if (str != null) {
                    e0Var.q4(aVar2, str);
                }
                e0Var.c4().x();
                in.swiggy.android.nux.databinding.a0 a0Var = e0Var.L;
                String str2 = e0Var.O;
                if (str2 == null) {
                    str2 = "";
                }
                a0Var.T("login_bottom_sheet", !StringsKt.T(str2));
            } else if (statusCode == null || statusCode.intValue() != 1) {
                loginSignupServices.getClass();
                String statusMessage2 = aVar2.getStatusMessage();
                if (statusMessage2 != null) {
                    loginSignupServices.S(0, statusMessage2);
                }
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            Object objD = ((in.swiggy.android.tejas.g) fVar).d();
            LoginSignupServices loginSignupServices2 = e0Var.I;
            e0Var.c1.f(false);
            in.swiggy.android.tejas.commons.api.models.b bVar = objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null;
            Integer statusCode2 = bVar != null ? bVar.getStatusCode() : null;
            if (statusCode2 == null || !kotlin.collections.x.U(new Integer[]{10, 11, 12}).contains(statusCode2)) {
                in.swiggy.android.tejas.commons.api.models.a aVar3 = objD instanceof in.swiggy.android.tejas.commons.api.models.a ? (in.swiggy.android.tejas.commons.api.models.a) objD : null;
                if (aVar3 != null && (statusMessage = aVar3.getStatusMessage()) != null) {
                    loginSignupServices2.S(0, statusMessage);
                    e0Var.w4(e0.t4(statusCode2, statusMessage));
                }
            } else {
                ((in.swiggy.android.repositories.saveablecontexts.f) e0Var.d4()).p0(statusCode2.intValue());
                loginSignupServices2.P();
            }
        }
        return Unit.f87273a;
    }
}
