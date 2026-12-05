package in.swiggy.android.view.snowfall;

import in.swiggy.android.commons.utils.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.view.snowfall.SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2", f = "SnowfallHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f68314a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f68315c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(kotlin.coroutines.d dVar, d dVar2, b0 b0Var) {
        super(2, dVar);
        this.b = dVar2;
        this.f68315c = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(dVar, this.b, this.f68315c);
        snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2.f68314a = obj;
        return snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        d dVar = this.b;
        dVar.f68335g.f(true);
        dVar.f68337i = false;
        this.f68315c.b();
        return Unit.f87273a;
    }
}
