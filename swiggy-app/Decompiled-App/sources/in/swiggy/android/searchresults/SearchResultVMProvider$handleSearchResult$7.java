package in.swiggy.android.searchresults;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$handleSearchResult$7", f = "SearchResultVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$handleSearchResult$7 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f63900a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$handleSearchResult$7(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63900a = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultVMProvider$handleSearchResult$7(this.f63900a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$handleSearchResult$7) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.f63900a;
        in.swiggy.android.feature.search.g0 g0Var = o0Var.u;
        ArrayList arrayList = o0Var.f63529j;
        g0Var.getClass();
        arrayList.getClass();
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj2;
            if (!(aVar instanceof in.swiggy.android.pagination.viewmodels.f) && !(aVar instanceof in.swiggy.android.searchcommons.q) && !(aVar instanceof in.swiggy.android.widget.item.label.kit.a) && !(aVar instanceof in.swiggy.android.discovery.viewmodels.e) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.a) && !(aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (((in.swiggy.android.mvvm.base.a) obj3) instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) {
                arrayList3.add(obj3);
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : arrayList2) {
            if (aVar2 instanceof in.swiggy.android.searchresultskit.interfaces.b) {
                aVar2.getClass();
                ((in.swiggy.android.searchresultskit.interfaces.b) aVar2).n0(Integer.valueOf(arrayList2.indexOf(aVar2) + 1));
                in.swiggy.android.searchresultskit.interfaces.b bVar = (in.swiggy.android.searchresultskit.interfaces.b) aVar2;
                bVar.M(Integer.valueOf(arrayList3.indexOf(aVar2) + 1));
                bVar.U();
            }
        }
        return Unit.f87273a;
    }
}
