package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$loadCombinedData$2", f = "DoDigitalMenuViewModel.kt", l = {741}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$loadCombinedData$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46339a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f46341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$loadCombinedData$2(e0 e0Var, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f46340c = str;
        this.f46341d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$loadCombinedData$2(this.b, this.f46340c, this.f46341d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$loadCombinedData$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.dodigitalmenu.lda.d dVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46339a;
        Boolean bool = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e0 e0Var = this.b;
            e0Var.q2.f(false);
            e0Var.m2.f(false);
            e0Var.n4().p.f(false);
            in.swiggy.android.dodigitalmenu.usecase.h hVar = e0Var.f46394d;
            l lVar = e0Var.h3;
            if (lVar != null && (dVar = lVar.f46438f) != null) {
                bool = dVar.s;
            }
            kotlinx.coroutines.flow.z zVarA = hVar.a(bool, this.f46340c, this.f46341d);
            d0 d0Var = new d0(e0Var, 0);
            this.f46339a = 1;
            if (zVarA.collect(d0Var, this) == coroutineSingletons) {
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
