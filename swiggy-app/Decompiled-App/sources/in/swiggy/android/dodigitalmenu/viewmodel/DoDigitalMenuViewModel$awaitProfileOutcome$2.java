package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.curation.TasteProfileOutcome;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$awaitProfileOutcome$2", f = "DoDigitalMenuViewModel.kt", l = {2197}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/dodigitalmenu/curation/TasteProfileOutcome;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/dodigitalmenu/curation/TasteProfileOutcome;"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$awaitProfileOutcome$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super TasteProfileOutcome>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46325a;
    public final /* synthetic */ e0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$awaitProfileOutcome$2(e0 e0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$awaitProfileOutcome$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$awaitProfileOutcome$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46325a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.dodigitalmenu.curation.r rVarS4 = this.b.s4();
        this.f46325a = 1;
        Enum enumC = rVarS4.c(this);
        return enumC == coroutineSingletons ? coroutineSingletons : enumC;
    }
}
