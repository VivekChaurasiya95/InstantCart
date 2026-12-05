package in.swiggy.android.feature.userConsent;

import androidx.compose.material.k0;
import androidx.work.impl.model.p;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity$listenForSnackBar$1", f = "UserPhoneNumberConsentActivity.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UserPhoneNumberConsentActivity$listenForSnackBar$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50539a;
    public final /* synthetic */ UserPhoneNumberConsentActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPhoneNumberConsentActivity$listenForSnackBar$1(UserPhoneNumberConsentActivity userPhoneNumberConsentActivity, d dVar) {
        super(2, dVar);
        this.b = userPhoneNumberConsentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new UserPhoneNumberConsentActivity$listenForSnackBar$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserPhoneNumberConsentActivity$listenForSnackBar$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50539a;
        if (i2 == 0) {
            l.b(obj);
            int i3 = UserPhoneNumberConsentActivity.A;
            UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = this.b;
            e0 e0Var = ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity.D0()).o;
            k0 k0Var = new k0(userPhoneNumberConsentActivity, 27);
            this.f50539a = 1;
            if (e0Var.f87960a.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
