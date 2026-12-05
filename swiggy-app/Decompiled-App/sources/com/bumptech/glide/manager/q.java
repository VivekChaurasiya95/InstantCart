package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.runtime.t0;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.api.common.WanType;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.juspay.hyperupi.UPIConstants;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile q f15514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static q f15515f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15516a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15518d;

    public q(int i2) {
        this.f15516a = i2;
        switch (i2) {
            case 3:
                this.f15517c = new Object();
                break;
            case 4:
            default:
                this.f15517c = Collections.newSetFromMap(new WeakHashMap());
                this.f15518d = new HashSet();
                break;
            case 5:
                break;
        }
    }

    public static q b(Context context) {
        if (f15514e == null) {
            synchronized (q.class) {
                try {
                    if (f15514e == null) {
                        f15514e = new q(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15514e;
    }

    public static q d() {
        if (f15515f == null) {
            f15515f = new q(5);
        }
        return f15515f;
    }

    public boolean a(com.bumptech.glide.request.c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f15517c).remove(cVar);
        if (!((HashSet) this.f15518d).remove(cVar) && !zRemove) {
            z = false;
        }
        if (z) {
            cVar.clear();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:84:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[SYNTHETIC] */
    public ConnectionQuality c(Context context) {
        boolean z;
        ConnectionQuality connectionQualityB = com.facebook.network.connectionclass.b.f16362a.b();
        String strZ = kotlin.jvm.internal.m.z(context);
        ConnectionQuality connectionQuality = (ConnectionQuality) this.f15517c;
        if (connectionQuality == null || connectionQuality == connectionQualityB) {
            if (connectionQuality != null || connectionQualityB == null) {
                String str = (String) this.f15518d;
                if ((str != null && !str.equals(strZ)) || ((String) this.f15518d) == null) {
                    this.f15518d = strZ;
                    this.b = true;
                    z = true;
                }
                if (!this.b || z) {
                    switch (strZ) {
                        case "2G":
                            return ConnectionQuality.POOR;
                        case "3G":
                            return ConnectionQuality.MODERATE;
                        case "LTE":
                        case "WIFI":
                            return ConnectionQuality.GOOD;
                        default:
                            return ConnectionQuality.MODERATE;
                    }
                }
                if (connectionQualityB != ConnectionQuality.UNKNOWN) {
                    return connectionQualityB;
                }
                switch (strZ.hashCode()) {
                    case 1621:
                        if (!strZ.equals("2G")) {
                        }
                        break;
                    case 1652:
                        if (!strZ.equals("3G")) {
                        }
                        break;
                    case 75709:
                        if (!strZ.equals(WanType.LTE)) {
                        }
                        break;
                    case 2664213:
                        if (!strZ.equals(UPIConstants.WIFI)) {
                        }
                        break;
                    default:
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    */
                /*
                    Method dump skipped, instruction units count: 262
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.q.c(android.content.Context):com.facebook.network.connectionclass.ConnectionQuality");
            }

            public void e() {
                if (this.b || ((HashSet) this.f15518d).isEmpty()) {
                    return;
                }
                t0 t0Var = (t0) this.f15517c;
                com.bumptech.glide.load.engine.p pVar = (com.bumptech.glide.load.engine.p) t0Var.f6799c;
                boolean z = false;
                t0Var.f6798a = ((ConnectivityManager) pVar.get()).getActiveNetwork() != null;
                try {
                    ((ConnectivityManager) pVar.get()).registerDefaultNetworkCallback((androidx.work.impl.constraints.trackers.g) t0Var.f6800d);
                    z = true;
                } catch (RuntimeException e2) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        LogInstrumentation.w("ConnectivityMonitor", "Failed to register callback", e2);
                    }
                }
                this.b = z;
            }

            public void f() {
                if (this.b) {
                    p0.b((p0) this.f15518d, (a1) this.f15517c);
                }
            }

            public long g(y yVar, long j2, boolean z, defpackage.e eVar) {
                p0 p0Var = (p0) this.f15518d;
                long jC = p0.c(p0Var, yVar, j2, z, false, eVar, false, null);
                if (!a1.a(jC, (a1) this.f15517c)) {
                    this.b = false;
                }
                p0Var.r(a1.c(jC) ? HandleState.Cursor : HandleState.Selection);
                return jC;
            }

            public void h(com.google.android.gms.tasks.o oVar) {
                synchronized (this.f15517c) {
                    try {
                        if (((ArrayDeque) this.f15518d) == null) {
                            this.f15518d = new ArrayDeque();
                        }
                        ((ArrayDeque) this.f15518d).add(oVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            public void i(Task task) {
                com.google.android.gms.tasks.o oVar;
                synchronized (this.f15517c) {
                    if (((ArrayDeque) this.f15518d) != null && !this.b) {
                        this.b = true;
                        while (true) {
                            synchronized (this.f15517c) {
                                try {
                                    oVar = (com.google.android.gms.tasks.o) ((ArrayDeque) this.f15518d).poll();
                                    if (oVar == null) {
                                        this.b = false;
                                        return;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            oVar.a(task);
                        }
                    }
                }
            }

            public String toString() {
                switch (this.f15516a) {
                    case 2:
                        StringBuilder sb = new StringBuilder();
                        sb.append(super.toString());
                        sb.append("{numRequests=");
                        sb.append(((Set) this.f15517c).size());
                        sb.append(", isPaused=");
                        return w.q(sb, this.b, "}");
                    default:
                        return super.toString();
                }
            }

            public q(boolean z, String str, String str2) {
                this.f15516a = 4;
                str.getClass();
                str2.getClass();
                this.b = z;
                this.f15517c = str;
                this.f15518d = str2;
            }

            public q(Context context) {
                this.f15516a = 0;
                this.f15518d = new HashSet();
                this.f15517c = new t0(new com.bumptech.glide.load.engine.p(new n(context)), new o(this));
            }

            public q(p0 p0Var) {
                this.f15516a = 1;
                this.f15518d = p0Var;
                this.b = true;
            }
        }
