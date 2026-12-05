package in.swiggy.android.track.v4.viewmodels;

import in.swiggy.android.track.models.TrackRefreshType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f67420a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.instrumentation.d f67421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1(String str, p pVar, in.swiggy.android.track.v4.instrumentation.d dVar, String str2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f67420a = str;
        this.b = pVar;
        this.f67421c = dVar;
        this.f67422d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1(this.f67420a, this.b, this.f67421c, this.f67422d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        p pVar = this.b;
        boolean zE = Intrinsics.e(this.f67420a, pVar.f67600e.f66964a);
        in.swiggy.android.track.v4.instrumentation.d dVar = this.f67421c;
        if (zE) {
            String str = this.f67422d;
            if (str != null) {
                pVar.H2 = com.google.android.play.core.appupdate.b.v0(str) ? str : null;
            }
            p.C4(pVar, TrackRefreshType.SILENT_REFRESH, false, dVar, 2);
            return Unit.f87273a;
        }
        in.swiggy.android.dls.titleBar.delegate.f fVar = pVar.s2;
        if (fVar != null) {
            fVar.v(dVar, new in.swiggy.android.track.v4.instrumentation.b());
            return Unit.f87273a;
        }
        Intrinsics.l("m2Instrumentation");
        throw null;
    }
}
