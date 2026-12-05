package com.facebook.appevents.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.compose.ui.platform.m;
import androidx.work.j0;
import com.bumptech.glide.load.model.y;
import com.facebook.LoggingBehavior;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.internal.r;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16143a;

    public /* synthetic */ c(int i2) {
        this.f16143a = i2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivityCreated");
                d.b.execute(new androidx.camera.camera2.internal.i(6));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivityDestroyed");
                com.facebook.appevents.codeless.d dVar = com.facebook.appevents.codeless.d.f15975a;
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (!set.contains(com.facebook.appevents.codeless.d.class)) {
                    try {
                        com.facebook.appevents.codeless.g gVarS = com.facebook.appevents.codeless.g.f15986f.s();
                        if (!set.contains(gVarS)) {
                            try {
                                gVarS.f15991e.remove(Integer.valueOf(activity.hashCode()));
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, gVarS);
                            }
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.codeless.d.class);
                        return;
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                String str = d.f16144a;
                com.moengage.pushbase.a.I(loggingBehavior, str, "onActivityPaused");
                AtomicInteger atomicInteger = d.f16148f;
                int i3 = 0;
                if (atomicInteger.decrementAndGet() < 0) {
                    atomicInteger.set(0);
                    LogInstrumentation.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
                }
                d.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strR = x.R(activity);
                com.facebook.appevents.codeless.d dVar = com.facebook.appevents.codeless.d.f15975a;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.d.class)) {
                    try {
                        if (com.facebook.appevents.codeless.d.f15979f.get()) {
                            com.facebook.appevents.codeless.g.f15986f.s().c(activity);
                            com.facebook.appevents.codeless.k kVar = com.facebook.appevents.codeless.d.f15977d;
                            if (kVar != null) {
                                kVar.d();
                            }
                            SensorManager sensorManager = com.facebook.appevents.codeless.d.f15976c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(com.facebook.appevents.codeless.d.b);
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.codeless.d.class);
                    }
                }
                d.b.execute(new b(i3, strR, jCurrentTimeMillis));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivityResumed");
                d.f16154l = new WeakReference(activity);
                d.f16148f.incrementAndGet();
                d.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                d.f16152j = jCurrentTimeMillis;
                String strR = x.R(activity);
                com.facebook.appevents.codeless.l lVar = com.facebook.appevents.codeless.d.b;
                com.facebook.appevents.codeless.d dVar = com.facebook.appevents.codeless.d.f15975a;
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                int i3 = 1;
                if (!set.contains(com.facebook.appevents.codeless.d.class)) {
                    try {
                        if (com.facebook.appevents.codeless.d.f15979f.get()) {
                            com.facebook.appevents.codeless.g.f15986f.s().a(activity);
                            Context applicationContext = activity.getApplicationContext();
                            String strB = com.facebook.k.b();
                            o oVarB = q.b(strB);
                            if (oVarB == null || !oVarB.f16314f) {
                                set.contains(dVar);
                            } else {
                                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                                if (sensorManager != null) {
                                    com.facebook.appevents.codeless.d.f15976c = sensorManager;
                                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                    com.facebook.appevents.codeless.k kVar = new com.facebook.appevents.codeless.k(activity);
                                    com.facebook.appevents.codeless.d.f15977d = kVar;
                                    j0 j0Var = new j0(i3, oVarB, strB);
                                    if (!set.contains(lVar)) {
                                        try {
                                            lVar.f16018a = j0Var;
                                        } catch (Throwable th) {
                                            com.facebook.internal.instrument.crashshield.a.a(th, lVar);
                                        }
                                    }
                                    sensorManager.registerListener(lVar, defaultSensor, 2);
                                    if (oVarB.f16314f) {
                                        kVar.c();
                                    }
                                    break;
                                }
                            }
                            com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar);
                            break;
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.codeless.d.class);
                    }
                }
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.aam.a.class)) {
                    try {
                        if (com.facebook.appevents.aam.a.b) {
                            CopyOnWriteArraySet copyOnWriteArraySet = com.facebook.appevents.aam.c.f15943d;
                            if (!new HashSet(com.facebook.appevents.aam.c.a()).isEmpty()) {
                                HashMap map = com.facebook.appevents.aam.d.f15946e;
                                com.facebook.appevents.aam.b.f(activity);
                                break;
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.aam.a.class);
                    }
                }
                com.facebook.appevents.suggestedevents.d.d(activity);
                String str = d.f16155m;
                if (str != null && StringsKt.K(str, "ProxyBillingActivity", false) && !strR.equals("ProxyBillingActivity")) {
                    d.f16145c.execute(new m(7));
                }
                d.b.execute(new a(activity.getApplicationContext(), strR, jCurrentTimeMillis));
                d.f16155m = strR;
                break;
            default:
                g gVarA = g.b.a();
                if (gVarA != null) {
                    gVarA.b(activity);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i2 = this.f16143a;
        activity.getClass();
        bundle.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivitySaveInstanceState");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                d.f16153k++;
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivityStarted");
                break;
            default:
                g gVarA = g.b.a();
                if (gVarA != null) {
                    gVarA.b(activity);
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i2 = this.f16143a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, d.f16144a, "onActivityStopped");
                String str = com.facebook.appevents.g.f16031c;
                y yVar = com.facebook.appevents.e.f16022a;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    try {
                        com.facebook.appevents.e.b.execute(new m(5));
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.e.class);
                    }
                }
                d.f16153k--;
                break;
        }
    }
}
