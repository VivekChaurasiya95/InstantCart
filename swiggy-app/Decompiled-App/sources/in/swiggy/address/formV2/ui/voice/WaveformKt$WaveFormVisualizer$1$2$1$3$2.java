package in.swiggy.address.formV2.ui.voice;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.random.Random;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.voice.WaveformKt$WaveFormVisualizer$1$2$1$3$2", f = "Waveform.kt", l = {118}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WaveformKt$WaveFormVisualizer$1$2$1$3$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28334a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28335c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformKt$WaveFormVisualizer$1$2$1$3$2(List list, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f28335c = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WaveformKt$WaveFormVisualizer$1$2$1$3$2(this.b, this.f28335c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformKt$WaveFormVisualizer$1$2$1$3$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28334a;
        if (i2 == 0) {
            l.b(obj);
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) this.b.get(this.f28335c);
            Float f2 = new Float(r.c(Math.max(0.25f, Random.f87473a.h()), 0.25f, 0.6f));
            w1 w1VarI = androidx.compose.animation.core.c.i(200, 0, a0.f2464d, 2);
            this.f28334a = 1;
            if (androidx.compose.animation.core.b.c(bVar, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
