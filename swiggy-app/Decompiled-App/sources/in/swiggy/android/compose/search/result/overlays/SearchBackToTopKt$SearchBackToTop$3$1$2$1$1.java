package in.swiggy.android.compose.search.result.overlays;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchBackToTopKt$SearchBackToTop$3$1$2$1$1", f = "SearchBackToTop.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/t0;", "Landroidx/compose/ui/geometry/b;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/t0;Landroidx/compose/ui/geometry/b;)V"}, k = 3, mv = {2, 2, 0})
final class SearchBackToTopKt$SearchBackToTop$3$1$2$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f36941a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f36942c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBackToTopKt$SearchBackToTop$3$1$2$1$1(h1 h1Var, h1 h1Var2, View view, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f36941a = h1Var;
        this.b = h1Var2;
        this.f36942c = view;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2 = ((androidx.compose.ui.geometry.b) obj2).f6991a;
        h1 h1Var = this.b;
        View view = this.f36942c;
        return new SearchBackToTopKt$SearchBackToTop$3$1$2$1$1(this.f36941a, h1Var, view, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (((Boolean) this.f36941a.getValue()).booleanValue() && ((Boolean) ((Function0) this.b.getValue()).invoke()).booleanValue()) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(this.f36942c, Haptic.Weak);
        }
        return Unit.f87273a;
    }
}
