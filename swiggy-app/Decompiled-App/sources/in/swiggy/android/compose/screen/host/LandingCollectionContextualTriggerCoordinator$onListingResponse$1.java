package in.swiggy.android.compose.screen.host;

import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionContextualTriggerCoordinator$onListingResponse$1", f = "LandingCollectionContextualTriggerCoordinator.kt", l = {62}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionContextualTriggerCoordinator$onListingResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33978a;
    public final /* synthetic */ androidx.profileinstaller.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ContextualTrigger f33979c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionContextualTriggerCoordinator$onListingResponse$1(androidx.profileinstaller.a aVar, ContextualTrigger contextualTrigger, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f33979c = contextualTrigger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionContextualTriggerCoordinator$onListingResponse$1(this.b, this.f33979c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionContextualTriggerCoordinator$onListingResponse$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33978a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f33978a = 1;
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
        androidx.profileinstaller.a aVar = this.b;
        ((in.swiggy.android.contextualtriggerkit.interfaces.a) aVar.f11312e).j(this.f33979c);
        in.swiggy.android.contextualtriggerkit.models.a aVar2 = (in.swiggy.android.contextualtriggerkit.models.a) ((in.swiggy.android.contextualtriggerkit.interfaces.a) aVar.f11312e).a().b;
        if (aVar2 == null) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) aVar.f11314g;
        s5 s5Var = new s5(aVar2, (aVar2.w || aVar.f11310c) ? LandingCollectionContextualTriggerPresentation.Collapsed : LandingCollectionContextualTriggerPresentation.Expanded);
        q0Var.getClass();
        q0Var.l(null, s5Var);
        return Unit.f87273a;
    }
}
