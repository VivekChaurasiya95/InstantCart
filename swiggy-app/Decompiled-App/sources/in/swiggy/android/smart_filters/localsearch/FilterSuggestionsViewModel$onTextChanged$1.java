package in.swiggy.android.smart_filters.localsearch;

import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.smart_filters.localsearch.FilterSuggestionsViewModel$onTextChanged$1", f = "FilterSuggestionsViewModel.kt", l = {85, 86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FilterSuggestionsViewModel$onTextChanged$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64478a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64479c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterSuggestionsViewModel$onTextChanged$1(c cVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f64479c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FilterSuggestionsViewModel$onTextChanged$1(this.b, this.f64479c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FilterSuggestionsViewModel$onTextChanged$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r8 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64478a;
        c cVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f64478a = 1;
            if (n.l(500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        cVar.W3((List) obj);
        return Unit.f87273a;
        b bVar = cVar.f64485d;
        this.f64478a = 2;
        bVar.getClass();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        obj = n.D(kotlinx.coroutines.scheduling.d.f88225a, new FilterSuggestionsSearchRepository$searchSuggestions$2(this.f64479c, bVar, null), this);
    }
}
