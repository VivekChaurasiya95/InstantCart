package in.swiggy.android.feature.home;

import android.os.Build;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.mvvm.home.viewmodel.o;
import in.swiggy.android.mvvm.home.viewmodel.v;
import in.swiggy.android.mvvm.home.viewmodel.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final Object a(w wVar, Map map, d dVar) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new HomeActivityViewModelExtensionsKt$saveStartUpTrackerFlag$2(wVar, map, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01e0, code lost:
    
        if (kotlinx.coroutines.n.D(r5, r9, r2) == r3) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(w wVar, o oVar, v vVar, in.swiggy.android.tejas.oldapi.network.requests.e eVar, boolean z, in.swiggy.android.mvvm.home.viewmodel.a aVar, in.swiggy.android.nudgeFramework.d dVar, ContinuationImpl continuationImpl) throws Throwable {
        HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1;
        in.swiggy.android.tejas.oldapi.network.responses.handlers.b bVar;
        in.swiggy.android.tejas.oldapi.network.responses.handlers.d dVar2;
        in.swiggy.android.tejas.oldapi.network.requests.e eVar2;
        e0 e0Var;
        boolean z2;
        in.swiggy.android.nudgeFramework.d dVar3;
        w wVar2;
        in.swiggy.android.nudgeFramework.d dVar4;
        ?? r0;
        in.swiggy.android.tejas.oldapi.network.responses.handlers.d dVar5;
        e0 e0Var2;
        boolean z3;
        ?? r1;
        in.swiggy.android.launchApi.aggregated.d dVar6;
        ?? r2;
        if (continuationImpl instanceof HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1) {
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1 = (HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1) continuationImpl;
            int i2 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = i2 - Integer.MIN_VALUE;
            } else {
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1(continuationImpl);
            }
        } else {
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1(continuationImpl);
        }
        Object objD = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48943i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j;
        if (i3 == 0) {
            l.b(objD);
            e eVar3 = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar7 = kotlinx.coroutines.scheduling.d.f88225a;
            HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1(wVar, null);
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = wVar;
            bVar = oVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = bVar;
            dVar2 = vVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = dVar2;
            eVar2 = eVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = eVar2;
            e0Var = aVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = e0Var;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = dVar;
            z2 = z;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 1;
            objD = n.D(dVar7, homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1, homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1);
            if (objD != coroutineSingletons) {
                dVar3 = dVar;
                wVar2 = wVar;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            boolean z4 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g;
            dVar3 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f;
            e0 e0Var3 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e;
            in.swiggy.android.tejas.oldapi.network.requests.e eVar4 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d;
            in.swiggy.android.tejas.oldapi.network.responses.handlers.d dVar8 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c;
            in.swiggy.android.tejas.oldapi.network.responses.handlers.b bVar2 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b;
            wVar2 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a;
            l.b(objD);
            e0Var = e0Var3;
            bVar = bVar2;
            eVar2 = eVar4;
            dVar2 = dVar8;
            z2 = z4;
        } else if (i3 == 2) {
            int i4 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h;
            z3 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g;
            dVar4 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f;
            e0Var2 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e;
            dVar5 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c;
            bVar = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b;
            l.b(objD);
            r1 = i4;
            dVar6 = (in.swiggy.android.launchApi.aggregated.d) objD;
            r2 = r1;
            e eVar5 = o0.f88175a;
            kotlinx.coroutines.android.d dVar9 = m.f88127a;
            HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(dVar6, e0Var2, bVar, dVar5, dVar4, null);
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z3;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 4;
        } else if (i3 == 3) {
            int i5 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h;
            z3 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g;
            dVar4 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f;
            e0Var2 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e;
            dVar5 = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c;
            bVar = homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b;
            l.b(objD);
            r0 = i5;
            dVar6 = (in.swiggy.android.launchApi.aggregated.d) objD;
            r2 = r0;
            e eVar6 = o0.f88175a;
            kotlinx.coroutines.android.d dVar10 = m.f88127a;
            HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$3 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(dVar6, e0Var2, bVar, dVar5, dVar4, null);
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z3;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 4;
        } else {
            if (i3 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return Unit.f87273a;
        in.swiggy.android.tejas.feature.launch.model.network.d dVar11 = (in.swiggy.android.tejas.feature.launch.model.network.d) objD;
        String string = wVar2.Z4().getString("FCM_KEY", null);
        ?? r8 = (Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(wVar2.f57862h, "android.permission.POST_NOTIFICATIONS") == 0) ? 1 : 0;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("device_token", String.valueOf(string)), new Pair("notifications_enabled", String.valueOf((boolean) r8)), new Pair("swiggy_one_abuse_breach", String.valueOf(z2)));
        if (dVar11 != null) {
            linkedHashMapI.put("appsflyer_id", dVar11.getAppsFlyerId());
            linkedHashMapI.put("advertising_id", dVar11.getAdvertisingId());
            linkedHashMapI.put("firebase_id", dVar11.getFirebaseId());
            linkedHashMapI.put("asid", dVar11.getAppSetId());
            linkedHashMapI.put("andi", dVar11.getAndroidId());
        }
        IFeatureFlags iFeatureFlagsL4 = wVar2.L4();
        Object obj = wVar2.C4().get();
        obj.getClass();
        boolean zE = Intrinsics.e(iFeatureFlagsL4.getValue("enable_launch_settings_proto_migration"), "true");
        if (((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) obj)).c("launch_settings_proto_enabled").equals("true") && zE) {
            dagger.a aVar2 = wVar2.i2;
            if (aVar2 == null) {
                Intrinsics.l("aggregateLaunchManager");
                throw null;
            }
            in.swiggy.android.launchApi.aggregated.a aVar3 = (in.swiggy.android.launchApi.aggregated.a) aVar2.get();
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = bVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = dVar2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = e0Var;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = dVar3;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r8;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 2;
            objD = aVar3.a(eVar2, linkedHashMapI, homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1);
            if (objD != coroutineSingletons) {
                dVar4 = dVar3;
                r1 = r8;
                dVar5 = dVar2;
                e0Var2 = e0Var;
                z3 = z2;
                dVar6 = (in.swiggy.android.launchApi.aggregated.d) objD;
                r2 = r1;
                e eVar7 = o0.f88175a;
                kotlinx.coroutines.android.d dVar12 = m.f88127a;
                HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$4 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(dVar6, e0Var2, bVar, dVar5, dVar4, null);
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z3;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r2;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 4;
            }
        } else {
            dagger.a aVar4 = wVar2.i2;
            if (aVar4 == null) {
                Intrinsics.l("aggregateLaunchManager");
                throw null;
            }
            in.swiggy.android.launchApi.aggregated.a aVar5 = (in.swiggy.android.launchApi.aggregated.a) aVar4.get();
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = bVar;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = dVar2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = e0Var;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = dVar3;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z2;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r8;
            homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 3;
            objD = aVar5.b(eVar2, linkedHashMapI, homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1);
            if (objD != coroutineSingletons) {
                dVar4 = dVar3;
                r0 = r8;
                dVar5 = dVar2;
                e0Var2 = e0Var;
                z3 = z2;
                dVar6 = (in.swiggy.android.launchApi.aggregated.d) objD;
                r2 = r0;
                e eVar8 = o0.f88175a;
                kotlinx.coroutines.android.d dVar13 = m.f88127a;
                HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2 homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$5 = new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$2(dVar6, e0Var2, bVar, dVar5, dVar4, null);
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48936a = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.b = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48937c = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48938d = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48939e = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48940f = null;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48941g = z3;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48942h = r2;
                homeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1.f48944j = 4;
            }
        }
        return coroutineSingletons;
    }
}
