package in.swiggy.android.mvvm.home.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final void a(w wVar, in.swiggy.koordinates.core.e eVar, SkeletonTrigger skeletonTrigger) {
        in.swiggy.koordinates.core.e eVarA;
        String str;
        String strC;
        String strB;
        eVar.getClass();
        skeletonTrigger.getClass();
        boolean zE = wVar.w4().e();
        wVar.r = false;
        if (!((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVar.h5().get())).q()) {
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85010f.getValue()).f84864a;
            in.swiggy.koordinates.addressDefaulting.models.i iVar = wVar.n4().f33063g;
            if (iVar == null || iVar.equals(in.swiggy.koordinates.addressDefaulting.models.c.f84787a)) {
                eVarA = null;
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                eVarA = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).a().d();
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
                eVarA = ((in.swiggy.koordinates.addressDefaulting.models.e) iVar).b().a();
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                eVarA = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).a().d();
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                eVarA = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar).a().d();
            } else {
                if (!(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.h)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                eVarA = ((in.swiggy.koordinates.addressDefaulting.models.h) iVar).a();
            }
            if (eVar.equals(eVarA)) {
                wVar.S4().b = eVar;
                wVar.N4().b = eVar;
            } else {
                wVar.S4().b = eVar2;
                wVar.N4().b = eVar2;
            }
            dagger.a aVar = wVar.T4;
            if (aVar == null) {
                Intrinsics.l("homeDiscoveryCacheManager");
                throw null;
            }
            ((in.swiggy.android.discovery.utils.cache.i) aVar.get()).R3();
            dagger.a aVar2 = wVar.X;
            if (aVar2 == null) {
                Intrinsics.l("foodDiscoveryCacheManager");
                throw null;
            }
            ((in.swiggy.android.discovery.utils.cache.d) aVar2.get()).getClass();
            in.swiggy.android.discovery.utils.cache.d.R3();
            dagger.a aVar3 = wVar.f2;
            if (aVar3 == null) {
                Intrinsics.l("skeletonRequester");
                throw null;
            }
            in.swiggy.android.discovery.pageskeleton.request.b bVar = (in.swiggy.android.discovery.pageskeleton.request.b) aVar3.get();
            String strD = ((in.swiggy.android.blpathways.b) wVar.s4().get()).d();
            if (strD != null) {
                RequestMode.REQUEST_MODE_BL_LAUNCH.INSTANCE.getClass();
                str = "REQUEST_MODE_BL_LAUNCH";
            } else {
                RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE.getClass();
                str = "REQUEST_MODE_LOCATION_UPDATE";
            }
            RequestMode.REQUEST_MODE_BL_LAUNCH.INSTANCE.getClass();
            boolean zEquals = str.equals("REQUEST_MODE_BL_LAUNCH");
            if (zEquals || (strC = ((in.swiggy.android.blpathways.b) wVar.s4().get()).c()) == null) {
                strC = "";
            }
            String str2 = (zEquals || (strB = ((in.swiggy.android.blpathways.b) wVar.s4().get()).b()) == null) ? "" : strB;
            String strE = ((in.swiggy.android.blpathways.b) wVar.s4().get()).e();
            String strF = ((in.swiggy.android.blpathways.b) wVar.s4().get()).f();
            dagger.a aVar4 = wVar.S;
            if (aVar4 == null) {
                Intrinsics.l("locationIntelligenceUseCase");
                throw null;
            }
            Boolean boolA = ((in.swiggy.android.mndutils.locationintelligence.a) aVar4.get()).a();
            String strValueOf = String.valueOf(boolA != null ? boolA.booleanValue() : false);
            dagger.a aVar5 = wVar.T;
            if (aVar5 == null) {
                Intrinsics.l("pnPermissionHelper");
                throw null;
            }
            wVar.t = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.q(new HomeActivityViewModelHelperKt$callSkeleton$2(wVar, null), ((in.swiggy.android.discovery.pageskeleton.request.f) bVar).c(new in.swiggy.android.discovery.pageskeleton.request.c(eVar, skeletonTrigger, "home", new in.swiggy.android.discovery.pageskeleton.request.a(strC, str, str2, strD, strE, strF, strValueOf, ((in.swiggy.android.discovery.permissions.pushnotification.c) aVar5.get()).f42293g ? "enabled" : "disabled", !in.swiggy.android.widget.list.label.di.a.w())), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(2, wVar, eVar))), new HomeActivityViewModelHelperKt$callSkeleton$3(wVar, eVar, zE, null), 3), new HomeActivityViewModelHelperKt$callSkeleton$4(wVar, null), 1), ViewModelKt.getViewModelScope(wVar));
        }
        in.swiggy.koordinates.compass.core.dataModels.a aVar6 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85012h.getValue();
        in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar2 = new in.swiggy.android.tejas.feature.home.launchconfig.model.b(in.swiggy.android.widget.rxcards.viewmodels.rig.o.c0(aVar6 != null ? aVar6.f84847a : new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), in.swiggy.android.widget.rxcards.viewmodels.rig.o.c0(eVar));
        dagger.a aVar7 = wVar.h2;
        if (aVar7 == null) {
            Intrinsics.l("launchConfigUseCase");
            throw null;
        }
        Object obj = aVar7.get();
        obj.getClass();
        in.swiggy.android.tejas.feature.home.launchconfig.d dVar = (in.swiggy.android.tejas.feature.home.launchconfig.d) obj;
        SharedPreferences sharedPreferencesZ4 = wVar.Z4();
        in.swiggy.android.repositories.interfaces.a aVarB5 = wVar.b5();
        dagger.a aVar8 = wVar.a3;
        if (aVar8 == null) {
            Intrinsics.l("bureauSDKInitializer");
            throw null;
        }
        Object obj2 = aVar8.get();
        obj2.getClass();
        in.swiggy.android.feature.fingerprint.bureau.a aVar9 = (in.swiggy.android.feature.fingerprint.bureau.a) obj2;
        in.swiggy.android.analytics.newrelic.b bVarE5 = wVar.e5();
        Object obj3 = wVar.a5().get();
        obj3.getClass();
        in.swiggy.android.logincommon.feature.fingerprint.a.a(bVar2, dVar, sharedPreferencesZ4, aVarB5, aVar9, bVarE5, (in.swiggy.android.analytics.interfaces.a) obj3, wVar.L4());
    }

    public static final String b(String str) throws JSONException {
        if (str == null) {
            return "-";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", str);
        return in.swiggy.android.network.interceptors.v.q(jSONObject);
    }

    public static final boolean c(w wVar) {
        wVar.getClass();
        wVar.z4();
        boolean z = wVar.Z4().getBoolean("nuxLocationSetupInProgress", false) || (!((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T() && (com.facebook.internal.x.X(wVar.Z4()).b instanceof in.swiggy.koordinates.compass.core.dataModels.p)) || wVar.Z4().getBoolean("nuxGiftRevealSetupInProgress", false);
        if (Build.VERSION.SDK_INT > 28 || !wVar.Z4().getBoolean("veryFirstAppRun", true)) {
            LogInstrumentation.d("compass-logs", "HomeActivityViewModel.shouldLaunchNux() returned " + z);
            return z;
        }
        wVar.Z4().edit().putBoolean("veryFirstAppRun", false).apply();
        if (!z) {
            Context applicationContext = ((Application) wVar.f57861g.f12620a).getApplicationContext();
            applicationContext.getClass();
            if (!Boolean.valueOf(in.swiggy.android.widget.multisizemxn.item.n.C(applicationContext)).equals(Boolean.TRUE)) {
                return false;
            }
        }
        return true;
    }
}
