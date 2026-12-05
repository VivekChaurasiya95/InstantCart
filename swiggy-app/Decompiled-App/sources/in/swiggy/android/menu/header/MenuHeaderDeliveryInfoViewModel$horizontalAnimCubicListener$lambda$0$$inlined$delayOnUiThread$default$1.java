package in.swiggy.android.menu.header;

import androidx.databinding.ObservableField;
import com.payu.threedsui.constants.UIConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1", f = "MenuHeaderDeliveryInfoViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55813a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f55814c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f55814c = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1 menuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1 = new MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1(this.f55814c, dVar);
        menuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1.b = obj;
        return menuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderDeliveryInfoViewModel$horizontalAnimCubicListener$lambda$0$$inlined$delayOnUiThread$default$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55813a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f55813a = 1;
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
        t tVar = this.f55814c;
        tVar.G.f(false);
        boolean z = tVar.L;
        ObservableField observableField = tVar.Q;
        if (z) {
            observableField.f(tVar.Y3().getString(in.swiggy.android.menu.h.ntr_rtr_switch_to_faster_outlet));
        } else {
            observableField.f(tVar.Y3().getString(in.swiggy.android.menu.h.switch_to_faster_outlet));
        }
        tVar.U.f(true);
        return Unit.f87273a;
    }
}
