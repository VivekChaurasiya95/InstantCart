package in.swiggy.android.feature.scratchCards.ui;

import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.scratchcards.ScratchCardUpdatePayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.scratchCards.ui.ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1", f = "ScratchCardsViewModel.kt", l = {571}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50096a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1(String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScratchCardsViewModel$sendPortalUIUpdateCallback$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50096a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j0 j0Var = in.swiggy.android.commons.rxjava.e.f31918a;
            ScratchCardUpdatePayload scratchCardUpdatePayload = new ScratchCardUpdatePayload(this.b);
            this.f50096a = 1;
            Object objEmit = in.swiggy.android.commons.rxjava.e.f31918a.emit(scratchCardUpdatePayload, this);
            if (objEmit != coroutineSingletons) {
                objEmit = Unit.f87273a;
            }
            if (objEmit == coroutineSingletons) {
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
