package androidx.compose.runtime.composer.gapbuffer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements androidx.compose.runtime.tooling.c, Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6425a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f6426c;

    public m(h hVar, int i2, c cVar, f fVar) {
        this.f6425a = hVar;
        this.b = i2;
        this.f6426c = fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.b == this.b && mVar.f6425a == this.f6425a && mVar.f6426c.equals(this.f6426c);
    }

    public final int hashCode() {
        return this.f6426c.hashCode() + ((this.f6425a.hashCode() + (this.b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l(this.f6425a, this.b, null, this.f6426c);
    }
}
