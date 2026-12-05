package in.swiggy.android.search.query.compose;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.search.query.compose.SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1", f = "SearchQueryField.kt", l = {328}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1 extends RestrictedSuspendLambda implements Function2<g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f63435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f63436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1(h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63436d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1 searchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1 = new SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1(this.f63436d, dVar);
        searchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1.f63435c = obj;
        return searchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchQueryFieldKt$SearchQueryField$2$1$1$1$6$1$4$1$1) create((g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g0 g0Var = (g0) this.f63435c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            PointerEventPass pointerEventPass = PointerEventPass.Initial;
            this.f63435c = null;
            this.b = 1;
            if (k1.a(g0Var, false, pointerEventPass, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ((Function1) this.f63436d.getValue()).invoke(d.f63442a);
        return Unit.f87273a;
    }
}
