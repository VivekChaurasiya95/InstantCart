package in.swiggy.android.imCart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$2", f = "InstamartCartImpl.kt", l = {675}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$syncUpdateCartOps$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51981a;
    public final /* synthetic */ b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.i f51982c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$syncUpdateCartOps$2(b0 b0Var, in.swiggy.android.imCart.operations.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b0Var;
        this.f51982c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$syncUpdateCartOps$2(this.b, this.f51982c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$syncUpdateCartOps$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51981a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.j0 j0Var = this.b.C;
            in.swiggy.android.imCart.operations.j jVar = new in.swiggy.android.imCart.operations.j(this.f51982c, false);
            this.f51981a = 1;
            if (j0Var.emit(jVar, this) == coroutineSingletons) {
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
