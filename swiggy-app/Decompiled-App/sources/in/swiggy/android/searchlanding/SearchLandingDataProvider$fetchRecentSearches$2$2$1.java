package in.swiggy.android.searchlanding;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchRecentSearches$2$2$1", f = "SearchLandingDataProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchRecentSearches$2$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f63633a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f63634c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchRecentSearches$2$2$1(u uVar, in.swiggy.android.mvvm.base.a aVar, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63633a = uVar;
        this.b = aVar;
        this.f63634c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$fetchRecentSearches$2$2$1(this.f63633a, this.b, this.f63634c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchRecentSearches$2$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.f63633a;
        Function2 function2 = uVar.f63760f;
        ArrayList arrayList = uVar.z;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        function2.invoke(aVar, arrayList);
        List list = this.f63634c;
        list.add(aVar);
        ((SearchLandingViewModel$init$1) uVar.b).invoke(list, Boolean.FALSE);
        return Unit.f87273a;
    }
}
