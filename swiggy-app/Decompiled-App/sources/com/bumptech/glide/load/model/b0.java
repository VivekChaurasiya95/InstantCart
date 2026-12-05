package com.bumptech.glide.load.model;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f15326e = new e(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g0 f15327f = new g0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.z f15330d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15328a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f15329c = new HashSet();
    public final e b = f15326e;

    public b0(androidx.work.impl.model.z zVar) {
        this.f15330d = zVar;
    }

    public final synchronized void a(Class cls, Class cls2, w wVar) {
        a0 a0Var = new a0(cls, cls2, wVar);
        ArrayList arrayList = this.f15328a;
        arrayList.add(arrayList.size(), a0Var);
    }

    public final synchronized v b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f15328a.iterator();
            boolean z = false;
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                a0 a0Var = (a0) it.next();
                if (this.f15329c.contains(a0Var)) {
                    z = true;
                } else {
                    if (!a0Var.f15322a.isAssignableFrom(cls) || !a0Var.b.isAssignableFrom(cls2)) {
                        z2 = false;
                    }
                    if (z2) {
                        this.f15329c.add(a0Var);
                        arrayList.add(a0Var.f15323c.a(this));
                        this.f15329c.remove(a0Var);
                    }
                }
            }
            if (arrayList.size() > 1) {
                e eVar = this.b;
                androidx.work.impl.model.z zVar = this.f15330d;
                eVar.getClass();
                return new b(2, arrayList, zVar);
            }
            if (arrayList.size() == 1) {
                return (v) arrayList.get(0);
            }
            if (!z) {
                throw new Registry$NoModelLoaderAvailableException(cls, cls2);
            }
            return f15327f;
        } catch (Throwable th) {
            this.f15329c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (a0 a0Var : this.f15328a) {
                if (!this.f15329c.contains(a0Var) && a0Var.f15322a.isAssignableFrom(cls)) {
                    this.f15329c.add(a0Var);
                    arrayList.add(a0Var.f15323c.a(this));
                    this.f15329c.remove(a0Var);
                }
            }
        } catch (Throwable th) {
            this.f15329c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (a0 a0Var : this.f15328a) {
            if (!arrayList.contains(a0Var.b) && a0Var.f15322a.isAssignableFrom(cls)) {
                arrayList.add(a0Var.b);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15328a.iterator();
        while (it.hasNext()) {
            a0 a0Var = (a0) it.next();
            if (a0Var.f15322a.isAssignableFrom(m.class) && a0Var.b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(a0Var.f15323c);
            }
        }
        return arrayList;
    }
}
