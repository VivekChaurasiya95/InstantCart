package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f87666a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f87667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f87668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87670f;

    public e(Object obj, c cVar) {
        cVar.getClass();
        this.f87666a = obj;
        this.b = cVar;
        this.f87667c = kotlinx.collections.immutable.internal.b.f87685a;
        this.f87669e = cVar.f87664d.f87640e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a next() {
        c cVar = this.b;
        if (cVar.f87664d.f87640e != this.f87669e) {
            defpackage.e.h();
            return null;
        }
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object obj = this.f87666a;
        this.f87667c = obj;
        this.f87668d = true;
        this.f87670f++;
        V v = cVar.f87664d.get(obj);
        if (v == 0) {
            throw new ConcurrentModificationException(androidx.activity.a.o(new StringBuilder("Hash code of a key ("), this.f87666a, ") has changed after it was added to the persistent map."));
        }
        a aVar = (a) v;
        this.f87666a = aVar.f87657c;
        return aVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87670f < this.b.f87664d.c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f87668d) {
            kotlinx.io.a.z();
            return;
        }
        Object obj = this.f87667c;
        c cVar = this.b;
        u.k(cVar).remove(obj);
        this.f87667c = null;
        this.f87668d = false;
        this.f87669e = cVar.f87664d.f87640e;
        this.f87670f--;
    }
}
