package com.facebook.appevents.gps.ara;

import android.os.Bundle;
import android.os.OutcomeReceiver;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements OutcomeReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16041a;

    public final void onError(Throwable th) {
        String str;
        com.facebook.appevents.gps.a aVar;
        String str2;
        com.facebook.appevents.gps.a aVar2;
        switch (this.f16041a) {
            case 0:
                Exception exc = (Exception) th;
                exc.getClass();
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    try {
                        str = c.b;
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, c.class);
                        str = null;
                    }
                    break;
                } else {
                    str = null;
                }
                LogInstrumentation.d(str, "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    try {
                        aVar = c.f16044d;
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, c.class);
                        aVar = null;
                    }
                    break;
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", exc.toString());
                aVar.a(bundle, "gps_ara_failed");
                return;
            default:
                Exception exc2 = (Exception) th;
                exc2.getClass();
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.gps.pa.a.class)) {
                    try {
                        str2 = com.facebook.appevents.gps.pa.a.b;
                    } catch (Throwable th4) {
                        com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.gps.pa.a.class);
                        str2 = null;
                    }
                    break;
                } else {
                    str2 = null;
                }
                LogInstrumentation.e(str2, exc2.toString());
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.gps.pa.a.class)) {
                    try {
                        aVar2 = com.facebook.appevents.gps.pa.a.f16050f;
                    } catch (Throwable th5) {
                        com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.appevents.gps.pa.a.class);
                        aVar2 = null;
                    }
                    break;
                } else {
                    aVar2 = null;
                }
                if (aVar2 == null) {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", exc2.toString());
                aVar2.a(bundle2, "gps_pa_failed");
                return;
        }
    }

    public final void onResult(Object obj) {
        String str;
        com.facebook.appevents.gps.a aVar;
        String str2;
        com.facebook.appevents.gps.a aVar2;
        int i2 = this.f16041a;
        obj.getClass();
        switch (i2) {
            case 0:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    str = null;
                } else {
                    try {
                        str = c.b;
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, c.class);
                        str = null;
                    }
                }
                LogInstrumentation.d(str, "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
                    aVar = null;
                } else {
                    try {
                        aVar = c.f16044d;
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, c.class);
                        aVar = null;
                    }
                }
                if (aVar != null) {
                    aVar.a(null, "gps_ara_succeed");
                    return;
                } else {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
            default:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.gps.pa.a.class)) {
                    str2 = null;
                } else {
                    try {
                        str2 = com.facebook.appevents.gps.pa.a.b;
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.gps.pa.a.class);
                        str2 = null;
                    }
                }
                LogInstrumentation.i(str2, "Successfully joined custom audience");
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.gps.pa.a.class)) {
                    aVar2 = null;
                } else {
                    try {
                        aVar2 = com.facebook.appevents.gps.pa.a.f16050f;
                    } catch (Throwable th4) {
                        com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.gps.pa.a.class);
                        aVar2 = null;
                    }
                }
                if (aVar2 != null) {
                    aVar2.a(null, "gps_pa_succeed");
                    return;
                } else {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
        }
    }
}
