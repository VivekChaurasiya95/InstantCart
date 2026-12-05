package in.swiggy.android.perfkit.perfkit;

import defpackage.w;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.perfkit.EarlyCrashRecoveryHandler$sendCrashEvent$1", f = "StartupMetricsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EarlyCrashRecoveryHandler$sendCrashEvent$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f61934a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarlyCrashRecoveryHandler$sendCrashEvent$1(a aVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61934a = aVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EarlyCrashRecoveryHandler$sendCrashEvent$1(this.f61934a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EarlyCrashRecoveryHandler$sendCrashEvent$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        dagger.a aVar = this.f61934a.b;
        ((StartupConfig) aVar.get()).setValue("early_crash_stack_trace", w.m(((StartupConfig) aVar.get()).getValue("early_crash_stack_trace", ""), "\n", this.b));
        return Unit.f87273a;
    }
}
