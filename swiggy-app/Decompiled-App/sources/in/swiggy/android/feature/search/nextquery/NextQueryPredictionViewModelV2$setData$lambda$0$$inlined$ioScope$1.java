package in.swiggy.android.feature.search.nextquery;

import in.swiggy.android.feature.home.bookinghud.f;
import java.util.ArrayList;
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
@c(c = "in.swiggy.android.feature.search.nextquery.NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1", f = "NextQueryPredictionViewModelV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50459a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f50460c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1(d dVar, a aVar, ArrayList arrayList) {
        super(2, dVar);
        this.b = aVar;
        this.f50460c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1 nextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1 = new NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1(dVar, this.b, this.f50460c);
        nextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1.f50459a = obj;
        return nextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        aVar.n.clear();
        aVar.n.addAll(f.y((int) aVar.f50468l, this.f50460c));
        return Unit.f87273a;
    }
}
