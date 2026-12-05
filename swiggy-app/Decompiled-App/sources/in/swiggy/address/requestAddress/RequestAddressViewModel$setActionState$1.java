package in.swiggy.address.requestAddress;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.requestAddress.RequestAddressViewModel$setActionState$1", f = "RequestAddressViewModel.kt", l = {153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RequestAddressViewModel$setActionState$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28367a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.requestAddress.navigation.d f28368c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestAddressViewModel$setActionState$1(b bVar, in.swiggy.address.requestAddress.navigation.d dVar, d dVar2) {
        super(2, dVar2);
        this.b = bVar;
        this.f28368c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RequestAddressViewModel$setActionState$1(this.b, this.f28368c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RequestAddressViewModel$setActionState$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28367a;
        if (i2 == 0) {
            l.b(obj);
            j0 j0Var = this.b.f28378g;
            this.f28367a = 1;
            if (j0Var.emit(this.f28368c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
