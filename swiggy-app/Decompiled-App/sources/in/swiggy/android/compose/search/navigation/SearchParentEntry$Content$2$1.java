package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.u2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$2$1", f = "SearchParentEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchParentEntry$Content$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.f0 f36220a;
    public final /* synthetic */ in.swiggy.android.compose.search.cart.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.mrocart.x f36221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f36222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchParentEntry$Content$2$1(in.swiggy.android.compose.search.result.f0 f0Var, in.swiggy.android.compose.search.cart.h hVar, in.swiggy.android.compose.mrocart.x xVar, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36220a = f0Var;
        this.b = hVar;
        this.f36221c = xVar;
        this.f36222d = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchParentEntry$Content$2$1(this.f36220a, this.b, this.f36221c, this.f36222d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchParentEntry$Content$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.compose.search.result.f0 f0Var = this.f36220a;
        if (f0Var == null) {
            return Unit.f87273a;
        }
        long j2 = f0Var.f36591a;
        String str = f0Var.b.b;
        u2 u2Var = this.f36222d;
        if (j2 <= u2Var.i() || StringsKt.T(str)) {
            return Unit.f87273a;
        }
        u2Var.j(j2);
        this.b.o = str;
        this.f36221c.A = str;
        return Unit.f87273a;
    }
}
