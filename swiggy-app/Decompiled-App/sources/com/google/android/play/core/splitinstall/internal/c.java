package com.google.android.play.core.splitinstall.internal;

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

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final HashMap n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22786a;
    public final com.google.android.play.core.appupdate.internal.l b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f22792h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.play.core.appupdate.internal.p f22796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f22797m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22788d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f22789e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22790f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.play.core.review.internal.g f22794j = new com.google.android.play.core.review.internal.g(this, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f22795k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22787c = "SplitInstallService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f22793i = new WeakReference(null);

    public c(Context context, com.google.android.play.core.appupdate.internal.l lVar, Intent intent) {
        this.f22786a = context;
        this.b = lVar;
        this.f22792h = intent;
    }

    public static void b(c cVar, com.google.android.play.core.splitinstall.d dVar) {
        k kVar = cVar.f22797m;
        com.google.android.play.core.appupdate.internal.l lVar = cVar.b;
        ArrayList<s> arrayList = cVar.f22788d;
        if (kVar != null || cVar.f22791g) {
            if (!cVar.f22791g) {
                dVar.run();
                return;
            } else {
                lVar.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(dVar);
                return;
            }
        }
        lVar.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(dVar);
        com.google.android.play.core.appupdate.internal.p pVar = new com.google.android.play.core.appupdate.internal.p(cVar, 2);
        cVar.f22796l = pVar;
        cVar.f22791g = true;
        if (cVar.f22786a.bindService(cVar.f22792h, pVar, 1)) {
            return;
        }
        lVar.d("Failed to bind to the service.", new Object[0]);
        cVar.f22791g = false;
        for (s sVar : arrayList) {
            zzag zzagVar = new zzag("Failed to bind to the service.");
            com.google.android.gms.tasks.i iVar = sVar.f22815a;
            if (iVar != null) {
                iVar.c(zzagVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22787c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22787c, 10);
                    handlerThread.start();
                    map.put(this.f22787c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22787c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(com.google.android.gms.tasks.i iVar) {
        synchronized (this.f22790f) {
            this.f22789e.remove(iVar);
        }
        a().post(new b(this, 1));
    }

    public final void d() {
        HashSet hashSet = this.f22789e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.tasks.i) it.next()).c(new RemoteException(String.valueOf(this.f22787c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
