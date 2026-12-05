package com.facebook.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.FacebookException;
import com.facebook.appevents.AppEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16303a = 1;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16305d;

    public /* synthetic */ m(Context context, String str, String str2) {
        this.b = context;
        this.f16304c = str;
        this.f16305d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        switch (this.f16303a) {
            case 0:
                String str = this.f16304c;
                Context context = this.b;
                String str2 = this.f16305d;
                JSONObject jSONObjectA = n.a();
                if (jSONObjectA.length() != 0) {
                    n.d(str, jSONObjectA);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, JSONObjectInstrumentation.toString(jSONObjectA)).apply();
                    n.f16308d = Long.valueOf(System.currentTimeMillis());
                }
                n.e();
                n.f16306a.set(false);
                return;
            default:
                Context context2 = this.b;
                String str3 = this.f16304c;
                String str4 = this.f16305d;
                q qVar = q.f16323a;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                o oVarE = null;
                String string = sharedPreferences.getString(str3, null);
                if (!x.n0(string)) {
                    if (string == null) {
                        defpackage.e.f("Required value was null.");
                        return;
                    }
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        com.facebook.k kVar = com.facebook.k.f16347a;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        oVarE = q.e(str4, jSONObject);
                    }
                    break;
                }
                JSONObject jSONObjectA2 = q.a();
                q.e(str4, jSONObjectA2);
                sharedPreferences.edit().putString(str3, JSONObjectInstrumentation.toString(jSONObjectA2)).apply();
                if (oVarE != null) {
                    String str5 = oVarE.f16316h;
                    if (!q.f16327f && str5 != null && str5.length() > 0) {
                        q.f16327f = true;
                        LogInstrumentation.w("q", str5);
                    }
                }
                JSONObject jSONObjectA3 = n.a();
                com.facebook.k.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str4}, 1)), JSONObjectInstrumentation.toString(jSONObjectA3)).apply();
                n.d(str4, jSONObjectA3);
                androidx.appcompat.app.v vVar = com.facebook.appevents.internal.i.f16163a;
                Context contextA = com.facebook.k.a();
                String strB = com.facebook.k.b();
                if (com.facebook.w.c()) {
                    if (contextA instanceof Application) {
                        Application application = (Application) contextA;
                        String str6 = com.facebook.appevents.g.f16031c;
                        if (!com.facebook.k.f16357l.get()) {
                            throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
                        }
                        if (!com.facebook.appevents.a.f15940c) {
                            if (com.facebook.appevents.g.b() == null) {
                                com.moengage.pushbase.a.B();
                            }
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.g.b();
                            if (scheduledThreadPoolExecutorB == null) {
                                defpackage.e.f("Required value was null.");
                                return;
                            }
                            scheduledThreadPoolExecutorB.execute(new androidx.compose.ui.platform.m(3));
                        }
                        com.facebook.appevents.o oVar = com.facebook.appevents.o.f16203a;
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.o.class)) {
                            try {
                                if (!com.facebook.appevents.o.f16204c.get()) {
                                    com.facebook.appevents.o.f16203a.b();
                                    break;
                                }
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.o.class);
                            }
                        }
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.k.class)) {
                            try {
                                Context applicationContext = application.getApplicationContext();
                                if (applicationContext != null) {
                                    if (!n.b("app_events_killswitch", com.facebook.k.b(), false)) {
                                        com.facebook.k.c().execute(new androidx.activity.d(7, applicationContext, strB));
                                    }
                                    if (l.b(FeatureManager$Feature.OnDeviceEventProcessing) && com.facebook.appevents.ondeviceprocessing.b.a()) {
                                        com.facebook.appevents.ondeviceprocessing.b.c(strB);
                                    }
                                    break;
                                }
                            } catch (Throwable th2) {
                                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.k.class);
                            }
                        }
                        com.facebook.appevents.internal.d.c(application, strB);
                        if (l.b(FeatureManager$Feature.GPSPACAProcessing)) {
                            com.facebook.appevents.gps.pa.a.f16046a.b(strB);
                        }
                        if (l.b(FeatureManager$Feature.GPSARATriggers)) {
                            com.facebook.appevents.gps.ara.c.f16042a.e(strB, new AppEvent("unknown", "MOBILE_INSTALL_EVENT", null, null, false, com.facebook.appevents.internal.d.f16153k == 0, com.facebook.appevents.internal.d.b(), null));
                        }
                    } else {
                        LogInstrumentation.w("com.facebook.appevents.internal.i", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                q.f16325d.set(q.f16324c.containsKey(str4) ? FetchedAppSettingsManager$FetchAppSettingState.SUCCESS : FetchedAppSettingsManager$FetchAppSettingState.ERROR);
                qVar.j();
                return;
        }
    }

    public /* synthetic */ m(String str, Context context, String str2) {
        this.f16304c = str;
        this.b = context;
        this.f16305d = str2;
    }
}
