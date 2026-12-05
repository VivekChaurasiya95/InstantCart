package androidx.camera.camera2.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.internal.FeatureManager$Feature;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.newrelic.agent.android.instrumentation.InstrumentationDelegate;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.rum.AppApplicationLifeCycle;
import com.newrelic.agent.android.sessionReplay.SessionReplay;
import com.payu.threedsui.view.activities.FallbackActivity;
import in.juspay.hypersdk.core.PrefetchServices;
import in.juspay.hypersdk.core.SdkTracker;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1107a;

    public /* synthetic */ i(boolean z) {
        this.f1107a = 14;
    }

    private final void a() {
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0160 A[Catch: all -> 0x012a, Exception -> 0x0188, TryCatch #15 {Exception -> 0x0188, all -> 0x012a, blocks: (B:87:0x010d, B:89:0x011d, B:92:0x0124, B:96:0x0131, B:98:0x013d, B:100:0x0143, B:116:0x017e, B:111:0x015d, B:112:0x0160, B:115:0x0167, B:95:0x012c, B:106:0x014f), top: B:218:0x010d, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0166  */
    /* JADX WARN: Code duplicated, block: B:115:0x0167 A[Catch: all -> 0x012a, Exception -> 0x0188, TryCatch #15 {Exception -> 0x0188, all -> 0x012a, blocks: (B:87:0x010d, B:89:0x011d, B:92:0x0124, B:96:0x0131, B:98:0x013d, B:100:0x0143, B:116:0x017e, B:111:0x015d, B:112:0x0160, B:115:0x0167, B:95:0x012c, B:106:0x014f), top: B:218:0x010d, inners: #13 }] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        com.facebook.appevents.iap.o oVar;
        Class clsB;
        ArrayList arrayListA = null;
        arrayListA = null;
        arrayListA = null;
        w1Var = null;
        w1Var = null;
        androidx.compose.ui.node.w1 w1Var = null;
        ArrayList arrayListA2 = null;
        switch (this.f1107a) {
            case 0:
                return;
            case 1:
                Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                return;
            case 2:
                throw null;
            case 3:
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (set.contains(com.facebook.appevents.aam.a.class)) {
                    return;
                }
                try {
                    com.facebook.internal.c cVarV = com.facebook.appevents.c.v(com.facebook.k.a());
                    if (cVarV == null || !cVarV.f16271e) {
                        com.facebook.appevents.aam.a aVar = com.facebook.appevents.aam.a.f15941a;
                        if (!set.contains(aVar)) {
                            try {
                                com.facebook.internal.o oVarK = com.facebook.internal.q.k(com.facebook.k.b(), false);
                                if (oVarK != null && (str = oVarK.f16317i) != null) {
                                    try {
                                        com.facebook.appevents.aam.c.a().clear();
                                        com.bumptech.glide.d.A(new JSONObject(str));
                                        break;
                                    } catch (JSONException unused) {
                                    }
                                }
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, aVar);
                            }
                        }
                        com.facebook.appevents.aam.a.b = true;
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.aam.a.class);
                    return;
                }
            case 4:
                Context contextA = com.facebook.k.a();
                ArrayList arrayListF = com.facebook.appevents.iap.o.f(contextA, com.facebook.appevents.iap.d.f16061g);
                if (arrayListF.isEmpty()) {
                    Object obj = com.facebook.appevents.iap.d.f16061g;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.o.class)) {
                        try {
                            arrayListA = (obj != null && (clsB = (oVar = com.facebook.appevents.iap.o.f16099a).b(contextA, "com.android.vending.billing.IInAppBillingService")) != null && oVar.c(clsB, "getPurchaseHistory") != null) ? oVar.a(oVar.d(contextA, obj)) : new ArrayList();
                        } catch (Throwable th3) {
                            com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.iap.o.class);
                        }
                    }
                    arrayListF = arrayListA;
                    break;
                }
                AtomicBoolean atomicBoolean = com.facebook.appevents.iap.d.f16056a;
                com.facebook.appevents.iap.d.a(contextA, arrayListF, false);
                return;
            case 5:
                Context contextA2 = com.facebook.k.a();
                ArrayList arrayListF2 = com.facebook.appevents.iap.o.f(contextA2, com.facebook.appevents.iap.d.f16061g);
                AtomicBoolean atomicBoolean2 = com.facebook.appevents.iap.d.f16056a;
                com.facebook.appevents.iap.d.a(contextA2, arrayListF2, false);
                Object obj2 = com.facebook.appevents.iap.d.f16061g;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.o.class)) {
                    try {
                        com.facebook.appevents.iap.o oVar2 = com.facebook.appevents.iap.o.f16099a;
                        arrayListA2 = oVar2.a(oVar2.e(contextA2, obj2, "subs"));
                    } catch (Throwable th4) {
                        com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.iap.o.class);
                    }
                    break;
                }
                AtomicBoolean atomicBoolean3 = com.facebook.appevents.iap.d.f16056a;
                com.facebook.appevents.iap.d.a(contextA2, arrayListA2, true);
                return;
            case 6:
                if (com.facebook.appevents.internal.d.f16149g == null) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a());
                    long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
                    long j3 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
                    String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
                    if (j2 != 0 && j3 != 0 && string != null) {
                        androidx.compose.ui.node.w1 w1Var2 = new androidx.compose.ui.node.w1(Long.valueOf(j2), Long.valueOf(j3));
                        w1Var2.b = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a());
                        w1Var2.f7908g = defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") ? new androidx.room.v(defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false)) : null;
                        w1Var2.f7907f = Long.valueOf(System.currentTimeMillis());
                        UUID uuidFromString = UUID.fromString(string);
                        uuidFromString.getClass();
                        w1Var2.f7906e = uuidFromString;
                        w1Var = w1Var2;
                    }
                    com.facebook.appevents.internal.d.f16149g = w1Var;
                    return;
                }
                return;
            case 7:
                com.facebook.appevents.ml.f fVar = com.facebook.appevents.ml.f.f16198a;
                Set set2 = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (set2.contains(com.facebook.appevents.ml.f.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
                    String string2 = sharedPreferences.getString("models", null);
                    JSONObject jSONObject = (string2 == null || string2.length() == 0) ? new JSONObject() : new JSONObject(string2);
                    long j4 = sharedPreferences.getLong("model_request_timestamp", 0L);
                    if (!com.facebook.internal.l.b(FeatureManager$Feature.ModelRequest) || jSONObject.length() == 0 || set2.contains(fVar) || j4 == 0) {
                        jSONObject = fVar.d();
                        if (jSONObject == null) {
                            return;
                        } else {
                            sharedPreferences.edit().putString("models", JSONObjectInstrumentation.toString(jSONObject)).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                        }
                    } else {
                        try {
                            if (System.currentTimeMillis() - j4 >= 259200000) {
                                jSONObject = fVar.d();
                                if (jSONObject == null) {
                                    return;
                                } else {
                                    sharedPreferences.edit().putString("models", JSONObjectInstrumentation.toString(jSONObject)).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                                }
                            }
                        } catch (Throwable th5) {
                            com.facebook.internal.instrument.crashshield.a.a(th5, fVar);
                        }
                    }
                    fVar.a(jSONObject);
                    fVar.c();
                    return;
                } catch (Exception unused2) {
                    return;
                } catch (Throwable th6) {
                    com.facebook.internal.instrument.crashshield.a.a(th6, com.facebook.appevents.ml.f.class);
                    return;
                }
            case 8:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.ml.f.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.suggestedevents.d.a();
                    return;
                } catch (Throwable th7) {
                    com.facebook.internal.instrument.crashshield.a.a(th7, com.facebook.appevents.ml.f.class);
                    return;
                }
            case 9:
                Set set3 = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (set3.contains(com.facebook.appevents.ml.f.class)) {
                    return;
                }
                try {
                    if (set3.contains(com.facebook.appevents.integrity.c.class)) {
                        return;
                    }
                    try {
                        com.facebook.appevents.integrity.c.b = true;
                        com.facebook.appevents.integrity.c.f16123c = com.facebook.internal.n.b("FBSDKFeatureIntegritySample", com.facebook.k.b(), false);
                        return;
                    } catch (Throwable th8) {
                        com.facebook.internal.instrument.crashshield.a.a(th8, com.facebook.appevents.integrity.c.class);
                        return;
                    }
                } catch (Throwable th9) {
                    com.facebook.internal.instrument.crashshield.a.a(th9, com.facebook.appevents.ml.f.class);
                    return;
                }
            case 10:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.suggestedevents.d.class)) {
                    return;
                }
                try {
                    AtomicBoolean atomicBoolean4 = com.facebook.appevents.suggestedevents.d.b;
                    if (atomicBoolean4.get()) {
                        return;
                    }
                    atomicBoolean4.set(true);
                    com.facebook.appevents.suggestedevents.d.f16226a.b();
                    return;
                } catch (Throwable th10) {
                    com.facebook.internal.instrument.crashshield.a.a(th10, com.facebook.appevents.suggestedevents.d.class);
                    return;
                }
            case 11:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.instrument.anrreport.a.class)) {
                    return;
                }
                try {
                    Object systemService = com.facebook.k.a().getSystemService("activity");
                    systemService.getClass();
                    com.facebook.internal.instrument.anrreport.a.a((ActivityManager) systemService);
                    return;
                } catch (Exception unused3) {
                    return;
                } catch (Throwable th11) {
                    com.facebook.internal.instrument.crashshield.a.a(th11, com.facebook.internal.instrument.anrreport.a.class);
                    return;
                }
            case 12:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.f16783a;
                return;
            case 13:
                CrashlyticsWorker.lambda$await$6();
                return;
            case 14:
                try {
                    Iterator it = com.moengage.pushbase.internal.repository.c.f24718a.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        ((Handler) com.moengage.core.internal.global.b.b.getF87262a()).post(new i(15));
                    }
                    return;
                } catch (Throwable th12) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th12, null, new com.moengage.pushbase.internal.action.c(21), 4);
                    return;
                }
            case 15:
                throw null;
            case 16:
                InstrumentationDelegate.lambda$submit$0();
                return;
            case 17:
                AppApplicationLifeCycle.lambda$onColdStartInitiated$0();
                return;
            case 18:
                SessionReplay.handleSlidingWindowTick();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                SessionReplay.lambda$startRecording$0();
                return;
            case 20:
                SessionReplay.lambda$stopRecording$2();
                return;
            case 21:
                int i3 = FallbackActivity.r;
                return;
            case 22:
                throw null;
            case 23:
                throw null;
            case 24:
                PrefetchServices.lambda$preFetch$0();
                return;
            case 25:
                SdkTracker.lambda$new$0();
                return;
            case 26:
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.D();
                return;
            default:
                int i4 = SideNavigationMenuBarWidget.f83226j;
                return;
        }
    }

    public /* synthetic */ i(androidx.camera.core.imagecapture.f fVar, androidx.camera.core.x0 x0Var) {
        this.f1107a = 2;
    }

    public /* synthetic */ i(Object obj, int i2) {
        this.f1107a = i2;
    }

    public /* synthetic */ i(int i2) {
        this.f1107a = i2;
    }
}
