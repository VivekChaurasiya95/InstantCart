package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.util.c f15145a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15146c;

    public a0(Class cls, Class cls2, Class cls3, List list, androidx.core.util.c cVar) {
        this.f15145a = cVar;
        if (list.isEmpty()) {
            com.google.gson.internal.c.t("Must not be empty.");
            throw null;
        }
        this.b = list;
        this.f15146c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final c0 a(int i2, int i3, com.bumptech.glide.load.g gVar, com.bumptech.glide.load.data.f fVar, h0 h0Var) {
        androidx.core.util.c cVar = this.f15145a;
        Object objAcquire = cVar.acquire();
        com.bumptech.glide.e.h(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            List list2 = this.b;
            int size = list2.size();
            c0 c0VarA = null;
            for (int i4 = 0; i4 < size; i4++) {
                try {
                    c0VarA = ((m) list2.get(i4)).a(i2, i3, gVar, fVar, h0Var);
                } catch (GlideException e2) {
                    list.add(e2);
                }
                if (c0VarA != null) {
                    break;
                }
            }
            if (c0VarA == null) {
                throw new GlideException(this.f15146c, new ArrayList(list));
            }
            cVar.a(list);
            return c0VarA;
        } catch (Throwable th) {
            cVar.a(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
