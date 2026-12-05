package in.swiggy.android;

import in.swiggy.android.dagger.w1;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51931a;
    public final /* synthetic */ CommonAppApplication b;

    public /* synthetic */ i(CommonAppApplication commonAppApplication, int i2) {
        this.f51931a = i2;
        this.b = commonAppApplication;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f51931a;
        CommonAppApplication commonAppApplication = this.b;
        switch (i2) {
            case 0:
                String str = CommonAppApplication.c0;
                try {
                    commonAppApplication.r();
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("MOENGAGE_INIT_EARLY"));
                    in.swiggy.android.feature.moengage.b.b(commonAppApplication);
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("MOENGAGE_INIT_EARLY"));
                    dagger.a aVar = commonAppApplication.Y;
                    if (aVar == null) {
                        Intrinsics.l("iconShortcutsBuilder");
                        throw null;
                    }
                    in.swiggy.android.feature.moengage.b.f49623a = aVar;
                    in.swiggy.android.feature.moengage.b.b = commonAppApplication.o();
                    Set<in.swiggy.android.notificationkit.router.a> set = commonAppApplication.O;
                    if (set == null) {
                        Intrinsics.l("liveUpdateConfigs");
                        throw null;
                    }
                    for (in.swiggy.android.notificationkit.router.a aVar2 : set) {
                        ConcurrentHashMap concurrentHashMap = in.swiggy.android.notificationkit.router.b.f60439a;
                        aVar2.getClass();
                        in.swiggy.android.notificationkit.router.b.f60439a.put("dm_live_notifications", aVar2);
                    }
                    com.bumptech.glide.d.f14992i = new y(((SwiggyApplication) commonAppApplication).o());
                    dagger.a aVar3 = commonAppApplication.K;
                    if (aVar3 == null) {
                        Intrinsics.l("startupTracker");
                        throw null;
                    }
                    ((in.swiggy.android.perfkit.perfkit.g) aVar3.get()).a();
                    commonAppApplication.s();
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    Objects.requireNonNull(defaultUncaughtExceptionHandler);
                    z zVar = new z(commonAppApplication, defaultUncaughtExceptionHandler);
                    zVar.f79592c = dagger.internal.b.a(((w1) ((SwiggyApplication) commonAppApplication).u()).f40459d);
                    Thread.setDefaultUncaughtExceptionHandler(zVar);
                    dagger.a aVar4 = commonAppApplication.N;
                    if (aVar4 == null) {
                        Intrinsics.l("interactivityTimeLogger");
                        throw null;
                    }
                    in.swiggy.android.feature.launch.b bVar2 = (in.swiggy.android.feature.launch.b) aVar4.get();
                    if (!bVar2.f49479c) {
                        bVar2.b = true;
                    }
                    kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new CommonAppApplication$initSdksInBackGroundThread$1$3(commonAppApplication, null), 3);
                    return;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
                    return;
                }
            default:
                String str2 = CommonAppApplication.c0;
                try {
                    dagger.a aVar5 = commonAppApplication.K;
                    if (aVar5 == null) {
                        Intrinsics.l("startupTracker");
                        throw null;
                    }
                    in.swiggy.android.perfkit.perfkit.g gVar = (in.swiggy.android.perfkit.perfkit.g) aVar5.get();
                    gVar.getClass();
                    try {
                        gVar.b();
                        break;
                    } catch (Throwable th) {
                        in.swiggy.android.commons.utils.w.k(th);
                    }
                    dagger.a aVar6 = commonAppApplication.G;
                    if (aVar6 == null) {
                        Intrinsics.l("backgroundThreadInitialisation");
                        throw null;
                    }
                    ((in.swiggy.android.application.b) aVar6.get()).b();
                    commonAppApplication.q();
                    return;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("CommonAppApplication", e3);
                    return;
                }
        }
    }
}
