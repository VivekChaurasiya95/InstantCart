package in.swiggy.matchhours.domain;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase$startPollingFlow$3", f = "MatchHourStatePollingUsecase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lin/swiggy/android/tejas/feature/matchhours/c;", "eventDataList", "", "<anonymous>", "(Ljava/util/List;)Z"}, k = 3, mv = {2, 2, 0})
final class MatchHourStatePollingUsecase$startPollingFlow$3 extends SuspendLambda implements Function2<List<? extends in.swiggy.android.tejas.feature.matchhours.c>, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f85119a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$startPollingFlow$3(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MatchHourStatePollingUsecase$startPollingFlow$3 matchHourStatePollingUsecase$startPollingFlow$3 = new MatchHourStatePollingUsecase$startPollingFlow$3(this.b, dVar);
        matchHourStatePollingUsecase$startPollingFlow$3.f85119a = obj;
        return matchHourStatePollingUsecase$startPollingFlow$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourStatePollingUsecase$startPollingFlow$3) create((List) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        List list = (List) this.f85119a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.e(((in.swiggy.android.tejas.feature.matchhours.c) it.next()).getIsMatchLive(), Boolean.TRUE)) {
                    }
                } else if (this.b.b.b()) {
                    z = false;
                }
                z = true;
            }
        } else if (this.b.b.b()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
