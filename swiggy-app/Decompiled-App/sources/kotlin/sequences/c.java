package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87508a = 0;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f87509c;

    public c(d dVar, byte b) {
        this.b = dVar.f87511c;
        this.f87509c = dVar.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f87508a;
        Iterator it = this.f87509c;
        switch (i2) {
            case 0:
                break;
            default:
                return this.b > 0 && it.hasNext();
        }
        while (this.b > 0 && it.hasNext()) {
            it.next();
            this.b--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87508a;
        Iterator it = this.f87509c;
        switch (i2) {
            case 0:
                break;
            default:
                int i3 = this.b;
                if (i3 != 0) {
                    this.b = i3 - 1;
                    return it.next();
                }
                retrofit2.b.a();
                return null;
        }
        while (this.b > 0 && it.hasNext()) {
            it.next();
            this.b--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f87508a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(d dVar) {
        this.f87509c = dVar.b.iterator();
        this.b = dVar.f87511c;
    }
}
