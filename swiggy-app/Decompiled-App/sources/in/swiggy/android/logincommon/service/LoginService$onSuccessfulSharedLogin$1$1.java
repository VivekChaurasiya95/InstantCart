package in.swiggy.android.logincommon.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import in.swiggy.android.utils.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.logincommon.service.LoginService$onSuccessfulSharedLogin$1$1", f = "LoginService.kt", l = {PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginService$onSuccessfulSharedLogin$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55584a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginService$onSuccessfulSharedLogin$1$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LoginService$onSuccessfulSharedLogin$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginService$onSuccessfulSharedLogin$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55584a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = this.b;
            aVar.H();
            Context baseContext = aVar.f55591k.getBaseContext();
            baseContext.getClass();
            SharedPreferences sharedPreferencesG = aVar.G();
            this.f55584a = 1;
            Object objI = j.i(sharedPreferencesG, baseContext, this);
            if (objI != obj2) {
                objI = Unit.f87273a;
            }
            if (objI == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
