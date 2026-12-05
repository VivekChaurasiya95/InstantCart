package com.facebook.appevents.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.node.w1;
import androidx.room.v;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.r;
import com.facebook.w;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f16167a = new l();
    public static final long[] b = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final void b(Context context, String str, String str2) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(l.class)) {
            return;
        }
        try {
            context.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            com.facebook.appevents.g gVar = new com.facebook.appevents.g(str, str2);
            com.facebook.k kVar = com.facebook.k.f16347a;
            if (w.c()) {
                gVar.d("fb_mobile_activate_app", bundle);
            }
            String str3 = com.facebook.appevents.g.f16031c;
            if (com.moengage.pushbase.a.w() == AppEventsLogger$FlushBehavior.EXPLICIT_ONLY || set.contains(gVar)) {
                return;
            }
            try {
                com.facebook.appevents.e.c(FlushReason.EXPLICIT);
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, gVar);
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, l.class);
        }
    }

    public static final void d(String str, w1 w1Var, String str2) {
        Long l2;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(l.class) || w1Var == null) {
            return;
        }
        try {
            Long l3 = (Long) w1Var.f7907f;
            if (l3 == null) {
                l3 = 0L;
            }
            long jLongValue = l3.longValue();
            l lVar = f16167a;
            if (jLongValue < 0) {
                lVar.c();
                jLongValue = 0;
            }
            Long l4 = (Long) w1Var.f7904c;
            long jLongValue2 = (l4 == null || (l2 = (Long) w1Var.f7905d) == null) ? 0L : l2.longValue() - l4.longValue();
            if (jLongValue2 < 0) {
                lVar.c();
                jLongValue2 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", w1Var.b);
            Locale locale = Locale.ROOT;
            int i2 = 0;
            if (!set.contains(l.class)) {
                int i3 = 0;
                while (true) {
                    try {
                        long[] jArr = b;
                        if (i3 >= 19 || jArr[i3] >= jLongValue) {
                            break;
                        } else {
                            i3++;
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, l.class);
                    }
                }
                i2 = i3;
            }
            bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1)));
            v vVar = (v) w1Var.f7908g;
            bundle.putString("fb_mobile_launch_source", vVar != null ? vVar.toString() : "Unclassified");
            Long l5 = (Long) w1Var.f7905d;
            bundle.putLong("_logTime", (l5 != null ? l5.longValue() : 0L) / 1000);
            com.facebook.appevents.g gVar = new com.facebook.appevents.g(str, str2);
            double d2 = jLongValue2 / 1000.0d;
            com.facebook.k kVar = com.facebook.k.f16347a;
            if (!w.c() || com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar)) {
                return;
            }
            try {
                com.facebook.appevents.g.f(gVar, "fb_mobile_deactivate_app", Double.valueOf(d2), bundle, false, d.b());
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, gVar);
            }
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, l.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {, blocks: (B:11:0x0018, B:15:0x0022, B:23:0x0036, B:29:0x004a, B:21:0x0031, B:18:0x002d, B:26:0x0046), top: B:44:0x0018, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public g a() {
        g gVar;
        g gVar2 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            gVar = null;
        } else {
            try {
                gVar = g.f16158c;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, g.class);
                gVar = null;
            }
        }
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            if (!com.facebook.k.f16357l.get()) {
                return null;
            }
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                if (gVar2 == null) {
                    gVar2 = new g();
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                        try {
                            g.f16158c = gVar2;
                        } catch (Throwable th2) {
                            com.facebook.internal.instrument.crashshield.a.a(th2, g.class);
                        }
                    }
                }
                return gVar2;
            }
            try {
                gVar2 = g.f16158c;
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, g.class);
            }
            if (gVar2 == null) {
                gVar2 = new g();
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                    g.f16158c = gVar2;
                }
            }
            return gVar2;
            throw th;
        }
    }

    public void c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            com.moengage.pushbase.a aVar = r.f16328d;
            com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.internal.l", "Clock skew detected");
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
