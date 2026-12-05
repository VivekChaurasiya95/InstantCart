package in.swiggy.android.nux.viewmodels.loginsignup;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1", f = "ForgotPasswordOTPViewModel.kt", l = {1311, 1312}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61048a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1$1", f = "ForgotPasswordOTPViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f61049a;
        public final /* synthetic */ Response b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(n nVar, Response response, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f61049a = nVar;
            this.b = response;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f61049a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            n nVar = this.f61049a;
            nVar.getClass();
            Response response = this.b;
            if (response.isSuccessful()) {
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                Integer statusCode = aVar != null ? aVar.getStatusCode() : null;
                if (statusCode != null && statusCode.intValue() == 0) {
                    m0 m0Var = (m0) aVar.getData();
                    if (m0Var != null) {
                        u1 u1Var = nVar.p2;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        nVar.g2 = true;
                        nVar.s4();
                        int i2 = 0;
                        if (nVar.y4() && ((str = m0Var.mCustomerId) == null || StringsKt.T(str))) {
                            nVar.p4();
                            nVar.I.O(nVar.R ? nVar.w4() : nVar.O, "", "", false);
                        } else if (Intrinsics.e(nVar.P, "signup")) {
                            String str2 = nVar.O;
                            if (str2 != null) {
                                nVar.q4(aVar, str2);
                            }
                            nVar.c4().x();
                        } else {
                            String str3 = m0Var.mCustomerId;
                            str3.getClass();
                            nVar.x4(str3, new e(nVar, aVar, i2));
                        }
                    } else {
                        nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                    }
                } else if (statusCode != null && statusCode.intValue() == 1) {
                    nVar.s4();
                    nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                } else if (statusCode != null && statusCode.intValue() == 22) {
                    nVar.s4();
                    nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                    u1 u1Var2 = nVar.p2;
                    if (u1Var2 != null) {
                        u1Var2.e(null);
                    }
                } else if (statusCode != null && statusCode.intValue() == 21) {
                    w.e("n", "handleCallVerificationStatusResponseSuccess: Verification Status Pending");
                } else {
                    nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
                }
            } else {
                nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1(n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r5, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61048a;
        n nVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        in.swiggy.android.tejas.feature.otpverification.b bVar = nVar.p0;
        if (bVar == null) {
            Intrinsics.l("otpVerificationManager");
            throw null;
        }
        this.f61048a = 1;
        obj = bVar.getCallVerificationStatus(this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(nVar, (Response) obj, null);
        this.f61048a = 2;
    }
}
