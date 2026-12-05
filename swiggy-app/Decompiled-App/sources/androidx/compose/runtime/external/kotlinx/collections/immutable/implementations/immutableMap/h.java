package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6491a = 0;
    public final Object b;

    public h(kotlinx.collections.immutable.implementations.immutableMap.d dVar) {
        dVar.getClass();
        kotlinx.collections.immutable.implementations.immutableMap.k[] kVarArr = new kotlinx.collections.immutable.implementations.immutableMap.k[8];
        for (int i2 = 0; i2 < 8; i2++) {
            kVarArr[i2] = new kotlinx.collections.immutable.implementations.immutableMap.m(this);
        }
        this.b = new kotlinx.collections.immutable.implementations.immutableMap.e(dVar, kVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6491a) {
            case 0:
                return ((f) this.b).f6480c;
            default:
                return ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).f87636c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6491a) {
            case 0:
                return (Map.Entry) ((f) this.b).next();
            default:
                return (Map.Entry) ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6491a) {
            case 0:
                ((f) this.b).remove();
                break;
            default:
                ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).remove();
                break;
        }
    }

    public h(e eVar) {
        r[] rVarArr = new r[8];
        for (int i2 = 0; i2 < 8; i2++) {
            rVarArr[i2] = new u(this);
        }
        this.b = new f(eVar, rVarArr);
    }
}
