package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87665a;
    public final e b;

    public d(c cVar, int i2) {
        this.f87665a = i2;
        switch (i2) {
            case 1:
                cVar.getClass();
                this.b = new e(cVar.b, cVar);
                break;
            case 2:
                cVar.getClass();
                this.b = new e(cVar.b, cVar);
                break;
            default:
                cVar.getClass();
                this.b = new e(cVar.b, cVar);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f87665a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87665a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return new kotlinx.collections.immutable.implementations.immutableMap.a(eVar.b.f87664d, eVar.f87667c, eVar.next());
            case 1:
                eVar.next();
                return eVar.f87667c;
            default:
                return eVar.next().f87656a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f87665a) {
            case 0:
                this.b.remove();
                break;
            case 1:
                this.b.remove();
                break;
            default:
                this.b.remove();
                break;
        }
    }
}
