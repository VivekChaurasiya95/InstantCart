package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.collections.o implements androidx.compose.runtime.external.kotlinx.collections.immutable.b {
    public final c b;

    public k(c cVar) {
        this.b = cVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        c cVar = this.b;
        Object obj2 = cVar.get(key);
        if (obj2 != null) {
            return obj2.equals(entry.getValue());
        }
        return entry.getValue() == null && cVar.containsKey(entry.getKey());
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
            rVarArr[i2] = new s();
        }
        return new l(qVar, rVarArr);
    }
}
