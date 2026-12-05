package in.swiggy.android.nux.viewmodels.loginsignup;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.nux.constants.AccountDeletionStatusCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1", f = "ForgotPasswordOTPViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f61054a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1(n nVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61054a = nVar;
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1(this.f61054a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        n nVar = this.f61054a;
        nVar.S.f(false);
        in.swiggy.android.tejas.f fVar = this.b;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) ((in.swiggy.android.tejas.h) fVar).c();
            bVar.getClass();
            if (bVar.getStatusCode() == null) {
                nVar.I4(bVar.getStatusMessage());
            } else {
                Integer statusCode = bVar.getStatusCode();
                int code = AccountDeletionStatusCode.ARCHIVE_SUCCESS.getCode();
                if (statusCode != null && statusCode.intValue() == code) {
                    in.swiggy.android.feature.logout.b bVar2 = nVar.e1;
                    if (bVar2 == null) {
                        Intrinsics.l("logoutUseCase");
                        throw null;
                    }
                    Application application = nVar.Z;
                    if (application == null) {
                        Intrinsics.l("application");
                        throw null;
                    }
                    Context applicationContext = application.getApplicationContext();
                    applicationContext.getClass();
                    f0 f0VarA = bVar2.a(applicationContext);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n(f0VarA, kotlinx.coroutines.scheduling.d.f88225a), new ForgotPasswordOTPViewModel$logoutUser$1(nVar, null), 0), new ForgotPasswordOTPViewModel$logoutUser$2(3, null), 1), ViewModelKt.getViewModelScope(nVar));
                } else {
                    nVar.I4(bVar.getStatusMessage());
                }
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            nVar.I4(((in.swiggy.android.tejas.g) fVar).b());
        }
        return Unit.f87273a;
    }
}
