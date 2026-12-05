package in.swiggy.matchhours.ui.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.ui.compose.MatchHourFloatyKt$MatchHourCountdown$2$1", f = "MatchHourFloaty.kt", l = {693, 696}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourFloatyKt$MatchHourCountdown$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f85224a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f85225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f85226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f85227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f85228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f85229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourFloatyKt$MatchHourCountdown$2$1(boolean z, Long l2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f85226d = z;
        this.f85227e = l2;
        this.f85228f = h1Var;
        this.f85229g = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourFloatyKt$MatchHourCountdown$2$1 matchHourFloatyKt$MatchHourCountdown$2$1 = new MatchHourFloatyKt$MatchHourCountdown$2$1(this.f85226d, this.f85227e, this.f85228f, this.f85229g, dVar);
        matchHourFloatyKt$MatchHourCountdown$2$1.f85225c = obj;
        return matchHourFloatyKt$MatchHourCountdown$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourFloatyKt$MatchHourCountdown$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (kotlinx.coroutines.n.l(r11, r13) == r1) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:28:0x007a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jE;
        d0 d0Var = (d0) this.f85225c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        h1 h1Var = this.f85228f;
        Long l2 = this.f85227e;
        if (i2 == 0) {
            l.b(obj);
            if (this.f85226d) {
                return Unit.f87273a;
            }
            jE = h.e(l2.longValue());
            if (jE <= 0) {
                return Unit.f87273a;
            }
            h1Var.setValue(in.swiggy.android.dovoucher.di.a.j(jE));
            this.f85225c = d0Var;
            this.f85224a = jE;
            this.b = 1;
            if (n.l(100L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            jE = this.f85224a;
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        jE = h.e(l2.longValue());
        if (!n.u(d0Var) || jE <= 0) {
            if (jE <= 0) {
                ((Function0) this.f85229g.getValue()).invoke();
            }
            return Unit.f87273a;
        }
        h1Var.setValue(in.swiggy.android.dovoucher.di.a.j(jE));
        long jMin = Math.min(1000L, jE);
        this.f85225c = d0Var;
        this.f85224a = jE;
        this.b = 2;
    }
}
