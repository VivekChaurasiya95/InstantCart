package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f22871a;

    public /* synthetic */ d(e eVar) {
        this.f22871a = eVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        e eVar = this.f22871a;
        eVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        eVar.a().post(new b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        e eVar = this.f22871a;
        eVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        eVar.a().post(new c(this));
    }
}
