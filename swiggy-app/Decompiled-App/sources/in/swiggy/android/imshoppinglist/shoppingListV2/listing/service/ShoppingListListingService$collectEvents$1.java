package in.swiggy.android.imshoppinglist.shoppingListV2.listing.service;

import androidx.work.impl.model.p;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.ShoppingListListingService$collectEvents$1", f = "ShoppingListListingService.kt", l = {230}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListListingService$collectEvents$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53139a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f53140c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListListingService$collectEvents$1(g0 g0Var, b bVar, d dVar) {
        super(2, dVar);
        this.b = g0Var;
        this.f53140c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ShoppingListListingService$collectEvents$1(this.b, this.f53140c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListListingService$collectEvents$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53139a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(this.f53140c, 5);
            this.f53139a = 1;
            if (this.b.collect(dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
