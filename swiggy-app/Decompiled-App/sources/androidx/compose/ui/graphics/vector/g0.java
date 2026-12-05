package androidx.compose.ui.graphics.vector;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7330a;
    public final Iterator b;

    public g0(h0 h0Var) {
        this.f7330a = 0;
        this.b = h0Var.f7346j.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7330a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7330a) {
            case 0:
                return (j0) this.b.next();
            case 1:
                return ((Map.Entry) this.b.next()).getKey();
            default:
                return ((Map.Entry) this.b.next()).getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7330a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ g0(Iterator it, int i2) {
        this.f7330a = i2;
        this.b = it;
    }
}
