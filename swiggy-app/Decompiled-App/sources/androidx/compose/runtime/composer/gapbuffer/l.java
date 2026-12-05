package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.o;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6421a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.l f6422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6424e;

    public l(h hVar, int i2, c cVar, in.swiggy.android.discovery.viewmodels.l lVar) {
        this.f6421a = hVar;
        this.b = i2;
        this.f6422c = lVar;
        this.f6423d = hVar.f6403h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        o.b("Unexpected group information structure");
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
