package in.swiggy.android.feature.logout;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.logout.LogoutUseCase$Companion$performLogout$nextJob$1", f = "LogoutUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "", "e", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class LogoutUseCase$Companion$performLogout$nextJob$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ h f49537a;
    public /* synthetic */ Throwable b;

    public LogoutUseCase$Companion$performLogout$nextJob$1() {
        super(3, null);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LogoutUseCase$Companion$performLogout$nextJob$1 logoutUseCase$Companion$performLogout$nextJob$1 = new LogoutUseCase$Companion$performLogout$nextJob$1(3, (d) obj3);
        logoutUseCase$Companion$performLogout$nextJob$1.f49537a = (h) obj;
        logoutUseCase$Companion$performLogout$nextJob$1.b = (Throwable) obj2;
        return logoutUseCase$Companion$performLogout$nextJob$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        h hVar = this.f49537a;
        Throwable th = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (hVar.getClass().isAnonymousClass()) {
            name = hVar.getClass().getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = hVar.getClass().getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.l(name, th);
        return Unit.f87273a;
    }
}
