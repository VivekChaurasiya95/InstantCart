package in.swiggy.address.formV2.ui;

import androidx.compose.material.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.ui.AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1", f = "AddressFormInitialScrollHandler.kt", l = {125}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28129a;
    public final /* synthetic */ kotlinx.coroutines.flow.g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f28130c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1(kotlinx.coroutines.flow.g0 g0Var, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g0Var;
        this.f28130c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1(this.b, this.f28130c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28129a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k0 k0Var = new k0(this.f28130c, 4);
            this.f28129a = 1;
            if (this.b.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
