package com.facebook.appevents.gps.ara;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.d2;
import com.facebook.appevents.AppEvent;
import com.facebook.k;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.q;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f16042a = new c();
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f16043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static com.facebook.appevents.gps.a f16044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f16045e;

    static {
        String string = c.class.toString();
        string.getClass();
        b = string;
    }

    public static final void b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return;
        }
        try {
            f16043c = true;
            f16044d = new com.facebook.appevents.gps.a(k.a());
            f16045e = "https://www." + k.f16358m + "/privacy_sandbox/mobile/register/trigger";
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
        }
    }

    public final boolean a() {
        String str = b;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return false;
        }
        try {
            if (!f16043c) {
                return false;
            }
            try {
                try {
                    Class.forName("android.adservices.measurement.MeasurementManager");
                    return true;
                } catch (Exception e2) {
                    LogInstrumentation.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                    com.facebook.appevents.gps.a aVar = f16044d;
                    if (aVar == null) {
                        Intrinsics.l("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_ara_failed_reason", e2.toString());
                    aVar.a(bundle, "gps_ara_failed");
                    return false;
                }
            } catch (Error e3) {
                LogInstrumentation.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                com.facebook.appevents.gps.a aVar2 = f16044d;
                if (aVar2 == null) {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_ara_failed_reason", e3.toString());
                aVar2.a(bundle2, "gps_ara_failed");
                return false;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    public final String c(AppEvent appEvent) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            final JSONObject jSONObject = appEvent.f15930a;
            if (jSONObject != null && jSONObject.length() != 0) {
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                this = s.k(s.m(q.b(itKeys), new Function1<String, String>() { // from class: com.facebook.appevents.gps.ara.GpsAraTriggersManager$getEventParameters$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str = (String) obj;
                        Object objOpt = jSONObject.opt(str);
                        if (objOpt == null) {
                            return null;
                        }
                        try {
                            return URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(objOpt.toString(), "UTF-8");
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                }), "&");
                return this;
            }
            return "";
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final void d(String str, AppEvent appEvent) {
        String str2 = b;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                String string = appEvent.f15930a.getString("_eventName");
                if (Intrinsics.e(string, "_removed_")) {
                    return;
                }
                string.getClass();
                if (!StringsKt.K(string, "gps", false) && a()) {
                    Context contextA = k.a();
                    try {
                        MeasurementManager measurementManagerA = d2.a(contextA.getSystemService(d2.c()));
                        if (measurementManagerA == null) {
                            measurementManagerA = MeasurementManager.get(contextA.getApplicationContext());
                        }
                        if (measurementManagerA == null) {
                            LogInstrumentation.w(str2, "FAILURE_GET_MEASUREMENT_MANAGER");
                            com.facebook.appevents.gps.a aVar = f16044d;
                            if (aVar == null) {
                                Intrinsics.l("gpsDebugLogger");
                                throw null;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                            aVar.a(bundle, "gps_ara_failed");
                            return;
                        }
                        String strC = c(appEvent);
                        StringBuilder sb = new StringBuilder();
                        String str3 = f16045e;
                        if (str3 == null) {
                            Intrinsics.l("serverUri");
                            throw null;
                        }
                        sb.append(str3);
                        sb.append("?app_id=");
                        sb.append(str);
                        sb.append('&');
                        sb.append(strC);
                        Uri uri = Uri.parse(sb.toString());
                        uri.getClass();
                        measurementManagerA.registerTrigger(uri, k.c(), new b(0));
                    } catch (Error e2) {
                        LogInstrumentation.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                        com.facebook.appevents.gps.a aVar2 = f16044d;
                        if (aVar2 == null) {
                            Intrinsics.l("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("gps_ara_failed_reason", e2.toString());
                        aVar2.a(bundle2, "gps_ara_failed");
                    } catch (Exception e3) {
                        LogInstrumentation.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                        com.facebook.appevents.gps.a aVar3 = f16044d;
                        if (aVar3 == null) {
                            Intrinsics.l("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("gps_ara_failed_reason", e3.toString());
                        aVar3.a(bundle3, "gps_ara_failed");
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final void e(String str, AppEvent appEvent) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            k.c().execute(new a(str, appEvent, 0));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
