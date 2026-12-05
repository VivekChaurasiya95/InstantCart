package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1", f = "ComposeDishToMenuNavigationUseCase.kt", l = {69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33880a;
    public final /* synthetic */ l1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItemV2Entity f33881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1(l1 l1Var, MenuItemV2Entity menuItemV2Entity, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = l1Var;
        this.f33881c = menuItemV2Entity;
        this.f33882d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1(this.b, this.f33881c, this.f33882d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeDishToMenuNavigationUseCase$handleMenuCartItemNavigation$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33880a;
        l1 l1Var = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                IFeatureFlags iFeatureFlags = l1Var.f35173c;
                iFeatureFlags.getClass();
                long jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(500L, ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM), iFeatureFlags.getValue("delay_srp_to_menu"));
                this.f33880a = 1;
                if (kotlinx.coroutines.n.l(jU, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            Object obj2 = this.f33881c.getData().getRestaurant().requestContexts;
            if (obj2 == null) {
                obj2 = EmptyList.f87280a;
            }
            l1Var.f35175e.invoke(this.f33882d, kotlin.collections.p0.e(new Pair("restaurant_request_context", obj2)));
            l1Var.f35178h = false;
            return Unit.f87273a;
        } catch (Throwable th) {
            l1Var.f35178h = false;
            throw th;
        }
    }
}
