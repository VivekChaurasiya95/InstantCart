package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 implements ServiceConnection, com.google.android.gms.common.internal.b, com.google.android.gms.common.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f21364a;
    public volatile i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u2 f21365c;

    public c3(u2 u2Var) {
        this.f21365c = u2Var;
    }

    @Override // com.google.android.gms.common.internal.b
    public final void onConnected(Bundle bundle) {
        com.google.android.gms.common.internal.c0.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            boolean z = false;
            try {
                com.google.android.gms.common.internal.c0.i(this.b);
                this.f21365c.zzl().E(new androidx.camera.core.impl.utils.futures.j(this, (c0) this.b.getService(), z, 17));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.f21364a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.c
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.c0.e("MeasurementServiceConnection.onConnectionFailed");
        h0 h0Var = ((f1) this.f21365c.b).f21418i;
        if (h0Var == null || !h0Var.f21545c) {
            h0Var = null;
        }
        if (h0Var != null) {
            h0Var.f21446j.c("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f21364a = false;
            this.b = null;
        }
        this.f21365c.zzl().E(new d3(this, 1));
    }

    @Override // com.google.android.gms.common.internal.b
    public final void onConnectionSuspended(int i2) {
        com.google.android.gms.common.internal.c0.e("MeasurementServiceConnection.onConnectionSuspended");
        u2 u2Var = this.f21365c;
        u2Var.zzj().n.b("Service connection suspended");
        u2Var.zzl().E(new d3(this, 0));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.c0.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            boolean z = false;
            if (iBinder == null) {
                this.f21364a = false;
                this.f21365c.zzj().f21443g.b("Service connected with null binder");
                return;
            }
            Object e0Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    e0Var = iInterfaceQueryLocalInterface instanceof c0 ? (c0) iInterfaceQueryLocalInterface : new e0(iBinder);
                    this.f21365c.zzj().o.b("Bound to IMeasurementService interface");
                } else {
                    this.f21365c.zzj().f21443g.c("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f21365c.zzj().f21443g.b("Service connect failed to get IMeasurementService");
            }
            if (e0Var == null) {
                this.f21364a = false;
                try {
                    com.google.android.gms.common.stats.a aVarB = com.google.android.gms.common.stats.a.b();
                    u2 u2Var = this.f21365c;
                    aVarB.c(((f1) u2Var.b).f21411a, u2Var.f21652d);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f21365c.zzl().E(new com.google.common.util.concurrent.h(this, e0Var, z, 18));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.c0.e("MeasurementServiceConnection.onServiceDisconnected");
        u2 u2Var = this.f21365c;
        u2Var.zzj().n.b("Service disconnected");
        u2Var.zzl().E(new androidx.camera.core.impl.utils.futures.j(this, componentName, false, 16));
    }
}
