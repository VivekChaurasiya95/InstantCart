package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f6502d;

    public u(h hVar) {
        this.f6502d = hVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f6500c;
        this.f6500c = i2 + 2;
        Object[] objArr = this.f6499a;
        return new b(this.f6502d, objArr[i2], objArr[i2 + 1]);
    }
}
