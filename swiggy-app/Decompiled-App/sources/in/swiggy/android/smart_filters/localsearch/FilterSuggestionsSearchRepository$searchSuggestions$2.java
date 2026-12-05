package in.swiggy.android.smart_filters.localsearch;

import in.swiggy.android.viewmodels.j;
import in.swiggy.dls.dodigitalmenu.databinding.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.smart_filters.localsearch.FilterSuggestionsSearchRepository$searchSuggestions$2", f = "FilterSuggestionsSearchRepository.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/viewmodels/j;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class FilterSuggestionsSearchRepository$searchSuggestions$2 extends SuspendLambda implements Function2<d0, d<? super List<? extends j>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f64477a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterSuggestionsSearchRepository$searchSuggestions$2(String str, b bVar, d dVar) {
        super(2, dVar);
        this.f64477a = str;
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FilterSuggestionsSearchRepository$searchSuggestions$2(this.f64477a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FilterSuggestionsSearchRepository$searchSuggestions$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String str = this.f64477a;
        if (StringsKt.T(str)) {
            return EmptyList.f87280a;
        }
        b bVar = this.b;
        ArrayList arrayList = bVar.f64484e;
        if (bVar.f64483d == null && !arrayList.isEmpty()) {
            List list = (List) bVar.f64482c.getF87262a();
            in.swiggy.localsearch.text.d dVar = new in.swiggy.localsearch.text.d(new f((Collection) list), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(list));
            bVar.f64483d = dVar;
            dVar.a(arrayList);
        }
        in.swiggy.localsearch.text.d dVar2 = bVar.f64483d;
        return CollectionsKt.w0(dVar2 != null ? dVar2.c(str, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(11)) : EmptyList.f87280a, 3);
    }
}
