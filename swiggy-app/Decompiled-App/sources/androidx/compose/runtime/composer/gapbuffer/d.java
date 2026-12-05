package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6377a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6379d;

    public d(h hVar, int i2, int i3) {
        this.f6377a = hVar;
        this.b = i3;
        this.f6378c = i2;
        this.f6379d = hVar.f6403h;
        if (hVar.f6402g) {
            j.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6378c < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        h hVar = this.f6377a;
        int i2 = hVar.f6403h;
        int i3 = this.f6379d;
        if (i2 != i3) {
            j.f();
        }
        int i4 = this.f6378c;
        this.f6378c = hVar.f6397a[(i4 * 5) + 3] + i4;
        return new i(hVar, i4, i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
