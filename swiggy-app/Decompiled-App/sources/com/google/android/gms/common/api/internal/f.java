package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zao;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends zao {
    public final void a(com.google.android.gms.common.api.s sVar, com.google.android.gms.common.api.r rVar) {
        int i2 = BasePendingResult.zad;
        com.google.android.gms.common.internal.c0.i(sVar);
        sendMessage(obtainMessage(1, new Pair(sVar, rVar)));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 != 2) {
                Log.wtf("BasePendingResult", androidx.camera.camera2.internal.l.u(new StringBuilder(String.valueOf(i2).length() + 34), "Don't know how to handle message: ", i2), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.f20589h);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        com.google.android.gms.common.api.s sVar = (com.google.android.gms.common.api.s) pair.first;
        com.google.android.gms.common.api.r rVar = (com.google.android.gms.common.api.r) pair.second;
        try {
            r0 r0Var = (r0) sVar;
            synchronized (r0Var.b) {
                if (rVar.getStatus().a()) {
                } else {
                    r0Var.a(rVar.getStatus());
                }
            }
        } catch (RuntimeException e2) {
            BasePendingResult.zal(rVar);
            throw e2;
        }
    }
}
