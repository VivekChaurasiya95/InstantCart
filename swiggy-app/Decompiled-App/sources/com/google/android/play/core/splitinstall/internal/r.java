package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.appupdate.internal.l f22810a;
    public final IntentFilter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f22812d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.play.core.appupdate.internal.j f22813e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f22814f = false;

    public r(com.google.android.play.core.appupdate.internal.l lVar, IntentFilter intentFilter, Context context) {
        this.f22810a = lVar;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.f22811c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        com.google.android.play.core.appupdate.internal.j jVar;
        if ((this.f22814f || !this.f22812d.isEmpty()) && this.f22813e == null) {
            com.google.android.play.core.appupdate.internal.j jVar2 = new com.google.android.play.core.appupdate.internal.j(this, 1);
            this.f22813e = jVar2;
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.f22811c;
            IntentFilter intentFilter = this.b;
            if (i2 >= 33) {
                context.registerReceiver(jVar2, intentFilter, 2);
            } else {
                context.registerReceiver(jVar2, intentFilter);
            }
        }
        if (this.f22814f || !this.f22812d.isEmpty() || (jVar = this.f22813e) == null) {
            return;
        }
        this.f22811c.unregisterReceiver(jVar);
        this.f22813e = null;
    }
}
