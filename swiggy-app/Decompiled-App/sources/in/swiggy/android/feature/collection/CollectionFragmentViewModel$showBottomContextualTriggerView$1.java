package in.swiggy.android.feature.collection;

import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragmentViewModel$showBottomContextualTriggerView$1", f = "CollectionFragmentViewModel.kt", l = {4031}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CollectionFragmentViewModel$showBottomContextualTriggerView$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47994a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f47995c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionFragmentViewModel$showBottomContextualTriggerView$1(List list, k0 k0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f47995c = k0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CollectionFragmentViewModel$showBottomContextualTriggerView$1(this.b, this.f47995c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionFragmentViewModel$showBottomContextualTriggerView$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeConfig homeConfig;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47994a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f47994a = 1;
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
        List list = this.b;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof ContextualTrigger));
            homeConfig = (HomeConfig) next;
        } else {
            homeConfig = null;
        }
        ContextualTrigger contextualTrigger = homeConfig instanceof ContextualTrigger ? (ContextualTrigger) homeConfig : null;
        if (contextualTrigger == null) {
            return Unit.f87273a;
        }
        k0 k0Var = this.f47995c;
        ((in.swiggy.android.contextualtriggerkit.interfaces.a) k0Var.k7.getF87262a()).j(contextualTrigger);
        k0Var.u7.f(true);
        return Unit.f87273a;
    }
}
