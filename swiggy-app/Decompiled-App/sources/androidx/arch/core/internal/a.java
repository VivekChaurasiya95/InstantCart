package androidx.arch.core.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f873e = new HashMap();

    @Override // androidx.arch.core.internal.f
    public final c a(Object obj) {
        return (c) this.f873e.get(obj);
    }

    @Override // androidx.arch.core.internal.f
    public final Object b(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.b;
        }
        c cVar = new c(obj, obj2);
        this.f883d++;
        c cVar2 = this.b;
        if (cVar2 == null) {
            this.f881a = cVar;
            this.b = cVar;
        } else {
            cVar2.f877c = cVar;
            cVar.f878d = cVar2;
            this.b = cVar;
        }
        this.f873e.put(obj, cVar);
        return null;
    }

    @Override // androidx.arch.core.internal.f
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.f873e.remove(obj);
        return objC;
    }
}
