package in.swiggy.android.perfkit.perfkit;

import android.app.Application;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.perfkit.SwiggyPerfTracker$installEarlyCrashRecovery$1", f = "SwiggyPerfTracker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyPerfTracker$installEarlyCrashRecovery$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f61940a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyPerfTracker$installEarlyCrashRecovery$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61940a = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SwiggyPerfTracker$installEarlyCrashRecovery$1(this.f61940a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyPerfTracker$installEarlyCrashRecovery$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = this.f61940a;
        in.swiggy.android.perfkit.e eVar = (in.swiggy.android.perfkit.e) gVar.f61959h.getF87262a();
        in.swiggy.android.perfkit.crashrecovery.a aVar = new in.swiggy.android.perfkit.crashrecovery.a();
        a aVar2 = new a(gVar.f61955d, gVar.b, gVar.f61954c);
        Lazy lazy = gVar.f61957f;
        in.swiggy.android.perfkit.utils.b bVar = eVar.f61857d;
        Application application = eVar.f61855a;
        long j2 = m.f87448g;
        if (lazy == null) {
            lazy = eVar.b;
        }
        eVar.f61856c = new in.swiggy.android.perfkit.crashrecovery.b(application, j2, aVar2, lazy, bVar, aVar);
        bVar.b(PerfkitLogLevel.DEBUG, "EarlyCrashHandler: Setting EarlyCrashHandler");
        Thread.setDefaultUncaughtExceptionHandler(eVar.f61856c);
        return Unit.f87273a;
    }
}
