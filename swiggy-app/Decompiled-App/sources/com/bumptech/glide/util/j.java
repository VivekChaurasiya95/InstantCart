package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f15612a = new LinkedHashMap(100, 0.75f, true);
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15613c;

    public j(long j2) {
        this.b = j2;
    }

    public final synchronized Object a(Object obj) {
        i iVar;
        iVar = (i) this.f15612a.get(obj);
        return iVar != null ? iVar.f15611a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j2 = iB;
        if (j2 >= this.b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f15613c += j2;
        }
        i iVar = (i) this.f15612a.put(obj, obj2 == null ? null : new i(obj2, iB));
        if (iVar != null) {
            this.f15613c -= (long) iVar.b;
            if (!iVar.f15611a.equals(obj2)) {
                c(obj, iVar.f15611a);
            }
        }
        e(this.b);
        return iVar != null ? iVar.f15611a : null;
    }

    public final synchronized void e(long j2) {
        while (this.f15613c > j2) {
            Iterator it = this.f15612a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            i iVar = (i) entry.getValue();
            this.f15613c -= (long) iVar.b;
            Object key = entry.getKey();
            it.remove();
            c(key, iVar.f15611a);
        }
    }
}
