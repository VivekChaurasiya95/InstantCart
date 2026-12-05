package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.compose.runtime.tooling.c, Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6407a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6408c;

    public i(h hVar, int i2, int i3) {
        this.f6407a = hVar;
        this.b = i2;
        this.f6408c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.b == this.b && iVar.f6408c == this.f6408c && iVar.f6407a == this.f6407a;
    }

    public final int hashCode() {
        return (this.f6407a.hashCode() * 31) + this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        h hVar = this.f6407a;
        if (hVar.f6403h != this.f6408c) {
            j.f();
        }
        int i2 = this.b;
        hVar.j(i2);
        return new d(hVar, i2 + 1, hVar.f6397a[(i2 * 5) + 3] + i2);
    }
}
