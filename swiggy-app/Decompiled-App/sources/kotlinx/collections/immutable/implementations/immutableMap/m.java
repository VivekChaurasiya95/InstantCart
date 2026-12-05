package kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.h f87655d;

    public m(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.h hVar) {
        this.f87655d = hVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87653c;
        this.f87653c = i2 + 2;
        Object[] objArr = this.f87652a;
        return new a(this.f87655d, objArr[i2], objArr[i2 + 1]);
    }
}
