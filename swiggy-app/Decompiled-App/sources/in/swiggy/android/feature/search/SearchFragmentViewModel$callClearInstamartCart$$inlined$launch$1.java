package in.swiggy.android.feature.search;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1", f = "SearchFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50133a;
    public final /* synthetic */ v b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1 searchFragmentViewModel$callClearInstamartCart$$inlined$launch$1 = new SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1(this.b, dVar);
        searchFragmentViewModel$callClearInstamartCart$$inlined$launch$1.f50133a = obj;
        return searchFragmentViewModel$callClearInstamartCart$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragmentViewModel$callClearInstamartCart$$inlined$launch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        v vVar = this.b;
        u1 u1Var = vVar.u2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        vVar.u2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SearchFragmentViewModel$callClearInstamartCart$lambda$0$$inlined$uiScope$1(vVar, null), 2);
        return Unit.f87273a;
    }
}
