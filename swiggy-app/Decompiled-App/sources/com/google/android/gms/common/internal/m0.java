package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.common.zzg;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f20779d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f20780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile zzg f20781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.common.stats.a f20782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f20783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f20784i;

    public m0(Context context, Looper looper) {
        l0 l0Var = new l0(this);
        this.f20780e = context.getApplicationContext();
        this.f20781f = new zzg(looper, l0Var);
        this.f20782g = com.google.android.gms.common.stats.a.b();
        this.f20783h = 5000L;
        this.f20784i = 300000L;
    }

    @Override // com.google.android.gms.common.internal.j
    public final ConnectionResult b(j0 j0Var, g0 g0Var, String str, Executor executor) {
        ConnectionResult connectionResultA;
        HashMap map = this.f20779d;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (executor == null) {
                    executor = null;
                }
                if (k0Var == null) {
                    k0Var = new k0(this, j0Var);
                    k0Var.f20772a.put(g0Var, g0Var);
                    connectionResultA = k0Var.a(executor, str);
                    map.put(j0Var, k0Var);
                } else {
                    this.f20781f.removeMessages(0, j0Var);
                    if (k0Var.f20772a.containsKey(g0Var)) {
                        String string = j0Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    k0Var.f20772a.put(g0Var, g0Var);
                    int i2 = k0Var.b;
                    if (i2 == 1) {
                        g0Var.onServiceConnected(k0Var.f20776f, k0Var.f20774d);
                    } else if (i2 == 2) {
                        connectionResultA = k0Var.a(executor, str);
                    }
                    connectionResultA = null;
                }
                if (k0Var.f20773c) {
                    return ConnectionResult.f20565f;
                }
                if (connectionResultA == null) {
                    connectionResultA = new ConnectionResult(-1, null, null);
                }
                return connectionResultA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
