package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchMoreFilterChipKt$SearchMoreFilterChip$2$1", f = "SearchMoreFilterChip.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchMoreFilterChipKt$SearchMoreFilterChip$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f36632a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36633c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMoreFilterChipKt$SearchMoreFilterChip$2$1(h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36632a = h1Var;
        this.b = h1Var2;
        this.f36633c = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchMoreFilterChipKt$SearchMoreFilterChip$2$1(this.f36632a, this.b, this.f36633c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchMoreFilterChipKt$SearchMoreFilterChip$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (((Boolean) this.f36632a.getValue()).booleanValue() && ((Boolean) ((Function0) this.b.getValue()).invoke()).booleanValue()) {
            h1 h1Var = this.f36633c;
            Function0 function0 = (Function0) h1Var.getValue();
            h1Var.setValue(null);
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.f87273a;
    }
}
