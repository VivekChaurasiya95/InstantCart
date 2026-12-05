package in.swiggy.android.discovery.usecases;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1", f = "DishToMenuNavigationUsecase.kt", l = {86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f42705a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItemV2Entity f42706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f42707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1(MenuItemV2Entity menuItemV2Entity, w0 w0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42706c = menuItemV2Entity;
        this.f42707d = w0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1(this.f42706c, this.f42707d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        w0 w0Var = this.f42707d;
        MenuItemV2Entity menuItemV2Entity = this.f42706c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Object obj2 = menuItemV2Entity.getData().getRestaurant().requestContexts;
            if (obj2 == null) {
                obj2 = EmptyList.f87280a;
            }
            HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj2));
            IFeatureFlags iFeatureFlags = w0Var.b;
            iFeatureFlags.getClass();
            long jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(500L, ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM), iFeatureFlags.getValue("delay_srp_to_menu"));
            this.f42705a = mapE;
            this.b = 1;
            if (kotlinx.coroutines.n.l(jU, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            map = mapE;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = this.f42705a;
            kotlin.l.b(obj);
        }
        w0Var.f(menuItemV2Entity.getDeeplink(), map);
        return Unit.f87273a;
    }
}
