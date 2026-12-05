package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22648a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f22648a = i2;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i2 = this.f22648a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj;
                qVar.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                qVar.a().post(new o(this, iBinder));
                break;
            case 1:
                com.google.android.play.core.review.internal.j jVar = (com.google.android.play.core.review.internal.j) obj;
                jVar.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                jVar.a().post(new com.google.android.play.core.review.internal.h(this, iBinder));
                break;
            default:
                com.google.android.play.core.splitinstall.internal.c cVar = (com.google.android.play.core.splitinstall.internal.c) obj;
                cVar.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                cVar.a().post(new com.google.android.play.core.splitinstall.internal.a(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i2 = this.f22648a;
        int i3 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj;
                qVar.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                qVar.a().post(new n(this, 1));
                break;
            case 1:
                com.google.android.play.core.review.internal.j jVar = (com.google.android.play.core.review.internal.j) obj;
                jVar.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                jVar.a().post(new com.google.android.play.core.review.internal.i(this, i3));
                break;
            default:
                com.google.android.play.core.splitinstall.internal.c cVar = (com.google.android.play.core.splitinstall.internal.c) obj;
                cVar.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                cVar.a().post(new com.google.android.play.core.splitinstall.internal.b(this, 0));
                break;
        }
    }
}
