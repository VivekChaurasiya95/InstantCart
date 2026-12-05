package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1", f = "SaveShoppingListViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53151a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f53152c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1(kotlin.coroutines.d dVar, j jVar) {
        super(2, dVar);
        this.f53152c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1 saveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1 = new SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1(dVar, this.f53152c);
        saveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1.b = obj;
        return saveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53151a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f53151a = 1;
            if (n.l(50L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f53152c.y.f(false);
        return Unit.f87273a;
    }
}
