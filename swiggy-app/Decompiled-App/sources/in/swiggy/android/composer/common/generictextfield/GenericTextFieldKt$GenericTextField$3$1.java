package in.swiggy.android.composer.common.generictextfield;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.input.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.android.composer.common.generictextfield.GenericTextFieldKt$GenericTextField$3$1", f = "GenericTextField.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GenericTextFieldKt$GenericTextField$3$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f37684a;
    public final /* synthetic */ in.swiggy.android.composer.common.generictextfield.data.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTextFieldKt$GenericTextField$3$1(h1 h1Var, in.swiggy.android.composer.common.generictextfield.data.a aVar, d dVar) {
        super(2, dVar);
        this.f37684a = h1Var;
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GenericTextFieldKt$GenericTextField$3$1(this.f37684a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GenericTextFieldKt$GenericTextField$3$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.f37684a;
        h1Var.setValue(y.b((y) h1Var.getValue(), this.b.f37691a, 0L, 6));
        return Unit.f87273a;
    }
}
