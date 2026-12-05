package com.mixpanel.android.mpmetrics;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.i0;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements k {
    public static final HashMap o = new HashMap();
    public static final com.google.android.material.snackbar.e p = new com.google.android.material.snackbar.e();
    public static FutureTask q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23556a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f23557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f23558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.internal.l f23560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f23561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f23562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f23563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.q f23564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.exoplayer2.text.cea.i f23565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f23566l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.navigation.i f23567m;
    public final AtomicBoolean n = new AtomicBoolean(false);

    public t(Context context, Future future, String str, o oVar, in.swiggy.android.web.intentChooser.a aVar) {
        HashMap mapC;
        JSONObject jSONObject;
        new AtomicBoolean(false);
        this.f23556a = context;
        this.f23559e = str;
        this.f23560f = new com.google.android.material.internal.l(this, 8);
        new HashMap();
        this.f23557c = oVar;
        String strF = (String) aVar.f68555c;
        if (strF != null) {
            if (!strF.isEmpty() && strF.endsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                strF = defpackage.w.f(1, 0, strF);
            }
            oVar.f23538i = o.a(strF.concat("/track/"), oVar.r);
            oVar.f23539j = o.a(strF.concat("/engage/"), oVar.r);
            oVar.f23540k = o.a(strF.concat("/groups/"), oVar.r);
            oVar.b(strF);
        }
        this.f23558d = Boolean.FALSE;
        HashMap mapS = com.airbnb.lottie.compose.a.s("$android_lib_version", "8.5.2", "$android_os", LoggingConstants.THREE_DS_ANDROID);
        String str2 = Build.VERSION.RELEASE;
        mapS.put("$android_os_version", str2 == null ? "UNKNOWN" : str2);
        String str3 = Build.MANUFACTURER;
        mapS.put("$android_manufacturer", str3 == null ? "UNKNOWN" : str3);
        String str4 = Build.BRAND;
        mapS.put("$android_brand", str4 == null ? "UNKNOWN" : str4);
        String str5 = Build.MODEL;
        mapS.put("$android_model", str5 == null ? "UNKNOWN" : str5);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            mapS.put("$android_app_version", packageInfo.versionName);
            mapS.put("$android_app_version_code", Integer.toString(packageInfo.versionCode));
        } catch (PackageManager.NameNotFoundException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.API", "Exception getting app version name", e2);
        }
        this.f23562h = Collections.unmodifiableMap(mapS);
        this.f23564j = new com.google.android.exoplayer2.audio.q();
        this.b = e();
        int i2 = 13;
        com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(this, i2);
        String strConcat = "com.mixpanel.android.mpmetrics.MixpanelAPI_".concat(str);
        com.google.android.material.snackbar.e eVar = p;
        x xVar = new x(future, eVar.o(context, strConcat, cVar), eVar.o(context, "com.mixpanel.android.mpmetrics.MixpanelAPI.TimeEvents_".concat(str), null), eVar.o(context, "com.mixpanel.android.mpmetrics.Mixpanel", null));
        this.f23561g = xVar;
        synchronized (xVar.q) {
            try {
                if (xVar.p != null) {
                    mapC = new HashMap(xVar.p);
                } else if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    mapC = new HashMap();
                    if (!xVar.r) {
                        xVar.r = true;
                        new Thread(new com.appsflyer.internal.i(xVar, 14)).start();
                    }
                } else {
                    mapC = xVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23563i = mapC;
        com.google.android.exoplayer2.text.cea.i iVar = (com.google.android.exoplayer2.text.cea.i) aVar.b;
        this.f23565k = iVar;
        if (this.f23567m == null) {
            this.f23567m = new androidx.navigation.i(false, null, null);
        }
        androidx.navigation.i iVar2 = this.f23567m;
        iVar.getClass();
        try {
            JSONObject jSONObject2 = (JSONObject) iVar.b;
            jSONObject = new JSONObject(jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        l lVar = new l(this, iVar2, new com.google.android.gms.dynamic.d(jSONObject, 9));
        this.f23566l = lVar;
        Context context2 = this.f23556a;
        if (context2.getApplicationContext() instanceof Application) {
            ((Application) context2.getApplicationContext()).registerActivityLifecycleCallbacks(new u(this, this.f23557c));
        } else if (coil3.svg.internal.a.P(4)) {
            LogInstrumentation.i("MixpanelAPI.API", "Context is not an Application, Mixpanel won't be able to automatically flush on an app background.");
        }
        this.f23565k.getClass();
        new Handler(Looper.getMainLooper()).post(new com.appsflyer.internal.i(this, i2));
        if (this.f23558d.booleanValue()) {
            try {
                b bVar = new b(this.f23559e, b("$ae_first_open", null, null), this.f23561g, new com.google.firebase.crashlytics.internal.concurrency.b(lVar, 2));
                i iVar3 = this.b;
                iVar3.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.what = 10;
                messageObtain.obj = bVar;
                iVar3.b.b(messageObtain);
            } catch (JSONException e3) {
                coil3.svg.internal.a.x("MixpanelAPI.API", "Exception preparing first launch check", e3);
            }
        }
        if (!this.f23557c.f23536g && this.f23558d.booleanValue() && !h()) {
            m("$app_open", null, false);
        }
        x xVar2 = this.f23561g;
        String str6 = (String) mapS.get("$android_app_version_code");
        synchronized (xVar2) {
            if (str6 != null) {
                try {
                    Integer numValueOf = Integer.valueOf(str6);
                    try {
                        if (x.s == null) {
                            int i3 = ((SharedPreferences) xVar2.f23578d.get()).getInt("latest_version_code", -1);
                            x.s = Integer.valueOf(i3);
                            if (i3 == -1) {
                                x.s = numValueOf;
                                SharedPreferences.Editor editorEdit = ((SharedPreferences) xVar2.f23578d.get()).edit();
                                editorEdit.putInt("latest_version_code", numValueOf.intValue());
                                editorEdit.apply();
                            }
                        }
                        if (x.s.intValue() < numValueOf.intValue()) {
                            SharedPreferences.Editor editorEdit2 = ((SharedPreferences) xVar2.f23578d.get()).edit();
                            editorEdit2.putInt("latest_version_code", numValueOf.intValue());
                            editorEdit2.apply();
                            if (this.f23558d.booleanValue()) {
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("$ae_updated_version", mapS.get("$android_app_version"));
                                    m("$ae_updated", jSONObject3, true);
                                } catch (JSONException unused2) {
                                }
                            }
                        }
                    } catch (InterruptedException e4) {
                        coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e4);
                    } catch (ExecutionException e5) {
                        coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e5.getCause());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (!this.f23557c.f23537h && j.b == null) {
            synchronized (j.class) {
                try {
                    if (j.b == null) {
                        j.b = new j();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (this.f23557c.s) {
            i iVar4 = this.b;
            File file = new File(this.f23556a.getApplicationInfo().dataDir);
            iVar4.getClass();
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 9;
            messageObtain2.obj = file;
            iVar4.b.b(messageObtain2);
        }
        if (Build.VERSION.SDK_INT < 33 || context.getPackageManager().isInstantApp()) {
            return;
        }
        androidx.compose.ui.graphics.b.n(this.f23556a.getApplicationContext(), new SessionReplayBroadcastReceiver(this), SessionReplayBroadcastReceiver.b, 4);
    }

    public static void a(t tVar, JSONObject jSONObject) {
        if (tVar.h()) {
            return;
        }
        i iVar = tVar.b;
        e eVar = new e(tVar.f23559e, jSONObject);
        iVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = eVar;
        iVar.b.b(messageObtain);
    }

    public static void c(Context context) {
        if (!(context instanceof Activity)) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "Context is not an instance of Activity. To detect inbound App Links, pass an instance of an Activity to getInstance.");
            return;
        }
        try {
            Class.forName("bolts.AppLinks").getMethod("getTargetUrlFromInboundIntent", Context.class, Intent.class).invoke(null, context, ((Activity) context).getIntent());
        } catch (ClassNotFoundException e2) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e2.getMessage());
        } catch (IllegalAccessException e3) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "Unable to detect inbound App Links: " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e4.getMessage());
        } catch (InvocationTargetException e5) {
            if (coil3.svg.internal.a.P(3)) {
                LogInstrumentation.d("MixpanelAPI.AL", "Failed to invoke bolts.AppLinks.getTargetUrlFromInboundIntent() -- Unable to detect inbound App Links", e5);
            }
        }
    }

    public static t g(Application application, String str, in.swiggy.android.web.intentChooser.a aVar) {
        t tVar;
        o oVar;
        if (application == null) {
            return null;
        }
        HashMap map = o;
        synchronized (map) {
            try {
                Context applicationContext = application.getApplicationContext();
                if (q == null) {
                    q = p.o(application, "com.mixpanel.android.mpmetrics.ReferralInfo", null);
                }
                Map map2 = (Map) map.get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(str, map2);
                }
                Map map3 = map2;
                tVar = (t) map3.get(applicationContext);
                if (tVar == null) {
                    PackageManager packageManager = applicationContext.getPackageManager();
                    String packageName = applicationContext.getPackageName();
                    if (packageManager == null || packageName == null) {
                        coil3.svg.internal.a.a0("MixpanelAPI.ConfigurationChecker", "Can't check configuration when using a Context with null packageManager or packageName");
                    } else if (packageManager.checkPermission("android.permission.INTERNET", packageName) != 0) {
                        coil3.svg.internal.a.a0("MixpanelAPI.ConfigurationChecker", "Package does not have permission android.permission.INTERNET - Mixpanel will not work at all!");
                        if (coil3.svg.internal.a.P(4)) {
                            LogInstrumentation.i("MixpanelAPI.ConfigurationChecker", "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"android.permission.INTERNET\" />");
                        }
                    } else {
                        FutureTask futureTask = q;
                        Context applicationContext2 = application.getApplicationContext();
                        String packageName2 = applicationContext2.getPackageName();
                        try {
                            Bundle bundle = applicationContext2.getPackageManager().getApplicationInfo(packageName2, 128).metaData;
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            oVar = new o(bundle);
                        } catch (PackageManager.NameNotFoundException e2) {
                            retrofit2.b.c(defpackage.w.k("Can't configure Mixpanel with package name ", packageName2), e2);
                            oVar = null;
                        }
                        t tVar2 = new t(applicationContext, futureTask, str, oVar, aVar);
                        j(application, tVar2);
                        map3.put(applicationContext, tVar2);
                        tVar = tVar2;
                    }
                }
                c(application);
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    public static void j(Context context, t tVar) {
        try {
            androidx.localbroadcastmanager.content.c.class.getMethod("registerReceiver", BroadcastReceiver.class, IntentFilter.class).invoke(androidx.localbroadcastmanager.content.c.class.getMethod("getInstance", Context.class).invoke(null, context), new i0(tVar, 3), new IntentFilter("com.parse.bolts.measurement_event"));
        } catch (ClassNotFoundException e2) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e2.getMessage());
        } catch (IllegalAccessException e3) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "App Links tracking will not be enabled due to this exception: " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            coil3.svg.internal.a.r("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e4.getMessage());
        } catch (InvocationTargetException e5) {
            if (coil3.svg.internal.a.P(3)) {
                LogInstrumentation.d("MixpanelAPI.AL", "Failed to invoke LocalBroadcastManager.registerReceiver() -- App Links tracking will not be enabled due to this exception", e5);
            }
        }
    }

    public final a b(String str, JSONObject jSONObject, Long l2) throws JSONException {
        String str2;
        boolean z;
        JSONObject jSONObject2 = new JSONObject();
        x xVar = this.f23561g;
        xVar.getClass();
        synchronized (x.v) {
            try {
                if (x.u || xVar.f23582h == null) {
                    xVar.f();
                    x.u = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Map.Entry entry : xVar.f23582h.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        x xVar2 = this.f23561g;
        synchronized (xVar2.f23581g) {
            if (xVar2.f23580f == null) {
                xVar2.g();
            }
            JSONObject jSONObject3 = xVar2.f23580f;
            Iterator<String> itKeys = jSONObject3.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject2.put(next, jSONObject3.get(next));
                } catch (JSONException e2) {
                    coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Object read from one JSON Object cannot be written to another", e2);
                }
            }
        }
        double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
        String strA = this.f23561g.a();
        String strF = f();
        x xVar3 = this.f23561g;
        synchronized (xVar3) {
            try {
                if (!xVar3.f23583i) {
                    xVar3.d();
                }
                str2 = xVar3.f23585k ? xVar3.f23584j : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        jSONObject2.put("time", System.currentTimeMillis());
        jSONObject2.put("distinct_id", strA);
        x xVar4 = this.f23561g;
        synchronized (xVar4) {
            try {
                if (!xVar4.f23583i) {
                    xVar4.d();
                }
                z = xVar4.n;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        jSONObject2.put("$had_persisted_distinct_id", z);
        if (strF != null) {
            jSONObject2.put("$device_id", strF);
        }
        if (str2 != null) {
            jSONObject2.put("$user_id", str2);
        }
        if (l2 != null) {
            jSONObject2.put("$duration", dCurrentTimeMillis - (l2.longValue() / 1000.0d));
        }
        if (jSONObject != null) {
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject2.put(next2, jSONObject.opt(next2));
            }
        }
        return new a(jSONObject2, this.f23564j.a(true), str, this.f23559e);
    }

    public final void d() {
        if (h()) {
            return;
        }
        i iVar = this.b;
        iVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this.f23559e;
        messageObtain.arg1 = 0;
        iVar.b.b(messageObtain);
    }

    public final i e() {
        i iVar;
        Context context = this.f23556a;
        o oVar = this.f23557c;
        HashMap map = i.f23509e;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                oVar.getClass();
                if (map.containsKey(null)) {
                    iVar = (i) map.get(null);
                } else {
                    iVar = new i(applicationContext, oVar);
                    map.put(null, iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public final String f() {
        String str;
        x xVar = this.f23561g;
        synchronized (xVar) {
            try {
                if (!xVar.f23583i) {
                    xVar.d();
                }
                str = xVar.f23587m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final boolean h() {
        boolean zBooleanValue;
        x xVar = this.f23561g;
        String str = this.f23559e;
        synchronized (xVar) {
            try {
                if (xVar.o == null) {
                    xVar.e(str);
                    if (xVar.o == null) {
                        xVar.o = Boolean.FALSE;
                    }
                }
                zBooleanValue = xVar.o.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final void i(String str, boolean z) {
        if (h()) {
            return;
        }
        if (str == null) {
            coil3.svg.internal.a.w("MixpanelAPI.API", "Can't identify with null distinct_id.");
            return;
        }
        synchronized (this.f23561g) {
            try {
                String strA = this.f23561g.a();
                if (!str.equals(strA)) {
                    if (str.startsWith("$device:")) {
                        coil3.svg.internal.a.w("MixpanelAPI.API", "Can't identify with '$device:' distinct_id.");
                        return;
                    }
                    x xVar = this.f23561g;
                    synchronized (xVar) {
                        try {
                            if (!xVar.f23583i) {
                                xVar.d();
                            }
                            xVar.f23584j = str;
                            xVar.k();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    x xVar2 = this.f23561g;
                    synchronized (xVar2) {
                        try {
                            if (!xVar2.f23583i) {
                                xVar2.d();
                            }
                            if (xVar2.f23587m == null) {
                                xVar2.f23587m = strA;
                                xVar2.n = true;
                                xVar2.k();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    x xVar3 = this.f23561g;
                    synchronized (xVar3) {
                        try {
                            if (!xVar3.f23583i) {
                                xVar3.d();
                            }
                            xVar3.f23585k = true;
                            xVar3.k();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (this.n.get()) {
                        androidx.appcompat.app.f fVar = this.f23566l.f23517e;
                        fVar.sendMessage(fVar.obtainMessage(0));
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("$anon_distinct_id", strA);
                        if (!h()) {
                            m("$identify", jSONObject, false);
                        }
                    } catch (JSONException unused) {
                        coil3.svg.internal.a.w("MixpanelAPI.API", "Could not track $identify event");
                    }
                }
                if (z) {
                    com.google.android.material.internal.l.p(this.f23560f, str);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void k(JSONObject jSONObject) {
        if (h()) {
            return;
        }
        x xVar = this.f23561g;
        synchronized (xVar.f23581g) {
            if (xVar.f23580f == null) {
                xVar.g();
            }
            JSONObject jSONObject2 = xVar.f23580f;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject2.put(next, jSONObject.get(next));
                } catch (JSONException e2) {
                    coil3.svg.internal.a.x("MixpanelAPI.PIdentity", "Exception registering super property.", e2);
                }
            }
            xVar.j();
        }
    }

    public final void l() {
        x xVar = this.f23561g;
        synchronized (xVar) {
            try {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) xVar.f23576a.get()).edit();
                editorEdit.clear();
                editorEdit.apply();
                xVar.g();
                xVar.d();
            } catch (InterruptedException | ExecutionException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
        i iVarE = e();
        c cVar = new c(this.f23559e);
        iVarE.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.obj = cVar;
        iVarE.b.b(messageObtain);
        i(xVar.a(), false);
        d();
    }

    public final void m(String str, JSONObject jSONObject, boolean z) {
        Long l2;
        if (h()) {
            return;
        }
        if (!z || this.f23558d.booleanValue()) {
            synchronized (this.f23563i) {
                l2 = (Long) this.f23563i.get(str);
                this.f23563i.remove(str);
                this.f23561g.h(str);
            }
            try {
                a aVarB = b(str, jSONObject, l2);
                i iVar = this.b;
                iVar.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = aVarB;
                iVar.b.b(messageObtain);
                l lVar = this.f23566l;
                if (lVar != null) {
                    lVar.f23517e.post(new androidx.camera.camera2.internal.compat.g(26, lVar, str, aVarB.b));
                }
            } catch (JSONException e2) {
                coil3.svg.internal.a.x("MixpanelAPI.API", "Exception tracking event ".concat(str), e2);
            }
        }
    }
}
