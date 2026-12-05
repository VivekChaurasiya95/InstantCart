package in.swiggy.android.commonapp.search.compose.result.filters;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.filters.SearchFilterSuggestionsSearchEngine$searchSuggestions$2", f = "SearchFilterSuggestionsSearchEngine.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/compose/search/result/filters/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class SearchFilterSuggestionsSearchEngine$searchSuggestions$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.compose.search.result.filters.b>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31508a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFilterSuggestionsSearchEngine$searchSuggestions$2(String str, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f31508a = str;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFilterSuggestionsSearchEngine$searchSuggestions$2(this.f31508a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFilterSuggestionsSearchEngine$searchSuggestions$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object arrayList;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (StringsKt.T(this.f31508a)) {
            return EmptyList.f87280a;
        }
        h hVar = this.b;
        Object obj2 = hVar.b;
        String str = this.f31508a;
        synchronized (obj2) {
            try {
                if (hVar.f31532e || hVar.f31530c.isEmpty()) {
                    arrayList = EmptyList.f87280a;
                } else {
                    in.swiggy.localsearch.text.d dVar = hVar.f31531d;
                    if (dVar == null) {
                        List list = (List) hVar.f31533f.getF87262a();
                        in.swiggy.localsearch.text.d dVar2 = new in.swiggy.localsearch.text.d(new in.swiggy.dls.dodigitalmenu.databinding.f((Collection) list), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(list));
                        dVar2.a(hVar.f31530c);
                        hVar.f31531d = dVar2;
                        dVar = dVar2;
                    }
                    List listW0 = CollectionsKt.w0(dVar.c(str, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(11)), 3);
                    arrayList = new ArrayList(b0.q(listW0, 10));
                    Iterator it = listW0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((g) it.next()).f31528a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
