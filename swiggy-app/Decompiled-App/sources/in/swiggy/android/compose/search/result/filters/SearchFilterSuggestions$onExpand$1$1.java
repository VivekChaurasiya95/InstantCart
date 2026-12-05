package in.swiggy.android.compose.search.result.filters;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchFilterSuggestions$onExpand$1$1", f = "SearchFilterSuggestions.kt", l = {92}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFilterSuggestions$onExpand$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36605a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f36606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFilterSuggestions$onExpand$1$1(Function2 function2, c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = function2;
        this.f36606c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFilterSuggestions$onExpand$1$1(this.b, this.f36606c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFilterSuggestions$onExpand$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36605a;
        c cVar = this.f36606c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List list = cVar.f36690k;
            this.f36605a = 1;
            obj = this.b.invoke(list, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        List list2 = (List) obj;
        if (list2 == null) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.n.n(getContext());
        if (!cVar.a()) {
            return Unit.f87273a;
        }
        cVar.f36690k = list2;
        in.swiggy.android.commonapp.search.compose.result.filters.h hVar = cVar.b;
        if (hVar != null) {
            hVar.d(list2);
        }
        cVar.q(((d) cVar.r.f87960a.getValue()).b);
        return Unit.f87273a;
    }
}
