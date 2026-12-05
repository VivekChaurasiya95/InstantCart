package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {308}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/animation/core/o;", "V", "Landroidx/compose/animation/core/g;", "<anonymous>", "()Landroidx/compose/animation/core/g;"}, k = 3, mv = {2, 1, 0})
final class Animatable$runAnimation$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2384a;
    public Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f2386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f2388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f2389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f2390h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(b bVar, Object obj, f1 f1Var, long j2, Function1 function1, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.f2386d = bVar;
        this.f2387e = obj;
        this.f2388f = f1Var;
        this.f2389g = j2;
        this.f2390h = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new Animatable$runAnimation$2(this.f2386d, this.f2387e, this.f2388f, this.f2389g, this.f2390h, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((Animatable$runAnimation$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar;
        Ref$BooleanRef ref$BooleanRef;
        f1 f1Var = this.f2388f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f2385c;
        b bVar = this.f2386d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                bVar.f2472c.f2572c = (o) bVar.f2471a.f2695a.invoke(this.f2387e);
                ((w2) bVar.f2474e).setValue(f1Var.f2518c);
                ((w2) bVar.f2473d).setValue(Boolean.TRUE);
                j jVar2 = bVar.f2472c;
                j jVar3 = new j(jVar2.f2571a, ((w2) jVar2.b).getValue(), c.c(jVar2.f2572c), jVar2.f2573d, Long.MIN_VALUE, jVar2.f2575f);
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                long j2 = this.f2389g;
                a aVar = new a(bVar, jVar3, this.f2390h, ref$BooleanRef2, 0);
                this.f2384a = jVar3;
                this.b = ref$BooleanRef2;
                this.f2385c = 1;
                if (r.c(jVar3, f1Var, j2, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar = jVar3;
                ref$BooleanRef = ref$BooleanRef2;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$BooleanRef = this.b;
                jVar = this.f2384a;
                kotlin.l.b(obj);
            }
            AnimationEndReason animationEndReason = ref$BooleanRef.f87424a ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
            b.b(bVar);
            return new g(jVar, animationEndReason);
        } catch (CancellationException e2) {
            b.b(bVar);
            throw e2;
        }
    }
}
