package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final HashMap n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22649a;
    public final l b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f22655h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f22659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f22660m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22651d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f22652e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22653f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.work.multiprocess.n f22657j = new androidx.work.multiprocess.n(this, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f22658k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22650c = "AppUpdateService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f22656i = new WeakReference(null);

    public q(Context context, l lVar, Intent intent) {
        this.f22649a = context;
        this.b = lVar;
        this.f22655h = intent;
    }

    public static /* bridge */ /* synthetic */ void b(q qVar, m mVar) {
        h hVar = qVar.f22660m;
        l lVar = qVar.b;
        ArrayList arrayList = qVar.f22651d;
        int i2 = 0;
        if (hVar != null || qVar.f22654g) {
            if (!qVar.f22654g) {
                mVar.run();
                return;
            } else {
                lVar.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(mVar);
                return;
            }
        }
        lVar.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(mVar);
        p pVar = new p(qVar, i2);
        qVar.f22659l = pVar;
        qVar.f22654g = true;
        if (qVar.f22649a.bindService(qVar.f22655h, pVar, 1)) {
            return;
        }
        lVar.d("Failed to bind to the service.", new Object[0]);
        qVar.f22654g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).c(new zzy());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22650c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22650c, 10);
                    handlerThread.start();
                    map.put(this.f22650c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22650c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(com.google.android.gms.tasks.i iVar) {
        synchronized (this.f22653f) {
            this.f22652e.remove(iVar);
        }
        a().post(new n(this, 0));
    }

    public final void d() {
        HashSet hashSet = this.f22652e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.tasks.i) it.next()).c(new RemoteException(String.valueOf(this.f22650c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
