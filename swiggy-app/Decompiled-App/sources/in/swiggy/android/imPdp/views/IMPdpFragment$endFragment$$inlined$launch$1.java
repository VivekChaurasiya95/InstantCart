package in.swiggy.android.imPdp.views;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$endFragment$$inlined$launch$1", f = "IMPdpFragment.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpFragment$endFragment$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52989a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$LongRef f52990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f52991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$endFragment$$inlined$launch$1(kotlin.coroutines.d dVar, Ref$LongRef ref$LongRef, IMPdpFragment iMPdpFragment) {
        super(2, dVar);
        this.f52990c = ref$LongRef;
        this.f52991d = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpFragment$endFragment$$inlined$launch$1 iMPdpFragment$endFragment$$inlined$launch$1 = new IMPdpFragment$endFragment$$inlined$launch$1(dVar, this.f52990c, this.f52991d);
        iMPdpFragment$endFragment$$inlined$launch$1.b = obj;
        return iMPdpFragment$endFragment$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$endFragment$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52989a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            long j2 = this.f52990c.f87428a + 80;
            this.b = null;
            this.f52989a = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        FragmentActivity activity = this.f52991d.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.f87273a;
    }
}
