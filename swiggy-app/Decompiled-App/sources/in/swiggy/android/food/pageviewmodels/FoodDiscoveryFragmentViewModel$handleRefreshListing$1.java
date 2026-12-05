package in.swiggy.android.food.pageviewmodels;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$handleRefreshListing$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {3863}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$handleRefreshListing$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50858a;
    public final /* synthetic */ y b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$handleRefreshListing$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$handleRefreshListing$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$handleRefreshListing$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50858a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f50858a = 1;
            if (kotlinx.coroutines.n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        y yVar = this.b;
        if (yVar.z4) {
            y.y6(yVar, RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE);
            in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVarW4.a(in.swiggy.android.overlay.data.f.f61264a, false);
        }
        yVar.H6(ComposeSessionReplayConstants.CSS.AUTO);
        return Unit.f87273a;
    }
}
