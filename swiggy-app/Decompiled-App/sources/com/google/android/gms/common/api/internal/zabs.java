package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class zabs extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f20685a;
    public final com.google.net.cronet.okhttptransport.b b;

    public zabs(com.google.net.cronet.okhttptransport.b bVar) {
        this.b = bVar;
    }

    public final synchronized void a() {
        try {
            Context context = this.f20685a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f20685a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.b.G();
            a();
        }
    }
}
