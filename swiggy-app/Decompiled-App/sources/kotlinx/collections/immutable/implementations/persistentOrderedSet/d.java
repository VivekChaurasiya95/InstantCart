package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import defpackage.e;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f87680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f87681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f87682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f87683h;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(c cVar) {
        Object obj = cVar.b;
        kotlinx.collections.immutable.implementations.immutableMap.d dVar = cVar.f87679d;
        super(obj, dVar, 2);
        this.f87680e = cVar;
        this.f87683h = dVar.f87640e;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d, java.util.Iterator
    public final Object next() {
        if (this.f87680e.f87679d.f87640e != this.f87683h) {
            e.h();
            return null;
        }
        Object next = super.next();
        this.f87681f = next;
        this.f87682g = true;
        return next;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d, java.util.Iterator
    public final void remove() {
        if (!this.f87682g) {
            kotlinx.io.a.z();
            return;
        }
        Object obj = this.f87681f;
        c cVar = this.f87680e;
        u.i(cVar).remove(obj);
        this.f87681f = null;
        this.f87682g = false;
        this.f87683h = cVar.f87679d.f87640e;
        this.f6512d--;
    }
}
