package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryLandingUseCase$showDynamicWidget$1", f = "DiscoveryLandingUseCase.kt", l = {870}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryLandingUseCase$showDynamicWidget$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42637a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f42638c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryLandingUseCase$showDynamicWidget$1(y yVar, BusinessLine businessLine, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f42638c = businessLine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryLandingUseCase$showDynamicWidget$1(this.b, this.f42638c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryLandingUseCase$showDynamicWidget$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y yVar = this.b;
        in.swiggy.android.overlay.handler.b bVar = yVar.f43017i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42637a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!yVar.i4()) {
                in.swiggy.android.feature.home.c cVar = yVar.X;
                if (cVar != null) {
                    String strS = yVar.f43012d.s();
                    bVar.getClass();
                    int iC = bVar.c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                    this.f42637a = 1;
                    obj = in.swiggy.android.feature.home.c.n(cVar, strS, 1, iC, this.f42638c, false, this, 16);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                yVar.Z1 = false;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        yVar.Z1 = false;
        return Unit.f87273a;
    }
}
