package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1", f = "ShoppingListSearchViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53184a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f53185c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53185c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1 shoppingListSearchViewModel$loadLanding$$inlined$ioScope$1 = new ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1(this.f53185c, dVar);
        shoppingListSearchViewModel$loadLanding$$inlined$ioScope$1.b = obj;
        return shoppingListSearchViewModel$loadLanding$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53184a;
        if (i2 == 0) {
            l.b(obj);
            j jVar = this.f53185c;
            dagger.a aVar = jVar.f53286f;
            if (aVar == null) {
                Intrinsics.l("stateManager");
                throw null;
            }
            in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f fVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f) aVar.get();
            ArrayList arrayList = (ArrayList) jVar.s.getF87262a();
            this.b = null;
            this.f53184a = 1;
            if (fVar.d(arrayList, this) == coroutineSingletons) {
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
