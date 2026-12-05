package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.error.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$initiateCallVerification$1$1", f = "OTPFragmentViewModel.kt", l = {1403}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$initiateCallVerification$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60939a;
    public final /* synthetic */ in.swiggy.android.nux.loginsignup.ui.otp.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60940c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$initiateCallVerification$1$1(in.swiggy.android.nux.loginsignup.ui.otp.f fVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f60940c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$initiateCallVerification$1$1(this.b, this.f60940c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$initiateCallVerification$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60939a;
        in.swiggy.android.nux.loginsignup.ui.otp.f fVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            OTPFragmentViewModel$Loader.CallRetry.getClass();
            fVar.s2.f(true);
            kotlinx.coroutines.flow.g gVarB = fVar.f60990g.b(new in.swiggy.android.tejas.feature.otprequest.models.a(this.f60940c));
            this.f60939a = 1;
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
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar2;
            if (((in.swiggy.android.tejas.commons.api.models.b) hVar.c()).h()) {
                in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) hVar.c();
                bVar.getClass();
                fVar.H4(fVar.d4().getString(in.swiggy.android.nux_kit.c.yay_call_initiated));
                fVar.h4();
                if (fVar.q == null) {
                    Intrinsics.l("tidRecorder");
                    throw null;
                }
                String tid = bVar.getTid();
                String string = tid != null ? StringsKt.u0(tid).toString() : null;
                in.swiggy.android.commoninterfaces.l lVar = fVar.o;
                if (lVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                v.y(string, "https://profile.swiggy.comapi/v3/app/request_call_verification", fVar.b4());
                u1 u1Var = fVar.T1;
                if (u1Var == null || !u1Var.a()) {
                    coil.f fVar3 = new coil.f(a0.f87708a, 21);
                    d0 viewModelScope = ViewModelKt.getViewModelScope(fVar);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    fVar.T1 = n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new OTPFragmentViewModel$pollCallVerificationStatus$1(fVar3, fVar, null), 2);
                }
                String strM = w.m(fVar.d4().getString(in.swiggy.android.nux_kit.c.call_verification_in_progress_message), " \n", fVar.d4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text));
                String strM2 = w.m(fVar.d4().getString(in.swiggy.android.nux_kit.c.call_not_received_question), " \n", fVar.d4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
                if (fVar.i2) {
                    strM = fVar.d4().getString(in.swiggy.android.nux_kit.c.get_verification_code_again_in_timer);
                    strM2 = "";
                }
                fVar.K4(strM, strM2);
            } else {
                Object objC = hVar.c();
                j.S3(fVar, objC instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objC : null);
            }
        } else {
            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            fVar.h4();
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar2;
            if (gVar.a() instanceof r) {
                Object objD = gVar.d();
                j.S3(fVar, objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null);
            } else {
                fVar.g4(fVar.d4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later), gVar.b(), "call", gVar.c());
            }
        }
        return Unit.f87273a;
    }
}
