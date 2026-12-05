package in.swiggy.android.track.v4.service;

import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackV4BindingService$showOrderInfoTooltip$1", f = "TrackV4BindingService.kt", l = {1255}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackV4BindingService$showOrderInfoTooltip$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67129a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f67130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f67131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.viewmodels.p f67132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f67133f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackV4BindingService$showOrderInfoTooltip$1(boolean z, d0 d0Var, WeakReference weakReference, in.swiggy.android.track.v4.viewmodels.p pVar, boolean z2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f67130c = d0Var;
        this.f67131d = weakReference;
        this.f67132e = pVar;
        this.f67133f = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackV4BindingService$showOrderInfoTooltip$1(this.b, this.f67130c, this.f67131d, this.f67132e, this.f67133f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackV4BindingService$showOrderInfoTooltip$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = this.f67130c;
        TrackOrderFragmentV4 trackOrderFragmentV4 = d0Var.f67151c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67129a;
        boolean z = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (z) {
                    d0Var.d().S.setLocked(true);
                }
                kotlin.time.e eVar = kotlin.time.f.b;
                long jK0 = com.google.android.play.core.appupdate.b.K0(1200L, DurationUnit.MILLISECONDS);
                this.f67129a = 1;
                if (kotlinx.coroutines.n.m(jK0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (trackOrderFragmentV4.isVisible() && trackOrderFragmentV4.isResumed() && !trackOrderFragmentV4.isRemoving()) {
                View view = (View) this.f67131d.get();
                if (view != null) {
                    in.swiggy.android.track.v4.viewmodels.p pVar = this.f67132e;
                    boolean z2 = this.f67133f;
                    FragmentActivity activity = trackOrderFragmentV4.getActivity();
                    in.swiggy.android.commons.utils.contextservice.c cVar = d0Var.f67152d;
                    boolean zD4 = pVar.D4();
                    SharedPreferences sharedPreferences = d0Var.f67155g;
                    Object obj2 = d0Var.e().get();
                    obj2.getClass();
                    in.swiggy.android.orderdetails.utils.b.c0(activity, cVar, z2, zD4, view, sharedPreferences, (IFeatureFlags) obj2, d0Var.b, d0Var.f67150a.f66964a);
                }
                if (z) {
                    d0Var.d().S.setLocked(false);
                }
                return Unit.f87273a;
            }
            Unit unit = Unit.f87273a;
            if (z) {
                d0Var.d().S.setLocked(false);
            }
            return unit;
        } catch (Throwable th) {
            if (z) {
                d0Var.d().S.setLocked(false);
            }
            throw th;
        }
    }
}
