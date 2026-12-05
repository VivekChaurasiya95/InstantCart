package in.swiggy.android.nux.viewmodels.loginsignup;

import androidx.databinding.ObservableBoolean;
import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1", f = "ForgotPasswordOTPViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f61057a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1(n nVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61057a = nVar;
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1(this.f61057a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        n nVar = this.f61057a;
        ObservableBoolean observableBoolean = nVar.S;
        observableBoolean.f(false);
        in.swiggy.android.tejas.f fVar = this.b;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) ((in.swiggy.android.tejas.h) fVar).c();
            bVar.getClass();
            observableBoolean.f(false);
            Integer statusCode = bVar.getStatusCode();
            if (statusCode != null && statusCode.intValue() == 28) {
                nVar.K4(false);
            } else {
                nVar.I4(bVar.getStatusMessage());
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            nVar.I4(((in.swiggy.android.tejas.g) fVar).b());
            nVar.u4();
        }
        return Unit.f87273a;
    }
}
