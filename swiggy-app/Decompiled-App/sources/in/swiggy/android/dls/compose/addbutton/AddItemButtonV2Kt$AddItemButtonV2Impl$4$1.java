package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.addbutton.AddItemButtonV2Kt$AddItemButtonV2Impl$4$1", f = "AddItemButtonV2.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class AddItemButtonV2Kt$AddItemButtonV2Impl$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44074a;
    public final /* synthetic */ androidx.compose.ui.focus.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f44075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(int i2, h1 h1Var, androidx.compose.ui.focus.r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44074a = i2;
        this.b = rVar;
        this.f44075c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        androidx.compose.ui.focus.r rVar = this.b;
        return new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(this.f44074a, this.f44075c, rVar, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddItemButtonV2Kt$AddItemButtonV2Impl$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        h1 h1Var = this.f44075c;
        if (((Boolean) h1Var.getValue()).booleanValue() && this.f44074a == 0) {
            androidx.compose.ui.focus.r.a(this.b);
            h1Var.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}
