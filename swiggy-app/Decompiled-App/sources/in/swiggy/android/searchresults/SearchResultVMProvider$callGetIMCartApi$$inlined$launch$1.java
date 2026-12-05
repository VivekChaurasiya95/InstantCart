package in.swiggy.android.searchresults;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1", f = "SearchResultVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63887a;
    public final /* synthetic */ o0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1 searchResultVMProvider$callGetIMCartApi$$inlined$launch$1 = new SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1(this.b, dVar);
        searchResultVMProvider$callGetIMCartApi$$inlined$launch$1.f63887a = obj;
        return searchResultVMProvider$callGetIMCartApi$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$callGetIMCartApi$$inlined$launch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.b;
        u1 u1Var = o0Var.D2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        o0Var.D2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SearchResultVMProvider$callGetIMCartApi$lambda$0$$inlined$uiScope$1(o0Var, null), 2);
        return Unit.f87273a;
    }
}
