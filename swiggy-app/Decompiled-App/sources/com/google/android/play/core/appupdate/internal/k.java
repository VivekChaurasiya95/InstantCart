package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f22640a;
    public final IntentFilter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f22642d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f22643e = null;

    public k(l lVar, IntentFilter intentFilter, Context context) {
        this.f22640a = lVar;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.f22641c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        j jVar;
        HashSet hashSet = this.f22642d;
        boolean zIsEmpty = hashSet.isEmpty();
        Context context = this.f22641c;
        if (!zIsEmpty && this.f22643e == null) {
            j jVar2 = new j(this, 0);
            this.f22643e = jVar2;
            int i2 = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.b;
            if (i2 >= 33) {
                context.registerReceiver(jVar2, intentFilter, 2);
            } else {
                context.registerReceiver(jVar2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (jVar = this.f22643e) == null) {
            return;
        }
        context.unregisterReceiver(jVar);
        this.f22643e = null;
    }
}
