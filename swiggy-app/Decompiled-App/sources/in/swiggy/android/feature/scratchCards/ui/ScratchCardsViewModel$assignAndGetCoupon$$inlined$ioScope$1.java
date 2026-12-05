package in.swiggy.android.feature.scratchCards.ui;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.scratchCards.ui.ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1", f = "ScratchCardsViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50091a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f50092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1(kotlin.coroutines.d dVar, p pVar, String str) {
        super(2, dVar);
        this.f50092c = pVar;
        this.f50093d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1 scratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1 = new ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1(dVar, this.f50092c, this.f50093d);
        scratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1.b = obj;
        return scratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScratchCardsViewModel$assignAndGetCoupon$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50091a;
        p pVar = this.f50092c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.feature.scratchcards.repository.b bVar = pVar.f50127h;
            this.b = null;
            this.f50091a = 1;
            obj = bVar.a(this.f50093d, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1(pVar, (in.swiggy.android.tejas.f) obj, null), 2);
        return Unit.f87273a;
    }
}
