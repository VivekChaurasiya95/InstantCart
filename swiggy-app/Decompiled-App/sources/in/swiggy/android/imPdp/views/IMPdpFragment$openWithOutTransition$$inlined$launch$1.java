package in.swiggy.android.imPdp.views;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$openWithOutTransition$$inlined$launch$1", f = "IMPdpFragment.kt", l = {156, 158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpFragment$openWithOutTransition$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53013a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f53014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$openWithOutTransition$$inlined$launch$1(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53014c = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpFragment$openWithOutTransition$$inlined$launch$1 iMPdpFragment$openWithOutTransition$$inlined$launch$1 = new IMPdpFragment$openWithOutTransition$$inlined$launch$1(this.f53014c, dVar);
        iMPdpFragment$openWithOutTransition$$inlined$launch$1.b = obj;
        return iMPdpFragment$openWithOutTransition$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$openWithOutTransition$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (kotlinx.coroutines.n.l(150, r8) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f53013a;
        IMPdpFragment iMPdpFragment = this.f53014c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            i2 = 0;
            this.f53015d = 0;
            this.f53013a = 1;
            if (n.l(50L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            i2 = this.f53015d;
            kotlin.l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).S3();
        return Unit.f87273a;
        IMPdpFragment.A1(iMPdpFragment, true);
        this.b = null;
        this.f53015d = i2;
        this.f53013a = 2;
    }
}
