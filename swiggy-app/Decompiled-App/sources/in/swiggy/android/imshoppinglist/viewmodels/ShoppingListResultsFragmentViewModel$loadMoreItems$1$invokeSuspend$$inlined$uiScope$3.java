package in.swiggy.android.imshoppinglist.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3", f = "ShoppingListResultsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f53353a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3 shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3 = new ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3(this.b, dVar);
        shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3.f53353a = obj;
        return shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        i iVar = this.b;
        iVar.H = false;
        iVar.W3(iVar.B.size());
        return Unit.f87273a;
    }
}
