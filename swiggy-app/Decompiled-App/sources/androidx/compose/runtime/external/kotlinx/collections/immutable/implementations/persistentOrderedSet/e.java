package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f6513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6516h;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(c cVar) {
        Object obj = cVar.b;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e eVar = cVar.f6509d;
        super(obj, eVar, 0);
        this.f6513e = cVar;
        this.f6516h = eVar.f6484e;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d, java.util.Iterator
    public final Object next() {
        if (this.f6513e.f6509d.f6484e != this.f6516h) {
            defpackage.e.h();
            return null;
        }
        Object next = super.next();
        this.f6514f = next;
        this.f6515g = true;
        return next;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d, java.util.Iterator
    public final void remove() {
        if (!this.f6515g) {
            kotlinx.io.a.z();
            return;
        }
        Object obj = this.f6514f;
        c cVar = this.f6513e;
        u.i(cVar).remove(obj);
        this.f6514f = null;
        this.f6515g = false;
        this.f6516h = cVar.f6509d.f6484e;
        this.f6512d--;
    }
}
