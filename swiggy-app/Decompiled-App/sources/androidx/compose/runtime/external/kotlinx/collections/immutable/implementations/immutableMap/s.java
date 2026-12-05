package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class s extends r {
    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f6500c;
        this.f6500c = i2 + 2;
        Object[] objArr = this.f6499a;
        return new a(objArr[i2], objArr[i2 + 1]);
    }
}
