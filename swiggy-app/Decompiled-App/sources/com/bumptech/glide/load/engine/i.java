package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry$MissingComponentException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15235a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.h f15236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class f15240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f15241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.bumptech.glide.load.g f15242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f15243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class f15244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15246m;
    public com.bumptech.glide.load.d n;
    public Priority o;
    public o p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.f15246m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.f15246m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i2 = 0; i2 < size; i2++) {
                com.bumptech.glide.load.model.u uVar = (com.bumptech.glide.load.model.u) arrayListB.get(i2);
                com.bumptech.glide.load.d dVar = uVar.f15379a;
                List list = uVar.b;
                if (!arrayList.contains(dVar)) {
                    arrayList.add(uVar.f15379a);
                }
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (!arrayList.contains(list.get(i3))) {
                        arrayList.add(list.get(i3));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.f15245l;
        ArrayList arrayList = this.f15235a;
        if (!z) {
            this.f15245l = true;
            arrayList.clear();
            List listF = this.f15236c.a().f(this.f15237d);
            int size = listF.size();
            for (int i2 = 0; i2 < size; i2++) {
                com.bumptech.glide.load.model.u uVarB = ((com.bumptech.glide.load.model.v) listF.get(i2)).b(this.f15237d, this.f15238e, this.f15239f, this.f15242i);
                if (uVarB != null) {
                    arrayList.add(uVarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a0 c(Class cls) {
        a0 a0Var;
        Class cls2;
        Class cls3;
        Class cls4;
        a0 a0Var2;
        ArrayList arrayList;
        com.bumptech.glide.load.resource.transcode.a aVar;
        Class cls5 = cls;
        com.bumptech.glide.j jVarA = this.f15236c.a();
        Class cls6 = this.f15240g;
        Class cls7 = this.f15244k;
        com.bumptech.glide.provider.b bVar = jVarA.f15102i;
        com.bumptech.glide.util.l lVar = (com.bumptech.glide.util.l) bVar.b.getAndSet(null);
        if (lVar == null) {
            lVar = new com.bumptech.glide.util.l();
        }
        lVar.f15615a = cls5;
        lVar.b = cls6;
        lVar.f15616c = cls7;
        synchronized (bVar.f15535a) {
            a0Var = (a0) bVar.f15535a.get(lVar);
        }
        bVar.b.set(lVar);
        jVarA.f15102i.getClass();
        if (com.bumptech.glide.provider.b.f15534c.equals(a0Var)) {
            return null;
        }
        if (a0Var != null) {
            return a0Var;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls8 : jVarA.f15096c.j(cls5, cls6)) {
            for (Class cls9 : jVarA.f15099f.b(cls8, cls7)) {
                androidx.work.impl.model.c cVar = jVarA.f15096c;
                synchronized (cVar) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) cVar.f12620a).iterator();
                    while (it.hasNext()) {
                        List<com.bumptech.glide.provider.c> list = (List) ((HashMap) cVar.b).get((String) it.next());
                        if (list != null) {
                            for (com.bumptech.glide.provider.c cVar2 : list) {
                                if (cVar2.f15536a.isAssignableFrom(cls5) && cls8.isAssignableFrom(cVar2.b)) {
                                    arrayList.add(cVar2.f15537c);
                                }
                            }
                        }
                    }
                }
                com.bumptech.glide.load.resource.transcode.c cVar3 = jVarA.f15099f;
                synchronized (cVar3) {
                    if (cls9.isAssignableFrom(cls8)) {
                        aVar = com.bumptech.glide.load.resource.transcode.d.b;
                    } else {
                        Iterator it2 = cVar3.f15489a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            com.bumptech.glide.load.resource.transcode.b bVar2 = (com.bumptech.glide.load.resource.transcode.b) it2.next();
                            if (bVar2.f15487a.isAssignableFrom(cls8) && cls9.isAssignableFrom(bVar2.b)) {
                                aVar = bVar2.f15488c;
                                break;
                            }
                            cls5 = cls;
                        }
                    }
                }
                arrayList2.add(new m(cls5, cls8, cls9, arrayList, aVar, jVarA.f15103j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            a0Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            a0Var2 = new a0(cls2, cls3, cls4, arrayList2, jVarA.f15103j);
        }
        com.bumptech.glide.provider.b bVar3 = jVarA.f15102i;
        synchronized (bVar3.f15535a) {
            bVar3.f15535a.put(new com.bumptech.glide.util.l(cls2, cls3, cls4), a0Var2 != null ? a0Var2 : com.bumptech.glide.provider.b.f15534c);
        }
        return a0Var2;
    }

    public final com.bumptech.glide.load.a d(Object obj) {
        com.bumptech.glide.load.a aVar;
        com.bumptech.glide.load.resource.transcode.c cVar = this.f15236c.a().b;
        Class<?> cls = obj.getClass();
        synchronized (cVar) {
            Iterator it = cVar.f15489a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                com.bumptech.glide.provider.a aVar2 = (com.bumptech.glide.provider.a) it.next();
                if (aVar2.f15533a.isAssignableFrom(cls)) {
                    aVar = aVar2.b;
                    break;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        final Class<?> cls2 = obj.getClass();
        throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            {
                super(androidx.compose.ui.unit.a.m(cls2, "Failed to find source encoder for data class: "));
            }
        };
    }

    public final com.bumptech.glide.load.j e(Class cls) {
        com.bumptech.glide.load.j jVar = (com.bumptech.glide.load.j) this.f15243j.get(cls);
        if (jVar == null) {
            for (Map.Entry entry : this.f15243j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    jVar = (com.bumptech.glide.load.j) entry.getValue();
                    break;
                }
            }
        }
        if (jVar != null) {
            return jVar;
        }
        if (!this.f15243j.isEmpty() || !this.q) {
            return com.bumptech.glide.load.resource.d.b;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.l(cls, "Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods."));
        return null;
    }
}
