package in.swiggy.android.searchresults;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1", f = "SearchResultVMProvider.kt", l = {159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63889a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f63890c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63890c = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1 searchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1 = new SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1(this.f63890c, dVar);
        searchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1.b = obj;
        return searchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63889a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o0 o0Var = this.f63890c;
            in.swiggy.android.tejas.im.feature.g gVar = o0Var.g1;
            if (gVar == null) {
                Intrinsics.l("instamartManager");
                throw null;
            }
            kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n(gVar.b(), in.swiggy.android.commons.utils.f.b().R0()), new SearchResultVMProvider$callGetIMCartApi$1$1$1(3, null), 1);
            m0 m0Var = new m0(o0Var, 1);
            this.b = null;
            this.f63889a = 1;
            if (nVar.collect(m0Var, this) == coroutineSingletons) {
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
