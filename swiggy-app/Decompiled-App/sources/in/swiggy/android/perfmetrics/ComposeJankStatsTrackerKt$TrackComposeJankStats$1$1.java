package in.swiggy.android.perfmetrics;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfmetrics.ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1", f = "ComposeJankStatsTracker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f62106a;
    public final /* synthetic */ in.swiggy.android.perfkit.jankstats.d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(Activity activity, in.swiggy.android.perfkit.jankstats.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f62106a = activity;
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1(this.f62106a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeJankStatsTrackerKt$TrackComposeJankStats$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Activity activity = this.f62106a;
        if (activity != null) {
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            in.swiggy.android.perfkit.jankstats.b.f(activity, this.b);
        }
        return Unit.f87273a;
    }
}
