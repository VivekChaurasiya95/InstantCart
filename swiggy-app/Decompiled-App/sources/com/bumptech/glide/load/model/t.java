package com.bumptech.glide.load.model;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final ArrayDeque b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15378a;

    static {
        char[] cArr = com.bumptech.glide.util.n.f15618a;
        b = new ArrayDeque(0);
    }

    public static t a(Object obj) {
        t tVar;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            tVar = (t) arrayDeque.poll();
        }
        if (tVar == null) {
            tVar = new t();
        }
        tVar.f15378a = obj;
        return tVar;
    }

    public final void b() {
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t) && this.f15378a.equals(((t) obj).f15378a);
    }

    public final int hashCode() {
        return this.f15378a.hashCode();
    }
}
