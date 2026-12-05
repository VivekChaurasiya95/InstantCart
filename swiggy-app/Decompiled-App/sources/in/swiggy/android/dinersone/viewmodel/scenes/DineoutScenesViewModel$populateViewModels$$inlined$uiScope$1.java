package in.swiggy.android.dinersone.viewmodel.scenes;

import in.swiggy.android.discovery.viewmodels.o;
import in.swiggy.android.tejas.feature.listing.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1", f = "DineoutScenesViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41601a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f41602c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1(kotlin.coroutines.d dVar, i iVar, l lVar) {
        super(2, dVar);
        this.b = iVar;
        this.f41602c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1 dineoutScenesViewModel$populateViewModels$$inlined$uiScope$1 = new DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1(dVar, this.b, this.f41602c);
        dineoutScenesViewModel$populateViewModels$$inlined$uiScope$1.f41601a = obj;
        return dineoutScenesViewModel$populateViewModels$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        i iVar = this.b;
        if (iVar.f41621f.b()) {
            o oVar = (o) iVar.i3.getF87262a();
            String strH = this.f41602c.h();
            if (strH == null) {
                oVar.getClass();
            } else {
                oVar.f43283h = strH;
            }
        }
        iVar.w2.f(false);
        return Unit.f87273a;
    }
}
