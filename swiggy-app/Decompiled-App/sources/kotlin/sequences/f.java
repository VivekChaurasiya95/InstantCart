package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87512a;
    public final Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Sequence f87515e;

    public f(i iVar) {
        this.f87512a = 1;
        this.f87515e = iVar;
        this.b = iVar.f87519a.iterator();
        this.f87513c = -1;
    }

    public void a() {
        Object next;
        i iVar = (i) this.f87515e;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.f87513c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) iVar.f87520c.invoke(next)).booleanValue() != iVar.b);
        this.f87514d = next;
        this.f87513c = 1;
    }

    public void b() {
        Iterator it = this.b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((Function1) ((g) this.f87515e).f87517c).invoke(next)).booleanValue()) {
                this.f87513c = 1;
                this.f87514d = next;
                return;
            }
        }
        this.f87513c = 0;
    }

    public void c() {
        Object next;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.f87513c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((Function1) ((g) this.f87515e).f87517c).invoke(next)).booleanValue());
        this.f87514d = next;
        this.f87513c = 1;
    }

    public boolean d() {
        Iterator it;
        Iterator it2 = (Iterator) this.f87514d;
        if (it2 != null && it2.hasNext()) {
            this.f87513c = 1;
            return true;
        }
        do {
            Iterator it3 = this.b;
            if (!it3.hasNext()) {
                this.f87513c = 2;
                this.f87514d = null;
                return false;
            }
            Object next = it3.next();
            j jVar = (j) this.f87515e;
            it = (Iterator) jVar.f87522c.invoke(jVar.b.invoke(next));
        } while (!it.hasNext());
        this.f87514d = it;
        this.f87513c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f87512a) {
            case 0:
                if (this.f87513c == -1) {
                    c();
                }
                return this.f87513c == 1 || this.b.hasNext();
            case 1:
                if (this.f87513c == -1) {
                    a();
                }
                return this.f87513c == 1;
            case 2:
                int i2 = this.f87513c;
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    return false;
                }
                return d();
            default:
                if (this.f87513c == -1) {
                    b();
                }
                return this.f87513c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f87512a) {
            case 0:
                if (this.f87513c == -1) {
                    c();
                }
                if (this.f87513c != 1) {
                    return this.b.next();
                }
                Object obj = this.f87514d;
                this.f87514d = null;
                this.f87513c = 0;
                return obj;
            case 1:
                if (this.f87513c == -1) {
                    a();
                }
                if (this.f87513c == 0) {
                    retrofit2.b.a();
                    return null;
                }
                Object obj2 = this.f87514d;
                this.f87514d = null;
                this.f87513c = -1;
                return obj2;
            case 2:
                int i2 = this.f87513c;
                if (i2 == 2) {
                    retrofit2.b.a();
                    return null;
                }
                if (i2 == 0 && !d()) {
                    retrofit2.b.a();
                    return null;
                }
                this.f87513c = 0;
                Iterator it = (Iterator) this.f87514d;
                it.getClass();
                return it.next();
            default:
                if (this.f87513c == -1) {
                    b();
                }
                if (this.f87513c == 0) {
                    retrofit2.b.a();
                    return null;
                }
                Object obj3 = this.f87514d;
                this.f87514d = null;
                this.f87513c = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f87512a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(j jVar) {
        this.f87512a = 2;
        this.f87515e = jVar;
        this.b = jVar.f87521a.iterator();
    }

    public f(g gVar, byte b) {
        this.f87512a = 3;
        this.f87515e = gVar;
        this.b = gVar.b.iterator();
        this.f87513c = -1;
    }

    public f(g gVar) {
        this.f87512a = 0;
        this.f87515e = gVar;
        this.b = gVar.b.iterator();
        this.f87513c = -1;
    }
}
