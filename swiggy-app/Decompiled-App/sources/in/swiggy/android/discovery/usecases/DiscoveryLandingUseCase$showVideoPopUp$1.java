package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryLandingUseCase$showVideoPopUp$1", f = "DiscoveryLandingUseCase.kt", l = {884, 887}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryLandingUseCase$showVideoPopUp$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f42644a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f42645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f42646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryLandingUseCase$showVideoPopUp$1(y yVar, BusinessLine businessLine, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42645c = yVar;
        this.f42646d = businessLine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryLandingUseCase$showVideoPopUp$1(this.f42645c, this.f42646d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryLandingUseCase$showVideoPopUp$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        y yVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        y yVar2 = this.f42645c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (yVar2.X == null) {
                this.b = 1;
                if (kotlinx.coroutines.n.l(500L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            yVar.a2 = zBooleanValue;
            yVar2.Z1 = false;
            return Unit.f87273a;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yVar = this.f42644a;
            kotlin.l.b(obj);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        yVar.a2 = zBooleanValue;
        yVar2.Z1 = false;
        return Unit.f87273a;
        in.swiggy.android.feature.home.c cVar = yVar2.X;
        if (cVar != null) {
            boolean zI4 = yVar2.i4();
            int iC = yVar2.f43017i.c(OverlayType.FLOATING_VIDEO_OVERLAY);
            this.f42644a = yVar2;
            this.b = 2;
            obj = cVar.p(zI4, iC, this.f42646d, this);
            if (obj != coroutineSingletons) {
                yVar = yVar2;
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
            return coroutineSingletons;
        }
        zBooleanValue = false;
        yVar = yVar2;
        yVar.a2 = zBooleanValue;
        yVar2.Z1 = false;
        return Unit.f87273a;
    }
}
