package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$addIMRecentSearchesToDB$1", f = "SearchLandingDataProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$addIMRecentSearchesToDB$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63597a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f63598c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$addIMRecentSearchesToDB$1(ArrayList arrayList, u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = arrayList;
        this.f63598c = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchLandingDataProvider$addIMRecentSearchesToDB$1 searchLandingDataProvider$addIMRecentSearchesToDB$1 = new SearchLandingDataProvider$addIMRecentSearchesToDB$1(this.b, this.f63598c, dVar);
        searchLandingDataProvider$addIMRecentSearchesToDB$1.f63597a = obj;
        return searchLandingDataProvider$addIMRecentSearchesToDB$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$addIMRecentSearchesToDB$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f63597a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        for (in.swiggy.android.searchlandingkit.model.a aVar : this.b) {
            in.swiggy.android.searchlanding.recents.e.f(this.f63598c.f63756a, aVar.b, "", aVar.f63797e, BusinessLine.Instamart, null, d0Var, 16);
        }
        return Unit.f87273a;
    }
}
