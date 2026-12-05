package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.addbutton.AddItemButtonV2Kt$AddItemButtonV2Impl$5$1", f = "AddItemButtonV2.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.addbutton.g f44076a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f44077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f44078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f44079e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(in.swiggy.android.dls.addbutton.g gVar, int i2, h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44076a = gVar;
        this.b = i2;
        this.f44077c = h1Var;
        this.f44078d = h1Var2;
        this.f44079e = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(this.f44076a, this.b, this.f44077c, this.f44078d, this.f44079e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddItemButtonV2Kt$AddItemButtonV2Impl$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Integer num = this.f44076a.f43960i != null ? new Integer(1) : null;
        h1 h1Var = this.f44077c;
        boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
        h1 h1Var2 = this.f44078d;
        int i2 = this.b;
        this.f44079e.setValue(Boolean.valueOf(zBooleanValue && num != null && i2 == num.intValue() && i2 > ((Number) h1Var2.getValue()).intValue()));
        h1Var.setValue(Boolean.FALSE);
        h1Var2.setValue(Integer.valueOf(i2));
        return Unit.f87273a;
    }
}
