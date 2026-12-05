package in.swiggy.android.searchresults;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$onCrossSellOpsTriggered$1", f = "SearchResultVMProvider.kt", l = {4781}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$onCrossSellOpsTriggered$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63914a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.q f63915c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$onCrossSellOpsTriggered$1(o0 o0Var, in.swiggy.android.imCart.q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f63915c = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultVMProvider$onCrossSellOpsTriggered$1(this.b, this.f63915c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$onCrossSellOpsTriggered$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63914a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o0 o0Var = this.b;
            dagger.a aVar = o0Var.j2;
            if (aVar == null) {
                Intrinsics.l("crossSellItemHandler");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            ArrayList arrayList = o0Var.f63529j;
            HashMap mapO4 = o0Var.O4();
            ArrayList arrayListW4 = o0Var.w4();
            this.f63914a = 1;
            if (((in.swiggy.android.mxn.instamart.crossitems.b) obj2).d(this.f63915c, arrayList, mapO4, arrayListW4, false, null, this) == coroutineSingletons) {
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
