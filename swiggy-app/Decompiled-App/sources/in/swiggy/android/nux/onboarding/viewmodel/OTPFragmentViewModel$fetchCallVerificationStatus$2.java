package in.swiggy.android.nux.onboarding.viewmodel;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.nux.onboarding.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$fetchCallVerificationStatus$2", f = "OTPFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$fetchCallVerificationStatus$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f60936a;
    public final /* synthetic */ in.swiggy.android.tejas.g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$fetchCallVerificationStatus$2(j jVar, in.swiggy.android.tejas.g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f60936a = jVar;
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$fetchCallVerificationStatus$2(this.f60936a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$fetchCallVerificationStatus$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer statusCode;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Object objD = this.b.d();
        in.swiggy.android.tejas.commons.api.models.b bVar = objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null;
        j jVar = this.f60936a;
        jVar.getClass();
        String statusMessage = bVar != null ? bVar.getStatusMessage() : null;
        if (bVar != null && (statusCode = bVar.getStatusCode()) != null) {
            int iIntValue = statusCode.intValue();
            if (iIntValue == 1) {
                jVar.U3();
                jVar.l4(bVar.getStatusMessage(), jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed), "call", "verify", Integer.valueOf(iIntValue));
                if (statusMessage == null) {
                    statusMessage = jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed);
                }
                jVar.r4(statusMessage, true);
                u1 u1Var = jVar.T1;
                if (u1Var != null) {
                    u1Var.e(null);
                }
            } else if (iIntValue == 21) {
                w.e("j", "handleCallVerificationStatusFailureResponse: Verification Status Pending");
            } else if (iIntValue != 22) {
                switch (iIntValue) {
                    case 10:
                    case 11:
                    case 12:
                        jVar.U3();
                        jVar.l4(bVar.getStatusMessage(), jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed), "call", "verify", Integer.valueOf(iIntValue));
                        if (statusMessage == null) {
                            statusMessage = jVar.d4().getString(in.swiggy.android.nux_kit.c.verification_via_call_failed);
                        }
                        jVar.r4(statusMessage, true);
                        u1 u1Var2 = jVar.T1;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        ((in.swiggy.android.repositories.saveablecontexts.f) jVar.b4()).p0(iIntValue);
                        jVar.Z.setValue(new in.swiggy.android.commons.utils.l(new n(false, false, false, false, true)));
                        break;
                }
            } else {
                jVar.U3();
                jVar.l4(bVar.getStatusMessage(), jVar.d4().getString(in.swiggy.android.nux_kit.c.call_verification_wrong_key_pressed), "call", "verify", Integer.valueOf(iIntValue));
                jVar.r4(jVar.d4().getString(in.swiggy.android.nux_kit.c.call_verification_wrong_key_pressed), true);
                u1 u1Var3 = jVar.T1;
                if (u1Var3 != null) {
                    u1Var3.e(null);
                }
            }
        }
        return Unit.f87273a;
    }
}
