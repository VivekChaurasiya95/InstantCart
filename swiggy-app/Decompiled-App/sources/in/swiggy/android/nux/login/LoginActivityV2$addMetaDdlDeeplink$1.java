package in.swiggy.android.nux.login;

import android.content.Context;
import com.facebook.k;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.viewmodels.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.login.LoginActivityV2$addMetaDdlDeeplink$1", f = "LoginActivityV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginActivityV2$addMetaDdlDeeplink$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoginActivityV2 f60597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginActivityV2$addMetaDdlDeeplink$1(LoginActivityV2 loginActivityV2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f60597a = loginActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LoginActivityV2$addMetaDdlDeeplink$1(this.f60597a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginActivityV2$addMetaDdlDeeplink$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            k kVar = k.f16347a;
            LoginActivityV2 loginActivityV2 = this.f60597a;
            int i2 = LoginActivityV2.O;
            ((in.swiggy.android.dependencyconfig.d) loginActivityV2.q).f41467a.getClass();
            com.facebook.appevents.cloudbridge.c.N("1487664751476151", "applicationId");
            k.f16349d = "1487664751476151";
            ((in.swiggy.android.dependencyconfig.d) loginActivityV2.q).f41467a.getClass();
            k.f16351f = "1487664751476151";
            if (!k.f16357l.get()) {
                Context applicationContext = loginActivityV2.getApplicationContext();
                applicationContext.getClass();
                synchronized (k.class) {
                    k.i(applicationContext);
                }
            }
            k.o = true;
            LoginActivityV2 loginActivityV3 = this.f60597a;
            y yVar = new y(loginActivityV3, 4);
            String strB = k.b();
            k.c().execute(new com.facebook.applinks.a(loginActivityV3.getApplicationContext(), strB, yVar, 0));
        } catch (Exception e2) {
            w.l("LoginActivityV2", e2);
        }
        return Unit.f87273a;
    }
}
