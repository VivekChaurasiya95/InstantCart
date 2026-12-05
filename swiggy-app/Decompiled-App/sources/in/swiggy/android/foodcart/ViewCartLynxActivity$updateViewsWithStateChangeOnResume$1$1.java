package in.swiggy.android.foodcart;

import androidx.databinding.ObservableField;
import in.swiggy.android.swiggylynx.ui.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1", f = "ViewCartLynxActivity.kt", l = {714}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51121a;
    public final /* synthetic */ ViewCartLynxActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1(ViewCartLynxActivity viewCartLynxActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = viewCartLynxActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewCartLynxActivity$updateViewsWithStateChangeOnResume$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51121a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f51121a = 1;
            if (n.l(300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ObservableField observableField = ViewCartLynxActivity.x1;
        w.l(this.b.S0().F2, false, false);
        return Unit.f87273a;
    }
}
