package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f20636a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f20637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20639e;

    public h0(h hVar, int i2, a aVar, long j2, long j3) {
        this.f20636a = hVar;
        this.b = i2;
        this.f20637c = aVar;
        this.f20638d = j2;
        this.f20639e = j3;
    }

    public static ConnectionTelemetryConfiguration a(c0 c0Var, com.google.android.gms.common.internal.f fVar, int i2) {
        ConnectionTelemetryConfiguration telemetryConfiguration = fVar.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.z1()) {
            return null;
        }
        int[] iArrX1 = telemetryConfiguration.x1();
        if (iArrX1 == null) {
            int[] iArrY1 = telemetryConfiguration.y1();
            if (iArrY1 != null && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.i(i2, iArrY1)) {
                return null;
            }
        } else if (!in.swiggy.android.widget.list.unserviceable.restaurant.di.b.i(i2, iArrX1)) {
            return null;
        }
        if (c0Var.f20616l < telemetryConfiguration.a()) {
            return telemetryConfiguration;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        long j3;
        h hVar = this.f20636a;
        if (hVar.g()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) com.google.android.gms.common.internal.q.a().f20790a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.b) {
                c0 c0Var = (c0) hVar.f20632j.get(this.f20637c);
                if (c0Var != null) {
                    Object obj = c0Var.b;
                    if (obj instanceof com.google.android.gms.common.internal.f) {
                        com.google.android.gms.common.internal.f fVar = (com.google.android.gms.common.internal.f) obj;
                        long j4 = this.f20638d;
                        boolean z = j4 > 0;
                        int gCoreServiceId = fVar.getGCoreServiceId();
                        if (rootTelemetryConfiguration != null) {
                            z &= rootTelemetryConfiguration.f20746c;
                            int i8 = rootTelemetryConfiguration.f20747d;
                            int iA = rootTelemetryConfiguration.f20748e;
                            i2 = rootTelemetryConfiguration.f20745a;
                            if (fVar.hasConnectionInfo() && !fVar.isConnecting()) {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = a(c0Var, fVar, this.b);
                                if (connectionTelemetryConfigurationA == null) {
                                    return;
                                }
                                boolean z2 = connectionTelemetryConfigurationA.A1() && j4 > 0;
                                iA = connectionTelemetryConfigurationA.a();
                                z = z2;
                            }
                            i4 = i8;
                            i3 = iA;
                        } else {
                            i2 = 0;
                            i3 = 100;
                            i4 = 5000;
                        }
                        int iElapsedRealtime = -1;
                        if (task.r()) {
                            i7 = 0;
                            i6 = 0;
                        } else if (task.p()) {
                            i6 = -1;
                            i7 = 100;
                        } else {
                            Exception excM = task.m();
                            if (excM instanceof ApiException) {
                                Status status = ((ApiException) excM).f20577a;
                                i5 = status.f20591a;
                                ConnectionResult connectionResult = status.f20593d;
                                if (connectionResult != null) {
                                    i6 = connectionResult.b;
                                }
                                i7 = i5;
                            } else {
                                i5 = 101;
                            }
                            i6 = -1;
                            i7 = i5;
                        }
                        if (z) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f20639e);
                            j2 = j4;
                            j3 = jCurrentTimeMillis;
                        } else {
                            j2 = 0;
                            j3 = 0;
                        }
                        i0 i0Var = new i0(new MethodInvocation(this.b, i7, i6, j2, j3, null, null, gCoreServiceId, iElapsedRealtime), i2, i4, i3);
                        zao zaoVar = hVar.n;
                        zaoVar.sendMessage(zaoVar.obtainMessage(18, i0Var));
                    }
                }
            }
        }
    }
}
