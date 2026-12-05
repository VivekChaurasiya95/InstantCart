package in.swiggy.address.formV2.ui.voice;

import in.swiggy.address.formV2.statemanagers.common.e0;
import java.util.ArrayList;
import java.util.Iterator;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.voice.WaveformKt$WaveFormVisualizer$1$1$1", f = "Waveform.kt", l = {67, 69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WaveformKt$WaveFormVisualizer$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f28322a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f28324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f28325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformKt$WaveFormVisualizer$1$1$1(e0 e0Var, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28324d = e0Var;
        this.f28325e = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WaveformKt$WaveFormVisualizer$1$1$1(this.f28324d, this.f28325e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformKt$WaveFormVisualizer$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:26:0x0088->B:36:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[LOOP:1: B:20:0x0063->B:40:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        Iterator it;
        Iterator it2;
        androidx.compose.animation.core.b bVar;
        Float f2;
        androidx.compose.animation.core.b bVar2;
        Float f3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f28323c;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = this.b;
                it2 = this.f28322a;
                l.b(obj);
                while (it2.hasNext()) {
                    bVar = (androidx.compose.animation.core.b) it2.next();
                    f2 = new Float(0.2f);
                    this.f28322a = it2;
                    this.b = i2;
                    this.f28323c = 1;
                    if (bVar.f(f2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.b;
            it = this.f28322a;
            l.b(obj);
            while (it.hasNext()) {
                bVar2 = (androidx.compose.animation.core.b) it.next();
                f3 = new Float(r.c(Math.max(0.2f, Random.f87473a.h()), 0.2f, 0.6f));
                this.f28322a = it;
                this.b = i2;
                this.f28323c = 2;
                if (bVar2.f(f3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        l.b(obj);
        boolean z = this.f28324d.f27976a;
        i2 = 0;
        List list = this.f28325e;
        if (!z) {
            it = list.iterator();
            while (it.hasNext()) {
                bVar2 = (androidx.compose.animation.core.b) it.next();
                f3 = new Float(r.c(Math.max(0.2f, Random.f87473a.h()), 0.2f, 0.6f));
                this.f28322a = it;
                this.b = i2;
                this.f28323c = 2;
                if (bVar2.f(f3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((Number) ((androidx.compose.animation.core.b) obj2).d()).floatValue() != 0.2f) {
                arrayList.add(obj2);
            }
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            bVar = (androidx.compose.animation.core.b) it2.next();
            f2 = new Float(0.2f);
            this.f28322a = it2;
            this.b = i2;
            this.f28323c = 1;
            if (bVar.f(f2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
