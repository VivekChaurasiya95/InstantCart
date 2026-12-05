package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f20767a = new Object();
    public static m0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f20768c;

    public static m0 a(Context context) {
        synchronized (f20767a) {
            try {
                if (b == null) {
                    b = new m0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public abstract ConnectionResult b(j0 j0Var, g0 g0Var, String str, Executor executor);

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        j0 j0Var = new j0(str, str2, z);
        m0 m0Var = (m0) this;
        c0.j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = m0Var.f20779d;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (k0Var == null) {
                    String string = j0Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!k0Var.f20772a.containsKey(serviceConnection)) {
                    String string2 = j0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                k0Var.f20772a.remove(serviceConnection);
                if (k0Var.f20772a.isEmpty()) {
                    m0Var.f20781f.sendMessageDelayed(m0Var.f20781f.obtainMessage(0, j0Var), m0Var.f20783h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
