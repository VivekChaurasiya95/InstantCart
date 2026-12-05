package in.swiggy.android.instamart.crosssell.core;

import in.swiggy.android.imCart.p;
import in.swiggy.android.imCart.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$handleCrossSellOps$2", f = "IMCrossSellCoordinator.kt", l = {120}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellCoordinator$handleCrossSellOps$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53454a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f53456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellCoordinator$handleCrossSellOps$2(e eVar, String str, q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f53455c = str;
        this.f53456d = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellCoordinator$handleCrossSellOps$2(this.b, this.f53455c, this.f53456d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellCoordinator$handleCrossSellOps$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53454a;
        if (i2 == 0) {
            l.b(obj);
            p pVar = (p) this.f53456d;
            String str = pVar.f52434a;
            Boolean bool = Boolean.TRUE;
            String str2 = pVar.f52435c;
            String str3 = pVar.f52436d;
            String str4 = pVar.f52437e;
            this.f53454a = 1;
            if (e.e(this.b, this.f53455c, str, bool, str2, str3, str4, false, null, this, 768) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
