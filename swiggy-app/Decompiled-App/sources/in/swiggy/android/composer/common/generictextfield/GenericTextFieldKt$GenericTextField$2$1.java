package in.swiggy.android.composer.common.generictextfield;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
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
@c(c = "in.swiggy.android.composer.common.generictextfield.GenericTextFieldKt$GenericTextField$2$1", f = "GenericTextField.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GenericTextFieldKt$GenericTextField$2$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.common.generictextfield.data.a f37682a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37683c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTextFieldKt$GenericTextField$2$1(in.swiggy.android.composer.common.generictextfield.data.a aVar, h1 h1Var, h1 h1Var2, d dVar) {
        super(2, dVar);
        this.f37682a = aVar;
        this.b = h1Var;
        this.f37683c = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GenericTextFieldKt$GenericTextField$2$1(this.f37682a, this.b, this.f37683c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GenericTextFieldKt$GenericTextField$2$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        int length = ((Boolean) this.f37683c.getValue()).booleanValue() ? this.f37682a.f37691a.length() : 0;
        h1 h1Var = this.b;
        h1Var.setValue(y.a((y) h1Var.getValue(), null, j.e(length, length), 5));
        return Unit.f87273a;
    }
}
