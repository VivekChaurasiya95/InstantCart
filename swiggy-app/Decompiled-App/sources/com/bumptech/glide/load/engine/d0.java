package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements h, com.bumptech.glide.load.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f15197a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15199d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.d f15200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f15201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.bumptech.glide.load.model.u f15203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f15204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e0 f15205j;

    public d0(i iVar, l lVar) {
        this.b = iVar;
        this.f15197a = lVar;
    }

    @Override // com.bumptech.glide.load.data.c
    public final void b(Exception exc) {
        this.f15197a.a(this.f15205j, exc, this.f15203h.f15380c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.h
    public final boolean c() {
        List list;
        ArrayList arrayListD;
        ArrayList arrayListA = this.b.a();
        boolean z = false;
        if (!arrayListA.isEmpty()) {
            i iVar = this.b;
            com.bumptech.glide.j jVarA = iVar.f15236c.a();
            Class<?> cls = iVar.f15237d.getClass();
            Class cls2 = iVar.f15240g;
            Class cls3 = iVar.f15244k;
            androidx.compose.foundation.text.input.internal.n nVar = jVarA.f15101h;
            com.bumptech.glide.util.l lVar = (com.bumptech.glide.util.l) ((AtomicReference) nVar.b).getAndSet(null);
            if (lVar == null) {
                lVar = new com.bumptech.glide.util.l(cls, cls2, cls3);
            } else {
                lVar.f15615a = cls;
                lVar.b = cls2;
                lVar.f15616c = cls3;
            }
            synchronized (((androidx.collection.g) nVar.f4810c)) {
                list = (List) ((androidx.collection.g) nVar.f4810c).get(lVar);
            }
            ((AtomicReference) nVar.b).set(lVar);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                androidx.work.impl.model.m mVar = jVarA.f15095a;
                synchronized (mVar) {
                    arrayListD = ((com.bumptech.glide.load.model.b0) mVar.f12634a).d(cls);
                }
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : jVarA.f15096c.j((Class) it.next(), cls2)) {
                        if (!jVarA.f15099f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                androidx.compose.foundation.text.input.internal.n nVar2 = jVarA.f15101h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((androidx.collection.g) nVar2.f4810c)) {
                    ((androidx.collection.g) nVar2.f4810c).put(new com.bumptech.glide.util.l(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.f15201f;
                    if (list3 != null && this.f15202g < list3.size()) {
                        this.f15203h = null;
                        while (!z && this.f15202g < this.f15201f.size()) {
                            List list4 = this.f15201f;
                            int i2 = this.f15202g;
                            this.f15202g = i2 + 1;
                            com.bumptech.glide.load.model.v vVar = (com.bumptech.glide.load.model.v) list4.get(i2);
                            File file = this.f15204i;
                            i iVar2 = this.b;
                            this.f15203h = vVar.b(file, iVar2.f15238e, iVar2.f15239f, iVar2.f15242i);
                            if (this.f15203h != null && this.b.c(this.f15203h.f15380c.a()) != null) {
                                this.f15203h.f15380c.e(this.b.o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i3 = this.f15199d + 1;
                    this.f15199d = i3;
                    if (i3 >= list2.size()) {
                        int i4 = this.f15198c + 1;
                        this.f15198c = i4;
                        if (i4 >= arrayListA.size()) {
                            break;
                        }
                        this.f15199d = 0;
                    }
                    com.bumptech.glide.load.d dVar = (com.bumptech.glide.load.d) arrayListA.get(this.f15198c);
                    Class cls5 = (Class) list2.get(this.f15199d);
                    com.bumptech.glide.load.j jVarE = this.b.e(cls5);
                    i iVar3 = this.b;
                    this.f15205j = new e0(iVar3.f15236c.f15075a, dVar, iVar3.n, iVar3.f15238e, iVar3.f15239f, jVarE, cls5, iVar3.f15242i);
                    File fileL = iVar3.f15241h.a().l(this.f15205j);
                    this.f15204i = fileL;
                    if (fileL != null) {
                        this.f15200e = dVar;
                        this.f15201f = this.b.f15236c.a().f(fileL);
                        this.f15202g = 0;
                    }
                }
            } else if (!File.class.equals(this.b.f15244k)) {
                StringBuilder sb = new StringBuilder("Failed to find any load path from ");
                sb.append(this.b.f15237d.getClass());
                com.google.gson.internal.c.p(sb, " to ", this.b.f15244k);
                return false;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.h
    public final void cancel() {
        com.bumptech.glide.load.model.u uVar = this.f15203h;
        if (uVar != null) {
            uVar.f15380c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.c
    public final void f(Object obj) {
        this.f15197a.d(this.f15200e, obj, this.f15203h.f15380c, DataSource.RESOURCE_DISK_CACHE, this.f15205j);
    }
}
