package in.swiggy.android.commonapp.search.compose.result.actions;

import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.imCart.j;
import in.swiggy.android.imCart.k;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.actions.SearchCartErrorBridge$collectWhileResumed$2", f = "SearchCartErrorBridge.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", LoggingConstants.FAILURE, "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
final class SearchCartErrorBridge$collectWhileResumed$2 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31434a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f31435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f31436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f31437e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCartErrorBridge$collectWhileResumed$2(b bVar, Function0 function0, Function0 function1, Function0 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f31435c = function0;
        this.f31436d = function1;
        this.f31437e = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchCartErrorBridge$collectWhileResumed$2 searchCartErrorBridge$collectWhileResumed$2 = new SearchCartErrorBridge$collectWhileResumed$2(this.b, this.f31435c, this.f31436d, this.f31437e, dVar);
        searchCartErrorBridge$collectWhileResumed$2.f31434a = obj;
        return searchCartErrorBridge$collectWhileResumed$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchCartErrorBridge$collectWhileResumed$2) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        n nVar = (n) this.f31434a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        if (!bVar.f31448i && ((Boolean) this.f31435c.invoke()).booleanValue() && !Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a)) {
            if (Intrinsics.e(nVar, j.f52371a)) {
                this.f31436d.invoke();
            } else if (nVar instanceof m) {
                bVar.u0(((m) nVar).f52390a);
            } else {
                if (!Intrinsics.e(nVar, k.f52372a)) {
                    p.j();
                    return null;
                }
                this.f31437e.invoke();
            }
        }
        return Unit.f87273a;
    }
}
