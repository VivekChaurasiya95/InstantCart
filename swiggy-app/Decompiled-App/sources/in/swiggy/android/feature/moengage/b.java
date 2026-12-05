package in.swiggy.android.feature.moengage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.appsflyer.AppsFlyerLib;
import com.bumptech.glide.d;
import com.facebook.appevents.cloudbridge.c;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.appset.zzr;
import com.google.android.gms.tasks.Task;
import com.moengage.core.DataCenter;
import com.moengage.core.MoEngage;
import com.moengage.core.config.i0;
import com.moengage.core.config.o0;
import com.moengage.core.internal.initialisation.i;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.q;
import com.moengage.core.model.AppStatus;
import defpackage.e;
import in.swiggy.android.apputils.AppInstallUpdateDetector$InstallStatus;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.repositories.saveablecontexts.f;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile dagger.a f49623a;
    public static volatile dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f49624c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f49625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f49626e;

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(Application application, ContinuationImpl continuationImpl) {
        MoEngageUtil$buildAppInstallContext$1 moEngageUtil$buildAppInstallContext$1;
        String id;
        String appsFlyerUID;
        String str;
        String str2;
        String str3 = "";
        if (continuationImpl instanceof MoEngageUtil$buildAppInstallContext$1) {
            moEngageUtil$buildAppInstallContext$1 = (MoEngageUtil$buildAppInstallContext$1) continuationImpl;
            int i2 = moEngageUtil$buildAppInstallContext$1.f49620d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                moEngageUtil$buildAppInstallContext$1.f49620d = i2 - Integer.MIN_VALUE;
            } else {
                moEngageUtil$buildAppInstallContext$1 = new MoEngageUtil$buildAppInstallContext$1(continuationImpl);
            }
        } else {
            moEngageUtil$buildAppInstallContext$1 = new MoEngageUtil$buildAppInstallContext$1(continuationImpl);
        }
        Object obj = moEngageUtil$buildAppInstallContext$1.f49619c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = moEngageUtil$buildAppInstallContext$1.f49620d;
        if (i3 == 0) {
            l.b(obj);
            application.getClass();
            try {
                id = AdvertisingIdClient.getAdvertisingIdInfo(application).getId();
                if (id == null) {
                    id = "";
                }
            } catch (Exception e2) {
                w.d(e2.getMessage());
            }
            try {
                appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(application);
                if (appsFlyerUID == null) {
                    appsFlyerUID = "";
                }
            } catch (Exception unused) {
            }
            moEngageUtil$buildAppInstallContext$1.f49618a = id;
            moEngageUtil$buildAppInstallContext$1.b = appsFlyerUID;
            moEngageUtil$buildAppInstallContext$1.f49620d = 1;
            Task appSetIdInfo = new zzr(application).getAppSetIdInfo();
            appSetIdInfo.getClass();
            try {
                String str4 = ((com.google.android.gms.appset.b) d.v(appSetIdInfo)).f20325a;
                str4.getClass();
                str3 = str4;
            } catch (Exception e3) {
                w.d(String.valueOf(e3.getMessage()));
            }
            if (str3 == coroutineSingletons) {
                return coroutineSingletons;
            }
            String str5 = str3;
            str = id;
            obj = str5;
            str2 = appsFlyerUID;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = moEngageUtil$buildAppInstallContext$1.b;
            str = moEngageUtil$buildAppInstallContext$1.f49618a;
            l.b(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("asid", (String) obj);
        linkedHashMap.put("appsflyer_id", str2);
        linkedHashMap.put("gaid", str);
        r rVar = t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        return rVar.d(new r0(z1Var, z1Var), linkedHashMap);
    }

    public static final void b(Application application) {
        com.moengage.pushbase.a aVar;
        int i2 = 0;
        if (f49624c.compareAndSet(false, true)) {
            try {
                if (!c.E("ZSAABXBPA4UG8QS646VLDG3V")) {
                    DataCenter dataCenter = DataCenter.DATA_CENTER_3;
                    dataCenter.getClass();
                    com.moengage.core.internal.initialisation.d dVar = new com.moengage.core.internal.initialisation.d("ZSAABXBPA4UG8QS646VLDG3V");
                    dVar.b = dataCenter;
                    int i3 = in.swiggy.android.notificationkit.c.swiggy_notification_white;
                    i0 i0Var = new i0(i3, i3, in.swiggy.android.notificationkit.b.notification_color);
                    o0 o0VarF = dVar.f();
                    o0VarF.getClass();
                    o0VarF.b = i0Var;
                    com.moengage.core.config.l lVar = new com.moengage.core.config.l(false);
                    o0 o0VarF2 = dVar.f();
                    o0VarF2.getClass();
                    o0VarF2.f23965c = lVar;
                    i iVar = MoEngage.f23920a;
                    i iVar2 = MoEngage.f23920a;
                    iVar2.getClass();
                    iVar2.a(dVar, application);
                }
                com.moengage.pushbase.a aVar2 = com.moengage.pushbase.a.b;
                if (aVar2 == null) {
                    synchronized (com.moengage.pushbase.a.class) {
                        try {
                            aVar = com.moengage.pushbase.a.b;
                            if (aVar == null) {
                                aVar = new com.moengage.pushbase.a(i2);
                            }
                            com.moengage.pushbase.a.b = aVar;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    aVar2 = aVar;
                }
                a aVar3 = new a(application);
                com.moengage.core.internal.model.t tVar = q.f24491c;
                if (tVar != null) {
                    com.moengage.pushbase.internal.l.a(tVar).f24717a = aVar3;
                } else {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.pushamp.internal.e(aVar2, 7), 7);
                }
            } catch (Exception e2) {
                f49624c.set(false);
                w.l("MoEngageUtil", e2);
            }
        }
    }

    public static final void c(Application application, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commoninterfaces.d dVar) {
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        try {
            if (v.t(((in.swiggy.android.dependencyconfig.a) aVar.get()).f41462a, "enable_moengage_sdk", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                f49625d = System.currentTimeMillis();
                e(application, dVar);
                f49626e = System.currentTimeMillis();
                if (iFeatureFlags == null || !g0.a(iFeatureFlags)) {
                    return;
                }
                aVar2.a(aVar2.f(9999, "swiggy_application", "moengage_initialized", "-", ""));
            }
        } catch (Exception e2) {
            w.l("MoEngageUtil", e2);
        }
    }

    public static void d(dagger.a aVar, dagger.a aVar2, Application application, SharedPreferences sharedPreferences, in.swiggy.android.dataencryption.userdetails.a aVar3, AppType appType, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.analytics.interfaces.a aVar4) {
        AppInstallUpdateDetector$InstallStatus appInstallUpdateDetector$InstallStatus;
        com.moengage.pushbase.a aVar5;
        aVar2.getClass();
        application.getClass();
        aVar3.getClass();
        appType.getClass();
        dVar.getClass();
        if (v.t(((in.swiggy.android.dependencyconfig.a) aVar.get()).f41462a, "enable_moengage_sdk", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            if (((f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).t() != null) {
                Context applicationContext = application.getApplicationContext();
                applicationContext.getClass();
                String strT = ((f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).t();
                strT.getClass();
                com.moengage.core.analytics.a.b(applicationContext, strT);
            }
            int i2 = Build.VERSION.SDK_INT;
            int i3 = 0;
            boolean z = i2 < 33 || androidx.compose.ui.graphics.b.a(application.getApplicationContext(), "android.permission.POST_NOTIFICATIONS") == 0;
            com.moengage.pushbase.a aVar6 = com.moengage.pushbase.a.b;
            if (aVar6 == null) {
                synchronized (com.moengage.pushbase.a.class) {
                    try {
                        aVar5 = com.moengage.pushbase.a.b;
                        if (aVar5 == null) {
                            aVar5 = new com.moengage.pushbase.a(i3);
                        }
                        com.moengage.pushbase.a.b = aVar5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar6 = aVar5;
            }
            Context applicationContext2 = application.getApplicationContext();
            applicationContext2.getClass();
            try {
                if (i2 < 33) {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.pushamp.internal.e(aVar6, 5), 7);
                } else if (z) {
                    try {
                        Lazy lazy2 = g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.pushbase.internal.action.c(20), 7);
                        Bundle bundle = new Bundle();
                        bundle.putString("flow", "self");
                        com.facebook.appevents.c.K(applicationContext2, bundle);
                    } catch (Throwable th2) {
                        Lazy lazy3 = g.f24176c;
                        com.moengage.firebase.a.q(1, th2, null, new com.moengage.pushbase.internal.action.c(20), 4);
                    }
                } else {
                    int i4 = 15;
                    try {
                        Lazy lazy4 = g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.pushamp.internal.e(i4), 7);
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("flow", "self");
                        com.facebook.appevents.c.J(applicationContext2, bundle2);
                    } catch (Throwable th3) {
                        Lazy lazy5 = g.f24176c;
                        com.moengage.firebase.a.q(1, th3, null, new com.moengage.pushamp.internal.e(i4), 4);
                    }
                }
            } catch (Throwable th4) {
                Lazy lazy6 = g.f24176c;
                com.moengage.firebase.a.q(1, th4, null, new com.moengage.pushamp.internal.e(aVar6, 6), 4);
            }
            int i5 = sharedPreferences.getInt("version_code", -1);
            if (i5 == -1) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt("version_code", 1895);
                editorEdit.apply();
                appInstallUpdateDetector$InstallStatus = AppInstallUpdateDetector$InstallStatus.FRESH_INSTALL;
            } else if (i5 < 1895) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putInt("version_code", 1895);
                editorEdit2.apply();
                appInstallUpdateDetector$InstallStatus = AppInstallUpdateDetector$InstallStatus.UPDATED;
            } else {
                appInstallUpdateDetector$InstallStatus = AppInstallUpdateDetector$InstallStatus.NORMAL;
            }
            Context applicationContext3 = application.getApplicationContext();
            applicationContext3.getClass();
            ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.dependencyconfig.a) aVar.get()).b).H();
            String string = appInstallUpdateDetector$InstallStatus.toString();
            string.getClass();
            if (string.equals("FRESH_INSTALL")) {
                com.moengage.core.analytics.a.a(applicationContext3, AppStatus.INSTALL);
            } else if (string.equals("UPDATED")) {
                com.moengage.core.analytics.a.a(applicationContext3, AppStatus.UPDATE);
            }
            if (appInstallUpdateDetector$InstallStatus == AppInstallUpdateDetector$InstallStatus.NORMAL || aVar4 == null) {
                return;
            }
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            n.w(n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new MoEngageUtil$sendAppInstallClickstreamEvent$1(application, aVar4, null), 3);
        }
    }

    public static void e(Application application, in.swiggy.android.commoninterfaces.d dVar) {
        dVar.getClass();
        DataCenter dataCenter = DataCenter.DATA_CENTER_3;
        application.getClass();
        dataCenter.getClass();
        com.moengage.core.internal.initialisation.d dVar2 = new com.moengage.core.internal.initialisation.d("ZSAABXBPA4UG8QS646VLDG3V");
        dVar2.b = dataCenter;
        int i2 = in.swiggy.android.notificationkit.c.swiggy_notification_white;
        i0 i0Var = new i0(i2, i2, in.swiggy.android.notificationkit.b.notification_color);
        o0 o0VarF = dVar2.f();
        o0VarF.getClass();
        o0VarF.b = i0Var;
        com.moengage.core.config.l lVar = new com.moengage.core.config.l(false);
        o0 o0VarF2 = dVar2.f();
        o0VarF2.getClass();
        o0VarF2.f23965c = lVar;
        if (c.E("ZSAABXBPA4UG8QS646VLDG3V")) {
            return;
        }
        i iVar = MoEngage.f23920a;
        i iVar2 = MoEngage.f23920a;
        iVar2.getClass();
        iVar2.a(dVar2, application);
    }

    public static final void f(in.swiggy.android.analytics.newrelic.b bVar, String str) {
        bVar.getClass();
        bVar.a("moengage", p0.e(new Pair("init_time", Long.valueOf(f49626e - f49625d)), new Pair("source", str)));
    }
}
