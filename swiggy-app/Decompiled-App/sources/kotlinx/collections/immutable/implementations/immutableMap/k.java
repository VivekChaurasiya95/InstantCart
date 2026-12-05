package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f87652a = j.f87648e.f87651d;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87653c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87653c < this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
