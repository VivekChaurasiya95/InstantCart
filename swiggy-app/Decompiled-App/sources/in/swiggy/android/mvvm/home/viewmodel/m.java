package in.swiggy.android.mvvm.home.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57851a;
    public final /* synthetic */ w b;

    public /* synthetic */ m(w wVar, int i2) {
        this.f57851a = i2;
        this.b = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(in.swiggy.android.overlays.network.h hVar, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1 homeActivityViewModel$initOverlayApiLogs$1$1$emit$1;
        if (dVar instanceof HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1) {
            homeActivityViewModel$initOverlayApiLogs$1$1$emit$1 = (HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1) dVar;
            int i2 = homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57758d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57758d = i2 - Integer.MIN_VALUE;
            } else {
                homeActivityViewModel$initOverlayApiLogs$1$1$emit$1 = new HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1(this, dVar);
            }
        } else {
            homeActivityViewModel$initOverlayApiLogs$1$1$emit$1 = new HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1(this, dVar);
        }
        Object obj = homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57758d;
        w wVar = this.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if ((hVar instanceof in.swiggy.android.overlays.network.g) && in.swiggy.android.overlays.utils.a.b(hVar) == CroutonSource.OVERLAYS) {
                    wVar.Z4().edit().putBoolean("fire_launch_api_after_order_placed", false).apply();
                }
                dagger.a aVar = wVar.R;
                if (aVar == null) {
                    Intrinsics.l("overlaysLogger");
                    throw null;
                }
                in.swiggy.android.utils.croutons.b bVar = (in.swiggy.android.utils.croutons.b) aVar.get();
                homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57756a = hVar;
                homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57758d = 1;
                if (bVar.a(hVar, homeActivityViewModel$initOverlayApiLogs$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hVar = homeActivityViewModel$initOverlayApiLogs$1$1$emit$1.f57756a;
                kotlin.l.b(obj);
            }
            w.V3(wVar, hVar);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
        }
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f57851a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityViewModel$handleOverlaysApi$1$4$2$1$1(wVar, null), dVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
            case 1:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.equals(Boolean.TRUE)) {
                    return Unit.f87273a;
                }
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                Object objD2 = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityViewModel$handleOverlaysApi$1$4$3$1$1(wVar, null), dVar);
                return objD2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD2 : Unit.f87273a;
            case 2:
                in.swiggy.android.feature.rating.util.a aVar = (in.swiggy.android.feature.rating.util.a) obj;
                aVar.getClass();
                String str = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).v;
                if (str == null || !str.equals(aVar.a())) {
                    return Unit.f87273a;
                }
                kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                Object objD3 = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityViewModel$handleOverlaysApi$1$4$4$1$1(wVar, null), dVar);
                return objD3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD3 : Unit.f87273a;
            case 3:
                return b((in.swiggy.android.overlays.network.h) obj, dVar);
            case 4:
                in.swiggy.android.feature.landing.croutonbanner.c cVar = (in.swiggy.android.feature.landing.croutonbanner.c) obj;
                if (cVar.f49260a != null) {
                    wVar.v5().a0(cVar.f49260a, cVar.b);
                    wVar.H = true;
                } else if (wVar.H) {
                    wVar.v5().a0(null, false);
                }
                return Unit.f87273a;
            case 5:
                wVar.C5(!wVar.K5());
                return Unit.f87273a;
            default:
                in.swiggy.android.overlays.trackCrouton.logs.d dVar2 = (in.swiggy.android.overlays.trackCrouton.logs.d) obj;
                if (dVar2 != null) {
                    wVar.u5().f61480l.a(dVar2, wVar.e5(), ViewModelKt.getViewModelScope(wVar));
                }
                return Unit.f87273a;
        }
    }
}
