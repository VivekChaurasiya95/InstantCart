package in.swiggy.android.searchresults;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$startAISearchOnTimeout$1", f = "SearchResultVMProvider.kt", l = {900}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$startAISearchOnTimeout$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63920a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f63921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f63922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$startAISearchOnTimeout$1(long j2, o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63921c = j2;
        this.f63922d = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultVMProvider$startAISearchOnTimeout$1 searchResultVMProvider$startAISearchOnTimeout$1 = new SearchResultVMProvider$startAISearchOnTimeout$1(this.f63921c, this.f63922d, dVar);
        searchResultVMProvider$startAISearchOnTimeout$1.b = obj;
        return searchResultVMProvider$startAISearchOnTimeout$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$startAISearchOnTimeout$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        o0 o0Var = this.f63922d;
        HashMap map = o0Var.a4;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63920a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f63920a = 1;
            if (kotlinx.coroutines.n.l(this.f63921c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!kotlinx.coroutines.n.u(d0Var) || !o0Var.D3) {
            return Unit.f87273a;
        }
        List list = (List) map.get(o0Var.F2);
        if ((list == null || !list.isEmpty()) && map.get(o0Var.F2) != null) {
            o0Var.G2 = true;
            in.swiggy.android.searchpagecommons.o oVar = o0Var.q;
            oVar.A();
            oVar.B0.f(true);
            in.swiggy.android.searchcommons.s.i4(o0Var, true);
        } else {
            in.swiggy.android.searchcommons.s.i4(o0Var, false);
        }
        return Unit.f87273a;
    }
}
