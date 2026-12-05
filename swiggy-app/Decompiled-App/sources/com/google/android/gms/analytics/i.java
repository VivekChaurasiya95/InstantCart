package com.google.android.gms.analytics;

import com.google.android.gms.common.internal.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.browser.customtabs.d f20300a;
    public final com.google.android.gms.common.util.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f20305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f20306h;

    public i(i iVar) {
        this.f20300a = iVar.f20300a;
        this.b = iVar.b;
        this.f20302d = iVar.f20302d;
        this.f20303e = iVar.f20303e;
        this.f20306h = new ArrayList(iVar.f20306h);
        this.f20305g = new HashMap(iVar.f20305g.size());
        for (Map.Entry entry : iVar.f20305g.entrySet()) {
            j jVarD = d((Class) entry.getKey());
            ((j) entry.getValue()).zzc(jVarD);
            this.f20305g.put((Class) entry.getKey(), jVarD);
        }
    }

    public static j d(Class cls) {
        try {
            return (j) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e2) {
            if (e2 instanceof InstantiationException) {
                kotlinx.io.a.t("dataType doesn't have default constructor", e2);
                return null;
            }
            if (e2 instanceof IllegalAccessException) {
                kotlinx.io.a.t("dataType default constructor is not accessible", e2);
                return null;
            }
            if (e2 instanceof ReflectiveOperationException) {
                kotlinx.io.a.t("Linkage exception", e2);
                return null;
            }
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public final j a(Class cls) {
        HashMap map = this.f20305g;
        j jVar = (j) map.get(cls);
        if (jVar != null) {
            return jVar;
        }
        j jVarD = d(cls);
        map.put(cls, jVarD);
        return jVarD;
    }

    public final j b(Class cls) {
        return (j) this.f20305g.get(cls);
    }

    public final void c(j jVar) {
        c0.i(jVar);
        Class<?> cls = jVar.getClass();
        if (cls.getSuperclass() == j.class) {
            jVar.zzc(a(cls));
        } else {
            kotlinx.io.a.w();
        }
    }

    public i(androidx.browser.customtabs.d dVar, com.google.android.gms.common.util.b bVar) {
        c0.i(bVar);
        this.f20300a = dVar;
        this.b = bVar;
        this.f20305g = new HashMap();
        this.f20306h = new ArrayList();
    }
}
