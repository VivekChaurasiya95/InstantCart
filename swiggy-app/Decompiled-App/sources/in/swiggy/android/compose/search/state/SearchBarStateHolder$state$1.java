package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.overlays.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.state.SearchBarStateHolder$state$1", f = "SearchBarStateHolder.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\n¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lin/swiggy/android/compose/search/core/f1;", "ui", "", "Lin/swiggy/android/widget/compose/kit/h0;", "slots", "Lin/swiggy/android/compose/search/result/overlays/n;", "parentCategories", "Lin/swiggy/android/compose/search/result/veg/f;", "parentVegState", "Lin/swiggy/android/compose/search/state/a;", "childSnapshot", "Lin/swiggy/android/compose/search/core/p0;", "<anonymous>", "(Lin/swiggy/android/compose/search/core/f1;Ljava/util/List;Lin/swiggy/android/compose/search/result/overlays/n;Lin/swiggy/android/compose/search/result/veg/f;Lin/swiggy/android/compose/search/state/a;)Lin/swiggy/android/compose/search/core/p0;"}, k = 3, mv = {2, 2, 0})
final class SearchBarStateHolder$state$1 extends SuspendLambda implements kotlin.jvm.functions.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ f1 f37465a;
    public /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ n f37466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ in.swiggy.android.compose.search.result.veg.f f37467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ a f37468e;

    public SearchBarStateHolder$state$1(kotlin.coroutines.d dVar) {
        super(6, dVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.compose.search.result.veg.f fVar;
        n nVar;
        f0 f0Var;
        f1 f1Var = this.f37465a;
        List list = this.b;
        n nVar2 = this.f37466c;
        in.swiggy.android.compose.search.result.veg.f fVar2 = this.f37467d;
        a aVar = this.f37468e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (aVar == null || !Intrinsics.e(f1Var.b, c1.f36085a) || !Intrinsics.e(aVar.f37496a, f1Var.f36103i) || ((f0Var = f1Var.f36101g) != null && aVar.b != f0Var.f36591a)) {
            aVar = null;
        }
        if (aVar != null && (nVar = aVar.f37497c) != null) {
            nVar2 = nVar;
        }
        if (aVar != null && (fVar = aVar.f37498d) != null) {
            fVar2 = fVar;
        }
        String str = aVar != null ? aVar.f37499e : null;
        boolean z = false;
        if (aVar != null && aVar.f37500f) {
            z = true;
        }
        return com.bumptech.glide.f.K(f1Var, list, nVar2, fVar2, str, z, aVar != null ? aVar.f37501g : null, aVar != null ? aVar.f37502h : true);
    }

    @Override // kotlin.jvm.functions.f
    public final Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        SearchBarStateHolder$state$1 searchBarStateHolder$state$1 = new SearchBarStateHolder$state$1((kotlin.coroutines.d) obj6);
        searchBarStateHolder$state$1.f37465a = (f1) obj;
        searchBarStateHolder$state$1.b = (List) obj2;
        searchBarStateHolder$state$1.f37466c = (n) obj3;
        searchBarStateHolder$state$1.f37467d = (in.swiggy.android.compose.search.result.veg.f) obj4;
        searchBarStateHolder$state$1.f37468e = (a) obj5;
        return searchBarStateHolder$state$1.invokeSuspend(Unit.f87273a);
    }
}
