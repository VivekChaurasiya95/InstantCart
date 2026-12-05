package com.google.android.play.core.review.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final HashMap n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22736a;
    public final androidx.camera.camera2.internal.compat.workaround.b b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f22742h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f22746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f22747m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22738d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f22739e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22740f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f22744j = new g(this, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f22745k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22737c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f22743i = new WeakReference(null);

    public j(Context context, androidx.camera.camera2.internal.compat.workaround.b bVar, Intent intent) {
        this.f22736a = context;
        this.b = bVar;
        this.f22742h = intent;
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22737c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22737c, 10);
                    handlerThread.start();
                    map.put(this.f22737c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22737c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void b() {
        synchronized (this.f22740f) {
            try {
                Iterator it = this.f22739e.iterator();
                while (it.hasNext()) {
                    ((com.google.android.gms.tasks.i) it.next()).c(new RemoteException(String.valueOf(this.f22737c).concat(" : Binder has died.")));
                }
                this.f22739e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
