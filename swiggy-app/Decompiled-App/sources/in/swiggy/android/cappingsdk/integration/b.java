package in.swiggy.android.cappingsdk.integration;

import in.swiggy.android.cappingsdk.core.d;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.data.repo.a f30947a;
    public final d b;

    public b(in.swiggy.android.cappingsdk.data.repo.a aVar, d dVar) {
        aVar.getClass();
        dVar.getClass();
        this.f30947a = aVar;
        this.b = dVar;
    }

    public final Object a(in.swiggy.android.cappingsdk.data.models.a aVar, kotlin.coroutines.d dVar) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new TrackWidgetUsecase$invoke$2(this, aVar, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, String str3, kotlin.coroutines.d dVar) throws Throwable {
        TrackWidgetUsecase$shouldShowRealtimeWidget$1 trackWidgetUsecase$shouldShowRealtimeWidget$1;
        if (dVar instanceof TrackWidgetUsecase$shouldShowRealtimeWidget$1) {
            trackWidgetUsecase$shouldShowRealtimeWidget$1 = (TrackWidgetUsecase$shouldShowRealtimeWidget$1) dVar;
            int i2 = trackWidgetUsecase$shouldShowRealtimeWidget$1.f30940d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackWidgetUsecase$shouldShowRealtimeWidget$1.f30940d = i2 - Integer.MIN_VALUE;
            } else {
                trackWidgetUsecase$shouldShowRealtimeWidget$1 = new TrackWidgetUsecase$shouldShowRealtimeWidget$1(this, dVar);
            }
        } else {
            trackWidgetUsecase$shouldShowRealtimeWidget$1 = new TrackWidgetUsecase$shouldShowRealtimeWidget$1(this, dVar);
        }
        Object objF = trackWidgetUsecase$shouldShowRealtimeWidget$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackWidgetUsecase$shouldShowRealtimeWidget$1.f30940d;
        if (i3 == 0) {
            l.b(objF);
            trackWidgetUsecase$shouldShowRealtimeWidget$1.f30938a = str3;
            trackWidgetUsecase$shouldShowRealtimeWidget$1.f30940d = 1;
            objF = androidx.room.util.a.f(this.f30947a.f30919a.f30873a, trackWidgetUsecase$shouldShowRealtimeWidget$1, new in.swiggy.android.cappingsdk.data.dao.a(str2, str, 0), true, false);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = trackWidgetUsecase$shouldShowRealtimeWidget$1.f30938a;
            l.b(objF);
        }
        in.swiggy.android.cappingsdk.data.entity.a aVar = (in.swiggy.android.cappingsdk.data.entity.a) objF;
        return (aVar == null || !(aVar.f30881i || Intrinsics.e(aVar.f30875c, str3))) ? Boolean.TRUE : Boolean.FALSE;
    }
}
