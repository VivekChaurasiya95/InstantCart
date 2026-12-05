package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends kotlin.collections.o implements androidx.compose.runtime.external.kotlinx.collections.immutable.b {
    public final c b;

    public m(c cVar) {
        this.b = cVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.b.f6478e;
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        q qVar = this.b.f6477d;
        r[] rVarArr = new r[8];
        for (int i2 = 0; i2 < 8; i2++) {
            rVarArr[i2] = new t(0);
        }
        return new n(qVar, rVarArr);
    }
}
