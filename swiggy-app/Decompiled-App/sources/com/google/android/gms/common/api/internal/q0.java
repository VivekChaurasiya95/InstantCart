package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zao;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends zao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f20663a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, Looper looper) {
        super(looper);
        this.f20663a = r0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 != 0) {
            if (i2 == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                LogInstrumentation.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
                throw runtimeException;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 59);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i2);
            LogInstrumentation.e("TransformedResultImpl", sb.toString());
            return;
        }
        com.google.android.gms.common.api.q qVar = (com.google.android.gms.common.api.q) message.obj;
        r0 r0Var = this.f20663a;
        synchronized (r0Var.b) {
            try {
                r0 r0Var2 = r0Var.f20665a;
                com.google.android.gms.common.internal.c0.i(r0Var2);
                if (qVar == null) {
                    r0Var2.a(new Status(13, "Transform returned null", null, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
