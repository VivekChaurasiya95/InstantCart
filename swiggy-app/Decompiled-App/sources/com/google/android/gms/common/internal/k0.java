package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20772a = new HashMap();
    public int b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f20774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f20775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f20776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f20777g;

    public k0(m0 m0Var, j0 j0Var) {
        this.f20777g = m0Var;
        this.f20775e = j0Var;
    }

    public final ConnectionResult a(Executor executor, String str) {
        try {
            Intent intentA = d0.a(this.f20777g.f20780e, this.f20775e);
            this.b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(com.google.android.gms.common.util.j.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                m0 m0Var = this.f20777g;
                com.google.android.gms.common.stats.a aVar = m0Var.f20782g;
                Context context = m0Var.f20780e;
                j0 j0Var = this.f20775e;
                boolean zD = aVar.d(context, str, intentA, this, 4225, executor);
                this.f20773c = zD;
                if (zD) {
                    m0Var.f20781f.sendMessageDelayed(m0Var.f20781f.obtainMessage(1, j0Var), m0Var.f20784i);
                    return ConnectionResult.f20565f;
                }
                this.b = 2;
                try {
                    m0Var.f20782g.c(m0Var.f20780e, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ConnectionResult(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (zzaf e2) {
            return e2.f20814a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m0 m0Var = this.f20777g;
        synchronized (m0Var.f20779d) {
            try {
                m0Var.f20781f.removeMessages(1, this.f20775e);
                this.f20774d = iBinder;
                this.f20776f = componentName;
                Iterator it = this.f20772a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m0 m0Var = this.f20777g;
        synchronized (m0Var.f20779d) {
            try {
                m0Var.f20781f.removeMessages(1, this.f20775e);
                this.f20774d = null;
                this.f20776f = componentName;
                Iterator it = this.f20772a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
