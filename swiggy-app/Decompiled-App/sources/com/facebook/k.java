package com.facebook;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import androidx.work.impl.b0;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager$Feature;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.y0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f16347a = new k();
    public static final HashSet b = y0.c(LoggingBehavior.DEVELOPER_ERRORS);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Executor f16348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f16349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f16350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile String f16351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Boolean f16352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Context f16353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f16354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ReentrantLock f16355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f16356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicBoolean f16357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile String f16358m;
    public static final androidx.work.impl.model.p n;
    public static boolean o;

    static {
        new AtomicLong(65536L);
        f16354i = 64206;
        f16355j = new ReentrantLock();
        f16356k = "v16.0";
        f16357l = new AtomicBoolean(false);
        f16358m = "facebook.com";
        n = new androidx.work.impl.model.p(15);
    }

    public static final Context a() {
        com.facebook.appevents.cloudbridge.c.W();
        Context context = f16353h;
        if (context != null) {
            return context;
        }
        Intrinsics.l("applicationContext");
        throw null;
    }

    public static final String b() {
        com.facebook.appevents.cloudbridge.c.W();
        String str = f16349d;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = f16355j;
        reentrantLock.lock();
        try {
            if (f16348c == null) {
                f16348c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            reentrantLock.unlock();
            Executor executor = f16348c;
            if (executor != null) {
                return executor;
            }
            defpackage.e.f("Required value was null.");
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String d() {
        Date date = AccessToken.f15879l;
        AccessToken accessTokenV = com.facebook.appevents.f.v();
        String str = accessTokenV != null ? accessTokenV.f15890k : null;
        String str2 = f16358m;
        if (str != null) {
            if (str.equals("gaming")) {
                return x.t(str2, "facebook.com", "fb.gg", false);
            }
            if (str.equals("instagram")) {
                return x.t(str2, "facebook.com", "instagram.com", false);
            }
        }
        return str2;
    }

    public static final boolean e(Context context) {
        context.getClass();
        com.facebook.appevents.cloudbridge.c.W();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean f() {
        return o;
    }

    public static final void g(LoggingBehavior loggingBehavior) {
        loggingBehavior.getClass();
        synchronized (b) {
        }
    }

    public static final void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            applicationInfo.getClass();
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f16349d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    if (x.x(lowerCase, "fb", false)) {
                        f16349d = str.substring(2);
                    } else {
                        f16349d = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f16350e == null) {
                f16350e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f16351f == null) {
                f16351f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f16354i == 64206) {
                f16354i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f16352g == null) {
                f16352g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final synchronized void i(Context context) {
        ActivityInfo activityInfo;
        boolean zA;
        try {
            if (f16357l.get()) {
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            int i2 = 1;
            if (packageManager != null) {
                try {
                    activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
                } catch (PackageManager.NameNotFoundException unused) {
                    activityInfo = null;
                }
            } else {
                activityInfo = null;
            }
            if (activityInfo == null) {
                LogInstrumentation.w("com.facebook.appevents.cloudbridge.c", "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
            }
            if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                LogInstrumentation.w("com.facebook.appevents.cloudbridge.c", "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            f16353h = applicationContext;
            com.google.android.play.core.appupdate.b.W(context);
            Context context2 = f16353h;
            if (context2 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            h(context2);
            String str = f16349d;
            if (str == null || str.length() == 0) {
                throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
            }
            String str2 = f16351f;
            if (str2 == null || str2.length() == 0) {
                throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
            }
            f16357l.set(true);
            w wVar = w.f16408a;
            int i3 = 0;
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(w.class)) {
                zA = false;
            } else {
                try {
                    w.f16408a.e();
                    zA = w.f16410d.a();
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, w.class);
                    zA = false;
                }
            }
            if (zA) {
                o = true;
            }
            Context context3 = f16353h;
            if (context3 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            if ((context3 instanceof Application) && w.c()) {
                Context context4 = f16353h;
                if (context4 == null) {
                    Intrinsics.l("applicationContext");
                    throw null;
                }
                com.facebook.appevents.internal.d.c((Application) context4, f16349d);
            } else {
                com.facebook.appevents.iap.p.l();
            }
            com.facebook.appevents.internal.g gVarA = com.facebook.appevents.internal.g.b.a();
            if (gVarA != null) {
                Context context5 = f16353h;
                if (context5 == null) {
                    Intrinsics.l("applicationContext");
                    throw null;
                }
                Application application = (Application) context5;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVarA)) {
                    try {
                        application.registerActivityLifecycleCallbacks(new com.facebook.appevents.internal.c(i2));
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, gVarA);
                    }
                }
            }
            com.facebook.internal.q.d();
            com.facebook.internal.t tVar = com.facebook.internal.t.f16333a;
            int i4 = 8;
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.internal.t.class)) {
                try {
                    if (com.facebook.internal.t.f16334c.compareAndSet(false, true)) {
                        c().execute(new androidx.compose.ui.platform.m(i4));
                    }
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.internal.t.class);
                }
            }
            BoltsMeasurementEventListener boltsMeasurementEventListener = BoltsMeasurementEventListener.b;
            Context context6 = f16353h;
            if (context6 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            kotlin.jvm.internal.u.z(context6);
            j jVar = new j(i3);
            androidx.work.impl.model.e eVar = new androidx.work.impl.model.e(8);
            eVar.f12623c = new CountDownLatch(1);
            c().execute(new FutureTask(new b0(i2, eVar, jVar)));
            com.facebook.internal.l.a(new androidx.work.impl.model.p(16), FeatureManager$Feature.Instrument);
            com.facebook.internal.l.a(new androidx.work.impl.model.p(17), FeatureManager$Feature.AppEvents);
            int i5 = 18;
            com.facebook.internal.l.a(new androidx.work.impl.model.p(i5), FeatureManager$Feature.ChromeCustomTabsPrefetching);
            com.facebook.internal.l.a(new androidx.work.impl.model.p(i5), FeatureManager$Feature.IgnoreAppSwitchToLoggedOut);
            com.facebook.internal.l.a(new androidx.work.impl.model.p(i5), FeatureManager$Feature.BypassAppSwitch);
            c().execute(new FutureTask(new j(i2)));
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
