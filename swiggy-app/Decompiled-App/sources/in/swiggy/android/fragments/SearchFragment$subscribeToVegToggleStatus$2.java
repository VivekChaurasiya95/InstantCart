package in.swiggy.android.fragments;

import in.swiggy.android.feature.search.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$subscribeToVegToggleStatus$2", f = "SearchFragment.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/vegmode/g;", "state", "", "<anonymous>", "(Lin/swiggy/android/vegmode/g;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFragment$subscribeToVegToggleStatus$2 extends SuspendLambda implements Function2<in.swiggy.android.vegmode.g, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51359a;
    public final /* synthetic */ SearchFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragment$subscribeToVegToggleStatus$2(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = searchFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchFragment$subscribeToVegToggleStatus$2 searchFragment$subscribeToVegToggleStatus$2 = new SearchFragment$subscribeToVegToggleStatus$2(this.b, dVar);
        searchFragment$subscribeToVegToggleStatus$2.f51359a = obj;
        return searchFragment$subscribeToVegToggleStatus$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragment$subscribeToVegToggleStatus$2) create((in.swiggy.android.vegmode.g) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.vegmode.g gVar = (in.swiggy.android.vegmode.g) this.f51359a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (Intrinsics.e(gVar, in.swiggy.android.vegmode.f.f68137a)) {
            ((v) this.b.u1()).c5().o0();
            q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
            in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
        }
        return Unit.f87273a;
    }
}
