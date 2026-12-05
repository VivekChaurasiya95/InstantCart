package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.internal.base.zak;
import com.google.android.gms.internal.base.zao;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status q = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object r = new Object();
    public static h s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f20624a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TelemetryData f20625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.gms.common.internal.service.b f20626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f20627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.common.c f20628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.n f20629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f20630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f20631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f20632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public z f20633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.collection.h f20634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.collection.h f20635m;
    public final zao n;
    public volatile boolean o;

    public h(Context context, Looper looper) {
        com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
        this.f20624a = 10000L;
        this.b = false;
        this.f20630h = new AtomicInteger(1);
        this.f20631i = new AtomicInteger(0);
        this.f20632j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f20633k = null;
        this.f20634l = new androidx.collection.h(0);
        this.f20635m = new androidx.collection.h(0);
        this.o = true;
        this.f20627e = context;
        zao zaoVar = new zao(looper, this);
        this.n = zaoVar;
        this.f20628f = cVar;
        this.f20629g = new androidx.compose.foundation.text.input.internal.n(9);
        PackageManager packageManager = context.getPackageManager();
        if (com.google.android.gms.dynamite.f.f20940f == null) {
            com.google.android.gms.dynamite.f.f20940f = Boolean.valueOf(kotlin.jvm.internal.m.H() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (com.google.android.gms.dynamite.f.f20940f.booleanValue()) {
            this.o = false;
        }
        zaoVar.sendMessage(zaoVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (r) {
            try {
                h hVar = s;
                if (hVar != null) {
                    hVar.f20631i.incrementAndGet();
                    zao zaoVar = hVar.n;
                    zaoVar.sendMessageAtFrontOfQueue(zaoVar.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status d(a aVar, ConnectionResult connectionResult) {
        String str = aVar.b.f20596c;
        String strValueOf = String.valueOf(connectionResult);
        return new Status(17, androidx.camera.camera2.internal.l.w(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), connectionResult.f20567c, connectionResult);
    }

    public static h e(Context context) {
        h hVar;
        HandlerThread handlerThread;
        synchronized (r) {
            if (s == null) {
                synchronized (com.google.android.gms.common.internal.j.f20767a) {
                    try {
                        handlerThread = com.google.android.gms.common.internal.j.f20768c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            com.google.android.gms.common.internal.j.f20768c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = com.google.android.gms.common.internal.j.f20768c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = com.google.android.gms.common.c.f20693c;
                s = new h(applicationContext, looper);
            }
            hVar = s;
        }
        return hVar;
    }

    public final c0 b(com.google.android.gms.common.api.k kVar) {
        a apiKey = kVar.getApiKey();
        ConcurrentHashMap concurrentHashMap = this.f20632j;
        c0 c0Var = (c0) concurrentHashMap.get(apiKey);
        if (c0Var == null) {
            c0Var = new c0(this, kVar);
            concurrentHashMap.put(apiKey, c0Var);
        }
        if (c0Var.b.requiresSignIn()) {
            this.f20635m.add(apiKey);
        }
        c0Var.o();
        return c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    public final void c(com.google.android.gms.tasks.i iVar, int i2, com.google.android.gms.common.api.k kVar) {
        h0 h0Var;
        h hVar;
        if (i2 != 0) {
            a apiKey = kVar.getApiKey();
            if (g()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) com.google.android.gms.common.internal.q.a().f20790a;
                boolean zA1 = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.b) {
                        boolean z = rootTelemetryConfiguration.f20746c;
                        c0 c0Var = (c0) this.f20632j.get(apiKey);
                        if (c0Var != null) {
                            Object obj = c0Var.b;
                            if (obj instanceof com.google.android.gms.common.internal.f) {
                                com.google.android.gms.common.internal.f fVar = (com.google.android.gms.common.internal.f) obj;
                                if (!fVar.hasConnectionInfo() || fVar.isConnecting()) {
                                    zA1 = z;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = h0.a(c0Var, fVar, i2);
                                    if (connectionTelemetryConfigurationA != null) {
                                        c0Var.f20616l++;
                                        zA1 = connectionTelemetryConfigurationA.A1();
                                    }
                                }
                            }
                        } else {
                            zA1 = z;
                        }
                    }
                    h0Var = null;
                    hVar = this;
                }
                hVar = this;
                h0Var = new h0(hVar, i2, apiKey, zA1 ? System.currentTimeMillis() : 0L, zA1 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                h0Var = null;
                hVar = this;
            }
            if (h0Var != null) {
                com.google.android.gms.tasks.q qVar = iVar.f21802a;
                zao zaoVar = hVar.n;
                Objects.requireNonNull(zaoVar);
                qVar.b(new androidx.work.impl.utils.taskexecutor.b(zaoVar, 2), h0Var);
            }
        }
    }

    public final void f(z zVar) {
        synchronized (r) {
            try {
                if (this.f20633k != zVar) {
                    this.f20633k = zVar;
                    this.f20634l.clear();
                }
                this.f20634l.addAll(zVar.f20681f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        int i2;
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) com.google.android.gms.common.internal.q.a().f20790a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f20629g.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(203400000, -1);
        }
        return i2 == -1 || i2 == 0;
    }

    public final com.google.android.gms.tasks.q h(com.google.android.gms.common.api.k kVar, q qVar, y yVar, Runnable runnable) {
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        c(iVar, qVar.c(), kVar);
        k0 k0Var = new k0(new u0(new l0(qVar, yVar, runnable), iVar), this.f20631i.get(), kVar);
        zao zaoVar = this.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(8, k0Var));
        return iVar.f21802a;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:147:0x032a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0334  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v13 com.google.android.gms.common.api.internal.c0, still in use, count: 2, list:
          (r2v13 com.google.android.gms.common.api.internal.c0) from 0x02ea: IGET (r2v13 com.google.android.gms.common.api.internal.c0) A[WRAPPED] (LINE:747) com.google.android.gms.common.api.internal.c0.g int
          (r2v13 com.google.android.gms.common.api.internal.c0) from 0x02f0: PHI (r2 I:??) = (r2v10 com.google.android.gms.common.api.internal.c0), (r2v13 com.google.android.gms.common.api.internal.c0) binds: [B:141:0x02ef, B:193:0x02f0] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.h.handleMessage(android.os.Message):boolean");
    }

    public final boolean i(ConnectionResult connectionResult, int i2) {
        PendingIntent pendingIntentA;
        com.google.android.gms.common.c cVar = this.f20628f;
        cVar.getClass();
        Context context = this.f20627e;
        if (!com.google.android.gms.common.wrappers.b.b(context)) {
            boolean zA = connectionResult.a();
            int i3 = connectionResult.b;
            if (zA) {
                pendingIntentA = connectionResult.f20567c;
            } else {
                pendingIntentA = null;
                Intent intentB = cVar.b(context, i3, null);
                if (intentB != null) {
                    pendingIntentA = org.slf4j.helpers.g.A(context, intentB);
                }
            }
            if (pendingIntentA != null) {
                int i4 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntentA);
                intent.putExtra("failing_client_id", i2);
                intent.putExtra("notify_manager", true);
                cVar.i(context, i3, PendingIntent.getActivity(context, 0, intent, zak.zaa | 134217728));
                return true;
            }
        }
        return false;
    }

    public final void j(ConnectionResult connectionResult, int i2) {
        if (i(connectionResult, i2)) {
            return;
        }
        zao zaoVar = this.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(5, i2, 0, connectionResult));
    }
}
