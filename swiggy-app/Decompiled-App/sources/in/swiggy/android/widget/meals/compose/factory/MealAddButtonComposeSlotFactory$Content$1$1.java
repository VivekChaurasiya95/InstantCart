package in.swiggy.android.widget.meals.compose.factory;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import io.reactivex.internal.operators.flowable.p;
import io.reactivex.internal.operators.flowable.z;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.meals.compose.factory.MealAddButtonComposeSlotFactory$Content$1$1", f = "MealAddButtonComposeSlotFactory.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MealAddButtonComposeSlotFactory$Content$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f74849a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MealAddButtonComposeSlotFactory$Content$1$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f74849a = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MealAddButtonComposeSlotFactory$Content$1$1(this.f74849a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MealAddButtonComposeSlotFactory$Content$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.reactivex.d zVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        g gVar = this.f74849a;
        MealEntity mealEntity = gVar.f74870a;
        in.swiggy.android.tejas.feature.deferredaction.d deferredAction = mealEntity.getDeferredAction();
        z zVar2 = null;
        in.swiggy.android.tejas.feature.deferredaction.a aVar = deferredAction instanceof in.swiggy.android.tejas.feature.deferredaction.a ? (in.swiggy.android.tejas.feature.deferredaction.a) deferredAction : null;
        if (aVar != null && Intrinsics.e(aVar.b(), mealEntity.getId())) {
            mealEntity.setDeferredAction(null);
            gVar.c();
        }
        ICartService iCartService = gVar.f74879k;
        if (!gVar.f74881m) {
            gVar.f74881m = true;
            MenuComboItem menuComboItem = gVar.f74878j;
            if (menuComboItem != null) {
                io.reactivex.d dVarSubscribeComboItemChanged = iCartService.subscribeComboItemChanged(menuComboItem.getId());
                in.swiggy.android.tejas.payment.manager.b bVar = new in.swiggy.android.tejas.payment.manager.b(new b0(28), 19);
                dVarSubscribeComboItemChanged.getClass();
                zVar = new z(dVarSubscribeComboItemChanged, bVar);
            } else {
                MenuItem menuItem = (MenuItem) CollectionsKt.p0(gVar.f74877i);
                if (menuItem != null) {
                    io.reactivex.d dVarSubscribeMenuItemChanged = iCartService.subscribeMenuItemChanged(menuItem.mId);
                    in.swiggy.android.tejas.payment.manager.b bVar2 = new in.swiggy.android.tejas.payment.manager.b(new b0(29), 20);
                    dVarSubscribeMenuItemChanged.getClass();
                    zVar2 = new z(dVarSubscribeMenuItemChanged, bVar2);
                }
                if (zVar2 == null) {
                    int i2 = io.reactivex.d.f86431a;
                    zVar = p.b;
                } else {
                    zVar = zVar2;
                }
            }
            gVar.n = (LambdaSubscriber) zVar.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new d(gVar, 1), 21), new in.swiggy.android.tejas.payment.manager.b(new f(0), 18));
        }
        return Unit.f87273a;
    }
}
