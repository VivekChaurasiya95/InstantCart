package in.swiggy.dls.componentkit.view.recycler;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView$startAutoScroll$1", f = "AutoScrollRecyclerView.kt", l = {68}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class AutoScrollRecyclerView$startAutoScroll$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82309a;
    public final /* synthetic */ AutoScrollRecyclerView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollRecyclerView$startAutoScroll$1(AutoScrollRecyclerView autoScrollRecyclerView, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = autoScrollRecyclerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AutoScrollRecyclerView$startAutoScroll$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AutoScrollRecyclerView$startAutoScroll$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f82309a;
        AutoScrollRecyclerView autoScrollRecyclerView = this.b;
        if (i2 == 0) {
            l.b(obj);
            long j2 = autoScrollRecyclerView.s2;
            this.f82309a = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (!autoScrollRecyclerView.p2) {
            try {
                d1 layoutManager = autoScrollRecyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                autoScrollRecyclerView.y0((linearLayoutManager != null ? linearLayoutManager.b1() : 0) + 1);
            } catch (Exception e2) {
                LogInstrumentation.e("AutoScrollRecyclerView", e2.toString());
            }
        }
        autoScrollRecyclerView.F0();
        return Unit.f87273a;
    }
}
