package com.facebook.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzby;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.measurement.internal.a1;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.u0;
import java.io.Serializable;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16265a;
    public final Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16266c;

    public b() {
        this.f16265a = 0;
        this.b = new AtomicBoolean(false);
        this.f16266c = new LinkedBlockingDeque();
    }

    public IBinder a() throws InterruptedException {
        if (((AtomicBoolean) this.b).compareAndSet(true, true)) {
            defpackage.e.f("Binder already consumed");
            return null;
        }
        Object objTake = ((LinkedBlockingDeque) this.f16266c).take();
        objTake.getClass();
        return (IBinder) objTake;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i2 = this.f16265a;
        Object obj = this.f16266c;
        switch (i2) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) obj).put(iBinder);
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                break;
            default:
                u0 u0Var = (u0) obj;
                if (iBinder == null) {
                    h0 h0Var = u0Var.b.f21418i;
                    f1.d(h0Var);
                    h0Var.f21446j.b("Install Referrer connection returned with null binder");
                } else {
                    try {
                        zzbz zzbzVarZza = zzby.zza(iBinder);
                        if (zzbzVarZza == null) {
                            h0 h0Var2 = u0Var.b.f21418i;
                            f1.d(h0Var2);
                            h0Var2.f21446j.b("Install Referrer Service implementation was not found");
                        } else {
                            h0 h0Var3 = u0Var.b.f21418i;
                            f1.d(h0Var3);
                            h0Var3.o.b("Install Referrer Service connected");
                            a1 a1Var = u0Var.b.f21419j;
                            f1.d(a1Var);
                            a1Var.E(new androidx.camera.core.impl.utils.futures.j(this, zzbzVarZza, this));
                        }
                    } catch (RuntimeException e2) {
                        h0 h0Var4 = u0Var.b.f21418i;
                        f1.d(h0Var4);
                        h0Var4.f21446j.c("Exception occurred while calling Install Referrer API", e2);
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f16265a) {
            case 0:
                break;
            default:
                h0 h0Var = ((u0) this.f16266c).b.f21418i;
                f1.d(h0Var);
                h0Var.o.b("Install Referrer Service disconnected");
                break;
        }
    }

    public b(u0 u0Var, String str) {
        this.f16265a = 1;
        this.f16266c = u0Var;
        this.b = str;
    }

    private final void b(ComponentName componentName) {
    }
}
