package in.swiggy.address.v5.ui;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.AddressFlowKt$AddressFlow$3$1$1", f = "AddressFlow.kt", l = {152}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFlowKt$AddressFlow$3$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28996a;
    public final /* synthetic */ in.swiggy.address.v5.actionHandler.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f28997c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFlowKt$AddressFlow$3$1$1(in.swiggy.address.v5.actionHandler.a aVar, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f28997c = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFlowKt$AddressFlow$3$1$1(this.b, this.f28997c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFlowKt$AddressFlow$3$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28996a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            AddressFlowKt$AddressFlow$3$1$1$invokeSuspend$$inlined$ioWith$1 addressFlowKt$AddressFlow$3$1$1$invokeSuspend$$inlined$ioWith$1 = new AddressFlowKt$AddressFlow$3$1$1$invokeSuspend$$inlined$ioWith$1(2, null);
            this.f28996a = 1;
            if (kotlinx.coroutines.n.D(coroutineContextI, addressFlowKt$AddressFlow$3$1$1$invokeSuspend$$inlined$ioWith$1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B(this.f28997c);
        in.swiggy.address.v5.actionHandler.a aVar = this.b;
        aVar.getClass();
        aVar.f28941a.d4(bVarB);
        return Unit.f87273a;
    }
}
