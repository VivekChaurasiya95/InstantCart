package in.swiggy.android.food.pageviewmodels;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {6010}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50855a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ListingMenuItem f50856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1(y yVar, ListingMenuItem listingMenuItem, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f50856c = listingMenuItem;
        this.f50857d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1(this.b, this.f50856c, this.f50857d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50855a;
        y yVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            IFeatureFlags iFeatureFlags = yVar.f50971j;
            iFeatureFlags.getClass();
            long jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(500L, ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM), iFeatureFlags.getValue("delay_srp_to_menu"));
            this.f50855a = 1;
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
        int i3 = y.B6;
        Object obj2 = this.f50856c.getRestaurant().requestContexts;
        if (obj2 == null) {
            obj2 = EmptyList.f87280a;
        }
        yVar.I().c(p0.e(new Pair("restaurant_request_context", obj2)), "deeplink", this.f50857d);
        yVar.b2 = false;
        return Unit.f87273a;
    }
}
