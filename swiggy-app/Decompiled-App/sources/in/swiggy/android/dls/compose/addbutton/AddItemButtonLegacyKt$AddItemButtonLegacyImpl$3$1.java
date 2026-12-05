package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.addbutton.AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1", f = "AddItemButtonLegacy.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f44065a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f44066c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1(int i2, h1 h1Var, androidx.compose.ui.focus.r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44065a = h1Var;
        this.b = i2;
        this.f44066c = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1(this.b, this.f44065a, this.f44066c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        h1 h1Var = this.f44065a;
        if (!((Boolean) h1Var.getValue()).booleanValue()) {
            if (this.b > 0) {
                androidx.compose.ui.focus.r.a(this.f44066c);
            }
            h1Var.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
