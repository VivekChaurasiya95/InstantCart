package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f20778a;

    public /* synthetic */ l0(m0 m0Var) {
        this.f20778a = m0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 0) {
            m0 m0Var = this.f20778a;
            synchronized (m0Var.f20779d) {
                try {
                    j0 j0Var = (j0) message.obj;
                    k0 k0Var = (k0) m0Var.f20779d.get(j0Var);
                    if (k0Var != null && k0Var.f20772a.isEmpty()) {
                        if (k0Var.f20773c) {
                            j0 j0Var2 = k0Var.f20775e;
                            m0 m0Var2 = k0Var.f20777g;
                            m0Var2.f20781f.removeMessages(1, j0Var2);
                            m0Var2.f20782g.c(m0Var2.f20780e, k0Var);
                            k0Var.f20773c = false;
                            k0Var.b = 2;
                        }
                        m0Var.f20779d.remove(j0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        m0 m0Var3 = this.f20778a;
        synchronized (m0Var3.f20779d) {
            try {
                j0 j0Var3 = (j0) message.obj;
                k0 k0Var2 = (k0) m0Var3.f20779d.get(j0Var3);
                if (k0Var2 != null && k0Var2.b == 3) {
                    String strValueOf = String.valueOf(j0Var3);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    LogInstrumentation.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = k0Var2.f20776f;
                    if (componentName == null) {
                        j0Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = j0Var3.b;
                        c0.i(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    k0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
