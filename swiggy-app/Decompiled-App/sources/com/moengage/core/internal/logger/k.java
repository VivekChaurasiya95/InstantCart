package com.moengage.core.internal.logger;

import android.content.Context;
import com.moengage.core.internal.model.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24186a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f24187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f24189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f24190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedBlockingQueue f24191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.text.pgs.c f24192h;

    public k(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        this.f24186a = context;
        this.b = tVar;
        this.f24187c = Collections.synchronizedList(new ArrayList());
        this.f24189e = new Object();
        this.f24190f = Executors.newSingleThreadExecutor();
        this.f24191g = new LinkedBlockingQueue();
        Boolean bool = Boolean.FALSE;
        com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(14);
        cVar.b = bool;
        this.f24192h = cVar;
    }

    public final void a() {
        List list = this.f24187c;
        ArrayList arrayList = new ArrayList(list);
        this.f24188d = 0;
        list.clear();
        this.f24191g.put(arrayList);
        if (((Boolean) this.f24192h.b).booleanValue()) {
            return;
        }
        try {
            this.b.c().d(new com.appsflyer.internal.i(this, 18));
        } catch (Throwable unused) {
        }
    }
}
