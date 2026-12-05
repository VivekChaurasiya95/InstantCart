package in.swiggy.android.perfkit.crashrecovery;

import android.content.SharedPreferences;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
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
@c(c = "in.swiggy.android.perfkit.crashrecovery.EarlyCrashHandler$saveCrashCount$1", f = "EarlyCrashHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EarlyCrashHandler$saveCrashCount$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f61844a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarlyCrashHandler$saveCrashCount$1(b bVar, int i2, d dVar) {
        super(2, dVar);
        this.f61844a = bVar;
        this.b = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EarlyCrashHandler$saveCrashCount$1(this.f61844a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EarlyCrashHandler$saveCrashCount$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.f61844a;
        in.swiggy.android.perfkit.utils.b bVar2 = bVar.f61848e;
        bVar2.getClass();
        bVar2.b(PerfkitLogLevel.DEBUG, "EarlyCrashHandler: saveCrashCount");
        ((SharedPreferences) bVar.f61852i.getF87262a()).edit().putInt("crash_count", this.b).commit();
        return Unit.f87273a;
    }
}
