package in.swiggy.android.commonapp.search.compose.result.overlays;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.overlays.SearchNextQueryPredictionBridge$accept$orderedRows$1", f = "SearchNextQueryPredictionBridge.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/feature/search/presearchquery/h;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class SearchNextQueryPredictionBridge$accept$orderedRows$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.feature.search.presearchquery.h>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f31608a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNextQueryPredictionBridge$accept$orderedRows$1(o oVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f31608a = oVar;
        this.b = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchNextQueryPredictionBridge$accept$orderedRows$1(this.f31608a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchNextQueryPredictionBridge$accept$orderedRows$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        ArrayList arrayListY = in.swiggy.android.feature.home.bookinghud.f.y(this.f31608a.f31657e, this.b);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : arrayListY) {
            if (obj2 instanceof in.swiggy.android.feature.search.presearchquery.h) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
