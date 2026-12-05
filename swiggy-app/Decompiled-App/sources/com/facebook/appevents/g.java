package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.iap.r;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Date;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Pair;
import kotlin.collections.z;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f16031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f16032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AppEventsLogger$FlushBehavior f16033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f16034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f16035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f16036h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16037a;
    public final AccessTokenAppIdPair b;

    static {
        String canonicalName = g.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f16031c = canonicalName;
        f16033e = AppEventsLogger$FlushBehavior.AUTO;
        f16034f = new Object();
    }

    public g(String str, String str2) {
        com.facebook.appevents.cloudbridge.c.W();
        this.f16037a = str;
        Date date = AccessToken.f15879l;
        AccessToken accessTokenV = f.v();
        if (accessTokenV == null || new Date().after(accessTokenV.f15881a) || !(str2 == null || str2.equals(accessTokenV.f15887h))) {
            if (str2 == null) {
                com.facebook.k.a();
                str2 = com.facebook.k.b();
            }
            this.b = new AccessTokenAppIdPair(null, str2);
        } else {
            this.b = new AccessTokenAppIdPair(accessTokenV.f15884e, com.facebook.k.b());
        }
        com.moengage.pushbase.a.B();
    }

    public static final String a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            return f16035g;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final ScheduledThreadPoolExecutor b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            return f16032d;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final Object c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            return f16034f;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static void f(g gVar, String str, Double d2, Bundle bundle, boolean z, UUID uuid) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            gVar.e(str, d2, bundle, z, uuid, null);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
        }
    }

    public final void d(String str, Bundle bundle) {
        g gVar;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            gVar = this;
            try {
                f(gVar, str, null, bundle, false, com.facebook.appevents.internal.d.b());
            } catch (Throwable th) {
                th = th;
                com.facebook.internal.instrument.crashshield.a.a(th, gVar);
            }
        } catch (Throwable th2) {
            th = th2;
            gVar = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    public final void e(String str, Double d2, Bundle bundle, boolean z, UUID uuid, l lVar) {
        l lVar2;
        Bundle bundle2;
        boolean zContains;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z && com.facebook.appevents.internal.i.c() && (str.equals("fb_mobile_purchase") || str.equals("Subscribe") || str.equals("StartTrial"))) {
                LogInstrumentation.w(f16031c, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                if ((com.facebook.internal.l.b(FeatureManager$Feature.AndroidManualImplicitPurchaseDedupe) && str.equals("fb_mobile_purchase")) || (com.facebook.internal.l.b(FeatureManager$Feature.AndroidManualImplicitSubsDedupe) && (str.equals("Subscribe") || str.equals("StartTrial")))) {
                    Double dE = com.facebook.appevents.iap.n.e(d2, bundle);
                    Currency currencyB = com.facebook.appevents.iap.n.b(bundle);
                    if (dE == null || currencyB == null) {
                        lVar2 = lVar;
                        bundle2 = bundle;
                    } else {
                        Pair pairA = com.facebook.appevents.iap.n.a(r.e(z.c(new com.facebook.appevents.iap.a(str, dE.doubleValue(), currencyB)), System.currentTimeMillis(), false, z.c(new Pair(bundle, lVar))), bundle, lVar);
                        bundle2 = (Bundle) pairA.f87263a;
                        lVar2 = (l) pairA.b;
                    }
                } else {
                    lVar2 = lVar;
                    bundle2 = bundle;
                }
            } else {
                lVar2 = lVar;
                bundle2 = bundle;
            }
            if (com.facebook.internal.n.b("app_events_killswitch", com.facebook.k.b(), false)) {
                com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            com.facebook.appevents.integrity.b bVar = com.facebook.appevents.integrity.b.f16120a;
            if (set.contains(com.facebook.appevents.integrity.b.class)) {
                zContains = false;
            } else {
                try {
                    if (com.facebook.appevents.integrity.b.b) {
                        zContains = com.facebook.appevents.integrity.b.f16121c.contains(str);
                    }
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.integrity.b.class);
                }
                zContains = false;
            }
            if (zContains) {
                return;
            }
            Pair pairS = com.moengage.pushbase.a.s(bundle2, lVar2, z);
            Bundle bundle3 = (Bundle) pairS.f87263a;
            l lVar3 = (l) pairS.b;
            try {
                if (!com.facebook.appevents.integrity.e.f16127a.c(bundle3)) {
                    com.facebook.appevents.integrity.g.b(bundle3, str);
                }
                com.facebook.appevents.integrity.a.a(bundle3);
                com.facebook.appevents.integrity.d.e(bundle3, str);
                com.facebook.appevents.integrity.h.d(bundle3);
                com.facebook.appevents.integrity.e.b(bundle3);
                com.moengage.pushbase.a.p(new AppEvent(this.f16037a, str, d2, bundle3, z, com.facebook.appevents.internal.d.f16153k == 0, uuid, lVar3), this.b);
            } catch (FacebookException e2) {
                com.moengage.pushbase.a aVar2 = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", e2.toString());
            } catch (JSONException e3) {
                com.moengage.pushbase.a aVar3 = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e3.toString());
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
        }
    }

    public final void g(Bundle bundle, String str) {
        g gVar;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            gVar = this;
            try {
                f(gVar, str, null, bundle, true, com.facebook.appevents.internal.d.b());
            } catch (Throwable th) {
                th = th;
                com.facebook.internal.instrument.crashshield.a.a(th, gVar);
            }
        } catch (Throwable th2) {
            th = th2;
            gVar = this;
        }
    }

    public final void h(BigDecimal bigDecimal, Currency currency, Bundle bundle, l lVar) {
        Throwable th;
        g gVar;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                com.moengage.pushbase.a aVar2 = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                gVar = this;
                try {
                    gVar.e("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, true, com.facebook.appevents.internal.d.b(), lVar);
                    try {
                        if (com.moengage.pushbase.a.w() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                            e.c(FlushReason.EAGER_FLUSHING_EVENT);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.facebook.internal.instrument.crashshield.a.a(th, gVar);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    com.facebook.internal.instrument.crashshield.a.a(th, gVar);
                }
            } catch (Throwable th4) {
                th = th4;
                gVar = this;
            }
        } catch (Throwable th5) {
            th = th5;
            gVar = this;
        }
    }

    public g(Context context, String str) {
        this(x.R(context), str);
    }
}
