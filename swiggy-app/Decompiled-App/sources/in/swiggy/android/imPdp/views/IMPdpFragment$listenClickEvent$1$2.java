package in.swiggy.android.imPdp.views;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$listenClickEvent$1$2", f = "IMPdpFragment.kt", l = {417}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragment$listenClickEvent$1$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53000a;
    public final /* synthetic */ Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f53001c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$listenClickEvent$1$2(Integer num, IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = num;
        this.f53001c = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragment$listenClickEvent$1$2(this.b, this.f53001c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$listenClickEvent$1$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53000a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f53000a = 1;
            if (n.l(20L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        int iIntValue = this.b.intValue() - 1;
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        IMPdpFragment iMPdpFragment = this.f53001c;
        iMPdpFragment.Z1 = true;
        iMPdpFragment.a2 = false;
        ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).F.y0(iIntValue);
        return Unit.f87273a;
    }
}
