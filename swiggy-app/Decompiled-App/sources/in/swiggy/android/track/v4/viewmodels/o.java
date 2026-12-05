package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonsFeature.notification.ScreenStatus;
import in.swiggy.android.track.v4.instrumentation.TrackM2Instrumentation$Source;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67575a;
    public final /* synthetic */ p b;

    public /* synthetic */ o(p pVar, int i2) {
        this.f67575a = i2;
        this.b = pVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Object objD;
        switch (this.f67575a) {
            case 0:
                String str = (String) obj;
                in.swiggy.android.track.v4.instrumentation.d dVar2 = new in.swiggy.android.track.v4.instrumentation.d(str, TrackM2Instrumentation$Source.COUNTDOWN_EXPIRY, null, null);
                p pVar = this.b;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1(str, pVar, dVar2, null, null), 3);
                return Unit.f87273a;
            default:
                p pVar2 = this.b;
                String string = StringsKt.u0(pVar2.f67600e.f66964a).toString();
                boolean zE = Intrinsics.e((String) obj, string);
                in.swiggy.android.commonsFeature.notification.c cVar = pVar2.G;
                if (cVar == null) {
                    Intrinsics.l("screenVisibilityHelper");
                    throw null;
                }
                if (cVar.f32077a != ScreenStatus.ACTIVE || !zE || (objD = kotlinx.coroutines.n.D(pVar2.r.w2(), new TrackOrderFragmentV4ViewModel$handleOrderStatusPnForceRefreshFromPush$2(pVar2, string, null), dVar)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objD = Unit.f87273a;
                }
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
        }
    }
}
