package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import in.swiggy.android.imshoppinglist.shoppingListV2.listing.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$sendEvent$1", f = "ShoppingListV2FragmentViewModel.kt", l = {748}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListV2FragmentViewModel$sendEvent$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53114a;
    public final /* synthetic */ ShoppingListV2FragmentViewModel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f53115c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2FragmentViewModel$sendEvent$1(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = shoppingListV2FragmentViewModel;
        this.f53115c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListV2FragmentViewModel$sendEvent$1(this.b, this.f53115c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2FragmentViewModel$sendEvent$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53114a;
        if (i2 == 0) {
            l.b(obj);
            j0 j0Var = this.b.W;
            in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(this.f53115c);
            this.f53114a = 1;
            if (j0Var.emit(lVar, this) == coroutineSingletons) {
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
