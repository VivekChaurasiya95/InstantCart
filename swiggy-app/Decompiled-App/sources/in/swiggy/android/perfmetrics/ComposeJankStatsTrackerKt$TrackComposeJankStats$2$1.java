package in.swiggy.android.perfmetrics;

import android.view.View;
import androidx.camera.camera2.internal.f2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfmetrics.ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1", f = "ComposeJankStatsTracker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f62107a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(View view, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62107a = view;
        this.b = str;
        this.f62108c = str2;
        this.f62109d = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1(this.f62107a, this.b, this.f62108c, this.f62109d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeJankStatsTrackerKt$TrackComposeJankStats$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        View view = this.f62107a;
        view.getClass();
        View rootView = view.getRootView();
        Object tag = rootView.getTag(androidx.metrics.performance.l.metricsStateHolder);
        if (tag == null) {
            tag = new androidx.metrics.performance.j();
            rootView.setTag(androidx.metrics.performance.l.metricsStateHolder, tag);
        }
        f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
        if (f2Var != null) {
            f2Var.c0("surface_type", "compose");
            f2Var.c0("screen_name", this.b);
            f2Var.c0("compose_phase", this.f62108c);
            f2Var.c0("compose_scroll_direction", this.f62109d);
        }
        return Unit.f87273a;
    }
}
