package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.compose.foundation.text.input.internal.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f15157a = new n(6);
    public final g b = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15158c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f15159d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15161f;

    public h(int i2) {
        this.f15160e = i2;
    }

    public final void a(int i2, Class cls) {
        NavigableMap navigableMapF = f(cls);
        Integer num = (Integer) navigableMapF.get(Integer.valueOf(i2));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapF.remove(Integer.valueOf(i2));
                return;
            } else {
                navigableMapF.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
    }

    public final void b(int i2) {
        while (this.f15161f > i2) {
            Object objE = this.f15157a.e();
            com.bumptech.glide.e.g(objE);
            a aVarD = d(objE.getClass());
            this.f15161f -= aVarD.a() * aVarD.b(objE);
            a(aVarD.b(objE), objE.getClass());
            if (Log.isLoggable(aVarD.getTag(), 2)) {
                LogInstrumentation.v(aVarD.getTag(), "evicted: " + aVarD.b(objE));
            }
        }
    }

    public final synchronized Object c(int i2, Class cls) {
        f fVar;
        int i3;
        try {
            Integer num = (Integer) f(cls).ceilingKey(Integer.valueOf(i2));
            boolean z = num != null && ((i3 = this.f15161f) == 0 || this.f15160e / i3 >= 2 || num.intValue() <= i2 * 8);
            g gVar = this.b;
            if (z) {
                int iIntValue = num.intValue();
                j jVarA0 = (j) ((ArrayDeque) gVar.f7738a).poll();
                if (jVarA0 == null) {
                    jVarA0 = gVar.a0();
                }
                fVar = (f) jVarA0;
                fVar.b = iIntValue;
                fVar.f15156c = cls;
            } else {
                j jVarA1 = (j) ((ArrayDeque) gVar.f7738a).poll();
                if (jVarA1 == null) {
                    jVarA1 = gVar.a0();
                }
                fVar = (f) jVarA1;
                fVar.b = i2;
                fVar.f15156c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e(fVar, cls);
    }

    public final a d(Class cls) {
        a cVar;
        HashMap map = this.f15159d;
        a aVar = (a) map.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            cVar = new e();
        } else {
            if (!cls.equals(byte[].class)) {
                com.google.gson.internal.c.t("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            cVar = new c();
        }
        map.put(cls, cVar);
        return cVar;
    }

    public final Object e(f fVar, Class cls) {
        a aVarD = d(cls);
        Object objA = this.f15157a.a(fVar);
        if (objA != null) {
            this.f15161f -= aVarD.a() * aVarD.b(objA);
            a(aVarD.b(objA), cls);
        }
        if (objA != null) {
            return objA;
        }
        if (Log.isLoggable(aVarD.getTag(), 2)) {
            LogInstrumentation.v(aVarD.getTag(), "Allocated " + fVar.b + " bytes");
        }
        return aVarD.newArray(fVar.b);
    }

    public final NavigableMap f(Class cls) {
        HashMap map = this.f15158c;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void g(Object obj) {
        Class<?> cls = obj.getClass();
        a aVarD = d(cls);
        int iB = aVarD.b(obj);
        int iA = aVarD.a() * iB;
        if (iA <= this.f15160e / 2) {
            g gVar = this.b;
            j jVarA0 = (j) ((ArrayDeque) gVar.f7738a).poll();
            if (jVarA0 == null) {
                jVarA0 = gVar.a0();
            }
            f fVar = (f) jVarA0;
            fVar.b = iB;
            fVar.f15156c = cls;
            this.f15157a.d(fVar, obj);
            NavigableMap navigableMapF = f(cls);
            Integer num = (Integer) navigableMapF.get(Integer.valueOf(fVar.b));
            Integer numValueOf = Integer.valueOf(fVar.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapF.put(numValueOf, Integer.valueOf(iIntValue));
            this.f15161f += iA;
            b(this.f15160e);
        }
    }
}
