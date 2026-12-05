package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements org.slf4j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f90830a = false;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f90831c = new LinkedBlockingQueue();

    @Override // org.slf4j.a
    public final synchronized org.slf4j.b b(String str) {
        d dVar;
        dVar = (d) this.b.get(str);
        if (dVar == null) {
            dVar = new d(str, this.f90831c, this.f90830a);
            this.b.put(str, dVar);
        }
        return dVar;
    }
}
