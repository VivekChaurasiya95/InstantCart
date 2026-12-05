package in.swiggy.android.feature.dineout.loyalty;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.loyalty.DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1", f = "DineoutLoyaltyUseCase.kt", l = {112}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48523a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutLoyaltyUseCase$showDineoutLoyaltyHeaderThinStrip$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48523a;
        if (i2 == 0) {
            l.b(obj);
            this.f48523a = 1;
            if (n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        Boolean bool = Boolean.FALSE;
        d dVar = this.b;
        dVar.o = bool;
        RecyclerView recyclerView = (RecyclerView) dVar.f48542m.get();
        if (recyclerView != null) {
            dVar.c(recyclerView, 0, true);
        }
        return Unit.f87273a;
    }
}
