package in.swiggy.android.nux.viewmodels.loginsignup;

import android.app.Activity;
import android.content.Intent;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$logoutUser$1", f = "ForgotPasswordOTPViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$logoutUser$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f61032a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$logoutUser$1(n nVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f61032a = nVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new ForgotPasswordOTPViewModel$logoutUser$1(this.f61032a, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        n nVar = this.f61032a;
        ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).s0();
        LoginSignupServices loginSignupServices = nVar.I;
        loginSignupServices.H();
        in.swiggy.android.base.services.uicomponent.a aVar = loginSignupServices.f60999l;
        Activity activity = aVar.getActivity();
        activity.getClass();
        int i2 = AccountContainerActivity.C;
        Intent intent = new Intent(activity, (Class<?>) AccountContainerActivity.class);
        intent.setFlags(67108864);
        aVar.getActivity().startActivity(intent);
        aVar.getActivity().finish();
        return Unit.f87273a;
    }
}
