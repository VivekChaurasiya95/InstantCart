package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.base.zao;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends zao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20711a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(c cVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.b = cVar;
        this.f20711a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i2);
            LogInstrumentation.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i3 = d.f20695a;
        c cVar = this.b;
        Context context = this.f20711a;
        int iC = cVar.c(context, i3);
        if (cVar.f(iC)) {
            Intent intentB = cVar.b(context, iC, "n");
            cVar.i(context, iC, intentB == null ? null : org.slf4j.helpers.g.A(context, intentB));
        }
    }
}
