package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1", f = "DoDigitalMenuViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46343a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f46344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1(e0 e0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46344c = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1 doDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1 = new DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1(this.f46344c, dVar);
        doDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1.b = obj;
        return doDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$observePinDataSignals$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46343a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e0 e0Var = this.f46344c;
            kotlinx.coroutines.flow.b bVar = ((in.swiggy.android.swiggylynx.plugin.dinersCart.a) e0Var.q.get()).b;
            d0 d0Var = new d0(e0Var, 2);
            this.b = null;
            this.f46343a = 1;
            if (bVar.collect(d0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
