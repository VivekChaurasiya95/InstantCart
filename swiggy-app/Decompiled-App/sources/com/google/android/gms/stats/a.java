package com.google.android.gms.stats;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.y;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;
import com.google.android.gms.common.util.h;
import com.google.android.gms.common.util.i;
import com.google.android.gms.internal.stats.zzb;
import com.google.android.gms.internal.stats.zzh;
import com.google.android.gms.internal.stats.zzi;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static volatile ScheduledExecutorService n;
    public static final Object o = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21788a;
    public final PowerManager.WakeLock b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f21790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f21792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zzb f21794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f21795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f21796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f21797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f21798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f21799m;

    public a(Context context, String str) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f21788a = new Object();
        this.f21789c = 0;
        this.f21792f = new HashSet();
        this.f21793g = true;
        this.f21795i = c.f20892a;
        this.f21797k = new HashMap();
        this.f21798l = new AtomicInteger(0);
        c0.g(str, "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f21794h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f21796j = str;
        } else {
            this.f21796j = str.length() != 0 ? "*gcore*:".concat(str) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb.toString());
        }
        this.b = powerManager.newWakeLock(1, str);
        Method method = i.f20900a;
        synchronized (i.class) {
            Boolean bool = i.f20903e;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = androidx.compose.ui.graphics.b.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                i.f20903e = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i2 = h.f20899a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoB = com.google.android.gms.common.wrappers.c.a(context).b(0, packageName);
                    if (applicationInfoB == null) {
                        LogInstrumentation.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i3 = applicationInfoB.uid;
                        workSource = new WorkSource();
                        i.a(workSource, i3, packageName);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    LogInstrumentation.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e2) {
                    Log.wtf("WakeLock", e2.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = n;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (o) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = n;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        zzh.zza();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        n = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f21799m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public final void a(long j2) {
        this.f21798l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, 31622400000L), 1L);
        if (j2 > 0) {
            jMax = Math.min(j2, jMax);
        }
        synchronized (this.f21788a) {
            try {
                if (!b()) {
                    this.f21794h = zzb.zza(false, null);
                    this.b.acquire();
                    this.f21795i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f21789c++;
                if (this.f21793g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.f21797k.get(null);
                if (bVar == null) {
                    bVar = new b();
                    this.f21797k.put(null, bVar);
                }
                bVar.f21800a++;
                this.f21795i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j3 > this.f21791e) {
                    this.f21791e = j3;
                    ScheduledFuture scheduledFuture = this.f21790d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f21790d = this.f21799m.schedule(new y(this, 27), jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (this.f21788a) {
            z = this.f21789c > 0;
        }
        return z;
    }

    public final void c() {
        if (this.f21798l.decrementAndGet() < 0) {
            LogInstrumentation.e("WakeLock", String.valueOf(this.f21796j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f21788a) {
            try {
                if (this.f21793g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f21797k.containsKey(null)) {
                    b bVar = (b) this.f21797k.get(null);
                    if (bVar != null) {
                        int i2 = bVar.f21800a - 1;
                        bVar.f21800a = i2;
                        if (i2 == 0) {
                            this.f21797k.remove(null);
                        }
                    }
                } else {
                    LogInstrumentation.w("WakeLock", String.valueOf(this.f21796j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f21792f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        e.c();
    }

    public final void e() {
        synchronized (this.f21788a) {
            try {
                if (b()) {
                    if (this.f21793g) {
                        int i2 = this.f21789c - 1;
                        this.f21789c = i2;
                        if (i2 > 0) {
                            return;
                        }
                    } else {
                        this.f21789c = 0;
                    }
                    d();
                    Iterator it = this.f21797k.values().iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f21800a = 0;
                    }
                    this.f21797k.clear();
                    ScheduledFuture scheduledFuture = this.f21790d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f21790d = null;
                        this.f21791e = 0L;
                    }
                    if (this.b.isHeld()) {
                        try {
                            try {
                                this.b.release();
                                if (this.f21794h != null) {
                                    this.f21794h = null;
                                }
                            } catch (RuntimeException e2) {
                                if (!e2.getClass().equals(RuntimeException.class)) {
                                    throw e2;
                                }
                                LogInstrumentation.e("WakeLock", String.valueOf(this.f21796j).concat(" failed to release!"), e2);
                                if (this.f21794h != null) {
                                    this.f21794h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f21794h != null) {
                                this.f21794h = null;
                            }
                            throw th;
                        }
                    } else {
                        LogInstrumentation.e("WakeLock", String.valueOf(this.f21796j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
