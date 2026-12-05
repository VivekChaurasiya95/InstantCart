package in.swiggy.android.feature.scratchCards.ui;

import in.swiggy.android.tejas.feature.scratchcards.model.y;
import in.swiggy.android.tejas.feature.scratchcards.model.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.scratchCards.ui.ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1", f = "ScratchCardsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50101a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f50102c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1(p pVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f50102c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1 scratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1 = new ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1(this.f50102c, this.b, dVar);
        scratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1.f50101a = obj;
        return scratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScratchCardsViewModel$unlockCouponOffer$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.f fVar = this.b;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            y yVarA = ((z) ((in.swiggy.android.tejas.h) fVar).c()).a();
            if (yVarA != null) {
                this.f50102c.f50129j.a(yVarA.k(), yVarA.l());
            }
        } else if (!(fVar instanceof in.swiggy.android.tejas.g)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        return Unit.f87273a;
    }
}
