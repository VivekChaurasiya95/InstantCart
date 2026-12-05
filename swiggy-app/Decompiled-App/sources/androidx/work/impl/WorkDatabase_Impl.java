package androidx.work.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile androidx.work.impl.model.x f12399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile androidx.work.impl.model.c f12400m;
    public volatile androidx.work.impl.model.z n;
    public volatile androidx.work.impl.model.j o;
    public volatile androidx.work.impl.model.m p;
    public volatile androidx.work.impl.model.o q;
    public volatile androidx.work.impl.model.e r;
    public volatile androidx.work.impl.model.g s;

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.j A() {
        androidx.work.impl.model.j jVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    androidx.work.impl.model.j jVar2 = new androidx.work.impl.model.j();
                    jVar2.f12629a = this;
                    jVar2.b = new androidx.work.impl.model.b(this, 2);
                    jVar2.f12630c = new androidx.work.impl.model.i(this, 0);
                    jVar2.f12631d = new androidx.work.impl.model.i(this, 1);
                    this.o = jVar2;
                }
                jVar = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.m B() {
        androidx.work.impl.model.m mVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    androidx.work.impl.model.m mVar2 = new androidx.work.impl.model.m();
                    mVar2.f12634a = this;
                    mVar2.b = new androidx.work.impl.model.b(this, 3);
                    this.p = mVar2;
                }
                mVar = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.o C() {
        androidx.work.impl.model.o oVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new androidx.work.impl.model.o(this);
                }
                oVar = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.x D() {
        androidx.work.impl.model.x xVar;
        if (this.f12399l != null) {
            return this.f12399l;
        }
        synchronized (this) {
            try {
                if (this.f12399l == null) {
                    this.f12399l = new androidx.work.impl.model.x(this);
                }
                xVar = this.f12399l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.z E() {
        androidx.work.impl.model.z zVar;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new androidx.work.impl.model.z(this);
                }
                zVar = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    @Override // androidx.room.u
    public final androidx.room.i e() {
        return new androidx.room.i(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.u
    public final androidx.sqlite.db.d g(androidx.room.c cVar) {
        androidx.room.w wVar = new androidx.room.w(cVar, new androidx.work.impl.model.g(this));
        Context context = cVar.f11680a;
        context.getClass();
        return cVar.f11681c.j(new androidx.sqlite.db.b(context, cVar.b, wVar, false, false));
    }

    @Override // androidx.room.u
    public final List h(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(13, 14, 10));
        arrayList.add(new b(11));
        int i2 = 17;
        arrayList.add(new b(16, i2, 12));
        int i3 = 18;
        arrayList.add(new b(i2, i3, 13));
        arrayList.add(new b(i3, 19, 14));
        arrayList.add(new b(15));
        arrayList.add(new b(20, 21, 16));
        arrayList.add(new b(22, 23, 17));
        return arrayList;
    }

    @Override // androidx.room.u
    public final Set m() {
        return new HashSet();
    }

    @Override // androidx.room.u
    public final Map o() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(androidx.work.impl.model.x.class, list);
        map.put(androidx.work.impl.model.c.class, list);
        map.put(androidx.work.impl.model.z.class, list);
        map.put(androidx.work.impl.model.j.class, list);
        map.put(androidx.work.impl.model.m.class, list);
        map.put(androidx.work.impl.model.o.class, list);
        map.put(androidx.work.impl.model.e.class, list);
        map.put(androidx.work.impl.model.g.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.c x() {
        androidx.work.impl.model.c cVar;
        if (this.f12400m != null) {
            return this.f12400m;
        }
        synchronized (this) {
            try {
                if (this.f12400m == null) {
                    androidx.work.impl.model.c cVar2 = new androidx.work.impl.model.c();
                    cVar2.f12620a = this;
                    cVar2.b = new androidx.work.impl.model.b(this, 0);
                    this.f12400m = cVar2;
                }
                cVar = this.f12400m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.e y() {
        androidx.work.impl.model.e eVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new androidx.work.impl.model.e(this);
                }
                eVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final androidx.work.impl.model.g z() {
        androidx.work.impl.model.g gVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new androidx.work.impl.model.g(this);
                }
                gVar = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }
}
