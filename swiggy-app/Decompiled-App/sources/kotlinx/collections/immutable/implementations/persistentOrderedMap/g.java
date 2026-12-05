package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.collection.x;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87672a;
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d b;

    public g(b bVar, int i2) {
        this.f87672a = i2;
        switch (i2) {
            case 1:
                this.b = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d(bVar.f87659d, bVar.f87661f, 1);
                break;
            case 2:
                this.b = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d(bVar.f87659d, bVar.f87661f, 1);
                break;
            default:
                this.b = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d(bVar.f87659d, bVar.f87661f, 1);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f87672a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87672a;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d dVar = this.b;
        switch (i2) {
            case 0:
                return new x(1, dVar.b, dVar.a().f87656a);
            case 1:
                Object obj = dVar.b;
                dVar.a();
                return obj;
            default:
                return dVar.a().f87656a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f87672a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
