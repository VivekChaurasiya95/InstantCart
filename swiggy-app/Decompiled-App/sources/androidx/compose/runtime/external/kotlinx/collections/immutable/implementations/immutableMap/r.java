package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class r implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f6499a = q.f6495e.f6498d;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6500c;

    public final void a(Object[] objArr, int i2, int i3) {
        this.f6499a = objArr;
        this.b = i2;
        this.f6500c = i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6500c < this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
