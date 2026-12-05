package in.swiggy.android.imPdp.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1", f = "IMPdpItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52815a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f52816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f52817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f52818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, boolean z, u uVar, in.swiggy.android.tejas.f fVar, boolean z2) {
        super(2, dVar);
        this.b = z;
        this.f52816c = uVar;
        this.f52817d = fVar;
        this.f52818e = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1 iMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1 = new IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f52816c, this.f52817d, this.f52818e);
        iMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1.f52815a = obj;
        return iMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$makeAPICall$lambda$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = this.b;
        boolean z2 = this.f52818e;
        in.swiggy.android.tejas.f fVar = this.f52817d;
        u uVar = this.f52816c;
        if (z && uVar.P4) {
            uVar.O4 = new g0(fVar, z2);
        } else {
            uVar.x4(fVar, z2);
        }
        return Unit.f87273a;
    }
}
