package in.swiggy.android.imshoppinglist.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListHalfCardFragmentViewModel$toggleUiState$1", f = "ShoppingListHalfCardFragmentViewModel.kt", l = {37}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListHalfCardFragmentViewModel$toggleUiState$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53332a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShoppingListUIState f53333c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListHalfCardFragmentViewModel$toggleUiState$1(d dVar, ShoppingListUIState shoppingListUIState, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f53333c = shoppingListUIState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListHalfCardFragmentViewModel$toggleUiState$1(this.b, this.f53333c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListHalfCardFragmentViewModel$toggleUiState$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53332a;
        if (i2 == 0) {
            l.b(obj);
            q0 q0Var = this.b.f53370f;
            this.f53332a = 1;
            q0Var.k(this.f53333c);
            if (Unit.f87273a == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
