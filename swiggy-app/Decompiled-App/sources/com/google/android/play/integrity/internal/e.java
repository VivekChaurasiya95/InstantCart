package com.google.android.play.integrity.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final HashMap o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22872a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22873c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f22878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f22879i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f22883m;
    public IInterface n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22874d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f22875e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22876f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.work.multiprocess.n f22881k = new androidx.work.multiprocess.n(this, 2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f22882l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f22880j = new WeakReference(null);

    public e(Context context, t tVar, String str, Intent intent, x xVar) {
        this.f22872a = context;
        this.b = tVar;
        this.f22873c = str;
        this.f22878h = intent;
        this.f22879i = xVar;
    }

    public static /* bridge */ /* synthetic */ void b(e eVar, u uVar) {
        IInterface iInterface = eVar.n;
        t tVar = eVar.b;
        ArrayList arrayList = eVar.f22874d;
        if (iInterface != null || eVar.f22877g) {
            if (!eVar.f22877g) {
                uVar.run();
                return;
            } else {
                tVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(uVar);
                return;
            }
        }
        tVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(uVar);
        d dVar = new d(eVar);
        eVar.f22883m = dVar;
        eVar.f22877g = true;
        if (eVar.f22872a.bindService(eVar.f22878h, dVar, 1)) {
            return;
        }
        tVar.b("Failed to bind to the service.", new Object[0]);
        eVar.f22877g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(new af());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22873c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22873c, 10);
                    handlerThread.start();
                    map.put(this.f22873c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22873c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(com.google.android.gms.tasks.i iVar) {
        synchronized (this.f22876f) {
            this.f22875e.remove(iVar);
        }
        a().post(new w(this));
    }

    public final void d() {
        HashSet hashSet = this.f22875e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.tasks.i) it.next()).c(new RemoteException(String.valueOf(this.f22873c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
