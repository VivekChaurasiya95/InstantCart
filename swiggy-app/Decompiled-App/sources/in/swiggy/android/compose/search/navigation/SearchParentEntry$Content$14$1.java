package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$14$1", f = "SearchParentEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchParentEntry$Content$14$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.state.l f36200a;
    public final /* synthetic */ SearchRoute b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchParentEntry$Content$14$1(in.swiggy.android.compose.search.state.l lVar, SearchRoute searchRoute, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36200a = lVar;
        this.b = searchRoute;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchParentEntry$Content$14$1(this.f36200a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchParentEntry$Content$14$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.compose.search.state.l lVar = this.f36200a;
        q0 q0Var = lVar.Z;
        if (!lVar.x) {
            SearchRoute searchRoute = this.b;
            if (!Intrinsics.e(searchRoute.f34590g, lVar.t.f34590g) && !lVar.a4(searchRoute) && !lVar.d4(searchRoute)) {
                if (searchRoute.f34589f != null) {
                    lVar.c4(searchRoute, false);
                } else {
                    lVar.S3();
                    lVar.Y = null;
                    lVar.U1.e();
                    lVar.t = searchRoute;
                    lVar.u = false;
                    lVar.D = false;
                    lVar.q4(in.swiggy.android.compose.search.state.l.j4());
                    lVar.F = lVar.f37520h.b();
                    lVar.v++;
                    f1 f1VarK0 = in.swiggy.android.foodcartcommons.services.c.k0(searchRoute, lVar.Y3(), lVar.v, lVar.F, false, null, false);
                    q0Var.getClass();
                    q0Var.l(null, f1VarK0);
                    in.swiggy.android.compose.search.result.m.d(lVar.p0, false, false, false, false, 31);
                    if (in.swiggy.android.foodcartcommons.services.c.d0(searchRoute)) {
                        lVar.o4();
                    } else {
                        lVar.e4(false);
                    }
                    lVar.C1.j(searchRoute, ((f1) q0Var.getValue()).b);
                }
            }
        }
        return Unit.f87273a;
    }
}
