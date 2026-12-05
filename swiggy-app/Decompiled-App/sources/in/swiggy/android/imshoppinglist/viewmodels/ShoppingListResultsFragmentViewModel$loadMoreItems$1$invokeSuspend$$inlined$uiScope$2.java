package in.swiggy.android.imshoppinglist.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2", f = "ShoppingListResultsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f53351a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f53352c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2(kotlin.coroutines.d dVar, i iVar, ArrayList arrayList) {
        super(2, dVar);
        this.b = iVar;
        this.f53352c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2 shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2 = new ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2(dVar, this.b, this.f53352c);
        shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2.f53351a = obj;
        return shoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragmentViewModel$loadMoreItems$1$invokeSuspend$$inlined$uiScope$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        i iVar = this.b;
        ObservableArrayList observableArrayList = iVar.B;
        observableArrayList.remove((a) iVar.J.getF87262a());
        observableArrayList.addAll(this.f53352c);
        ObservableBoolean observableBoolean = iVar.O;
        observableBoolean.f(true);
        observableBoolean.b();
        iVar.G += 5;
        return Unit.f87273a;
    }
}
