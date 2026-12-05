package in.swiggy.android.nux.viewmodels.loginsignup;

import android.os.Build;
import androidx.work.impl.model.p;
import androidx.work.impl.model.z;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$doSignIn$1", f = "ForgotPasswordOTPViewModel.kt", l = {746}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$doSignIn$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61021a;
    public final /* synthetic */ CloningSignals b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f61022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f61024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f61025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$doSignIn$1(CloningSignals cloningSignals, String str, String str2, n nVar, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cloningSignals;
        this.f61022c = str;
        this.f61023d = str2;
        this.f61024e = nVar;
        this.f61025f = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForgotPasswordOTPViewModel$doSignIn$1(this.b, this.f61022c, this.f61023d, this.f61024e, this.f61025f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$doSignIn$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.g gVarB;
        String statusMessage;
        String str;
        n nVar = this.f61024e;
        LoginSignupServices loginSignupServices = nVar.I;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61021a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ((in.swiggy.android.commons.utils.contextservice.b) nVar.V3()).u();
            String upperCase = Build.MANUFACTURER.toUpperCase();
            upperCase.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) nVar.V3()).u();
            String strS = z.s();
            strS.getClass();
            in.swiggy.android.tejas.feature.auth.models.b bVar = new in.swiggy.android.tejas.feature.auth.models.b(this.b, this.f61022c, this.f61023d, upperCase, strS);
            if (nVar.y4()) {
                in.swiggy.android.tejas.feature.auth.b bVar2 = nVar.c0;
                if (bVar2 == null) {
                    Intrinsics.l("otpVerifyUseCaseV3");
                    throw null;
                }
                gVarB = bVar2.b(bVar);
            } else {
                gVarB = nVar.K.b(bVar);
            }
            this.f61021a = 1;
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
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
            Integer statusCode = aVar.getStatusCode();
            String str2 = this.f61025f;
            if (statusCode != null && statusCode.intValue() == 0) {
                nVar.v4(str2, "success");
                m0 m0Var = (m0) aVar.getData();
                if (m0Var != null) {
                    String str3 = nVar.P;
                    if (Intrinsics.e(str3, "onlyOTPVerify")) {
                        if (nVar.y4() && ((str = m0Var.mCustomerId) == null || StringsKt.T(str))) {
                            nVar.p4();
                            loginSignupServices.O(nVar.R ? nVar.w4() : nVar.O, "", "", false);
                        } else {
                            nVar.M.getClass();
                            String str4 = m0Var.mCustomerId;
                            str4.getClass();
                            nVar.x4(str4, new in.swiggy.android.feature.collection.compose.b(26, nVar, aVar, m0Var));
                        }
                    } else if (Intrinsics.e(str3, "signup")) {
                        String str5 = nVar.O;
                        if (str5 != null) {
                            nVar.q4(aVar, str5);
                        }
                        nVar.c4().x();
                    } else {
                        String str6 = m0Var.mCustomerId;
                        str6.getClass();
                        nVar.x4(str6, new e(nVar, aVar, i3));
                    }
                }
            } else if (statusCode != null && statusCode.intValue() == 1) {
                String statusMessage2 = aVar.getStatusMessage();
                if (statusMessage2 != null) {
                    nVar.C4(statusMessage2, true);
                    nVar.v4(str2, "failure-1");
                }
            } else {
                nVar.S.f(false);
                loginSignupServices.T(aVar.getStatusMessage());
                nVar.v4(str2, "failure-" + aVar.getStatusMessage());
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            Object objD = gVar.d();
            in.swiggy.android.tejas.commons.api.models.b bVar3 = objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null;
            Integer statusCode2 = bVar3 != null ? bVar3.getStatusCode() : null;
            if (statusCode2 == null || !x.U(new Integer[]{new Integer(10), new Integer(11), new Integer(12)}).contains(statusCode2)) {
                Object objD2 = gVar.d();
                in.swiggy.android.tejas.commons.api.models.a aVar2 = objD2 instanceof in.swiggy.android.tejas.commons.api.models.a ? (in.swiggy.android.tejas.commons.api.models.a) objD2 : null;
                if (aVar2 != null && (statusMessage = aVar2.getStatusMessage()) != null) {
                    nVar.C4(statusMessage, true);
                }
            } else {
                ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).p0(statusCode2.intValue());
                loginSignupServices.P();
            }
        }
        return Unit.f87273a;
    }
}
