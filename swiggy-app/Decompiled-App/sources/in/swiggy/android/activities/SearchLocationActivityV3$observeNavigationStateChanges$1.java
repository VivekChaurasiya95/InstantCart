package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.SearchLocationActivityV3$observeNavigationStateChanges$1", f = "SearchLocationActivityV3.kt", l = {298}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLocationActivityV3$observeNavigationStateChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29825a;
    public final /* synthetic */ SearchLocationActivityV3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLocationActivityV3$observeNavigationStateChanges$1(SearchLocationActivityV3 searchLocationActivityV3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = searchLocationActivityV3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLocationActivityV3$observeNavigationStateChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLocationActivityV3$observeNavigationStateChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29825a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = SearchLocationActivityV3.B;
            SearchLocationActivityV3 searchLocationActivityV3 = this.b;
            kotlinx.coroutines.flow.d0 d0Var = searchLocationActivityV3.C0().q;
            androidx.compose.material.k0 k0Var = new androidx.compose.material.k0(searchLocationActivityV3, 9);
            this.f29825a = 1;
            if (d0Var.f87958a.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
