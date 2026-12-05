package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1", f = "IMPdpItemViewModel.kt", l = {161}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52802a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f52803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f52804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1(kotlin.coroutines.d dVar, u uVar, String str) {
        super(2, dVar);
        this.f52803c = uVar;
        this.f52804d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1 iMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1 = new IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1(dVar, this.f52803c, this.f52804d);
        iMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1.b = obj;
        return iMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u uVar = this.f52803c;
        Lazy lazy = uVar.T1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52802a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String strL = in.swiggy.android.commons.utils.contextservice.c.l(uVar.f52938g, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), this.f52804d, BusinessLine.Instamart, 48);
            in.swiggy.android.services.f fVar = uVar.v;
            if (fVar == null) {
                Intrinsics.l("imageDownLoadOnlyService");
                throw null;
            }
            n nVar = uVar.T4;
            this.b = null;
            this.f52802a = 1;
            if (fVar.a(strL, nVar, this) == coroutineSingletons) {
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
