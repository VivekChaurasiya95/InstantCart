package in.swiggy.android.feature.dbbpopup.view.utils.timer;

import defpackage.e;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.dbbpopup.view.utils.timer.TimerFlow$timer$1", f = "TimerFlow.kt", l = {10, 11}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class TimerFlow$timer$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48424a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f48425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f48426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerFlow$timer$1(long j2, TimeUnit timeUnit, d dVar) {
        super(2, dVar);
        this.f48425c = j2;
        this.f48426d = timeUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TimerFlow$timer$1 timerFlow$timer$1 = new TimerFlow$timer$1(this.f48425c, this.f48426d, dVar);
        timerFlow$timer$1.b = obj;
        return timerFlow$timer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TimerFlow$timer$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r0.emit(r11, r10) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48424a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                Unit unit = Unit.f87273a;
                this.b = null;
                this.f48424a = 2;
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        long j2 = this.f48425c;
        if (j2 >= 0) {
            long millis = this.f48426d.toMillis(j2);
            this.b = hVar;
            this.f48424a = 1;
            if (n.l(millis, this) != coroutineSingletons) {
                Unit unit2 = Unit.f87273a;
                this.b = null;
                this.f48424a = 2;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
