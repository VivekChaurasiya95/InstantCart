package in.swiggy.address.formV2.ui.common;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.common.AddressFormTextFieldKt$AddressFormTextField$2$1", f = "AddressFormTextField.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFormTextFieldKt$AddressFormTextField$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a f28206a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f28207c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFormTextFieldKt$AddressFormTextField$2$1(in.swiggy.address.formV2.statemanagers.common.a aVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28206a = aVar;
        this.b = h1Var;
        this.f28207c = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFormTextFieldKt$AddressFormTextField$2$1(this.f28206a, this.b, this.f28207c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFormTextFieldKt$AddressFormTextField$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        int length = ((Boolean) this.f28207c.getValue()).booleanValue() ? this.f28206a.f27961a.length() : 0;
        h1 h1Var = this.b;
        h1Var.setValue(y.a((y) h1Var.getValue(), null, j.e(length, length), 5));
        return Unit.f87273a;
    }
}
