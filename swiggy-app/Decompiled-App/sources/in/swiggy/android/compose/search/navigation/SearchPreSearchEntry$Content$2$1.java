package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchPreSearchEntry$Content$2$1", f = "SearchPreSearchEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchPreSearchEntry$Content$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.presearch.i f36241a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f36242c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreSearchEntry$Content$2$1(in.swiggy.android.compose.search.presearch.i iVar, j jVar, p0 p0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36241a = iVar;
        this.b = jVar;
        this.f36242c = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchPreSearchEntry$Content$2$1(this.f36241a, this.b, this.f36242c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchPreSearchEntry$Content$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        SearchRoute searchRoute = this.b.f36384a;
        in.swiggy.android.compose.search.presearch.i iVar = this.f36241a;
        in.swiggy.android.compose.search.presearch.g gVar = iVar.f36480k;
        searchRoute.getClass();
        p0 p0Var = this.f36242c;
        p0Var.getClass();
        if (!iVar.f36474e) {
            e1 e1Var = p0Var.b;
            iVar.f36475f = e1Var;
            SearchRoute searchRoute2 = iVar.f36473d;
            if (Intrinsics.e(searchRoute2 != null ? searchRoute2.f34590g : null, searchRoute.f34590g)) {
                gVar.i(e1Var);
            } else {
                iVar.f36473d = searchRoute;
                gVar.j(searchRoute, e1Var);
            }
        }
        return Unit.f87273a;
    }
}
