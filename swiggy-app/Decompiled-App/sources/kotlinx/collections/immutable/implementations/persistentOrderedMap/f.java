package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends o implements kotlinx.collections.immutable.c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f87671c;

    public /* synthetic */ f(b bVar, int i2) {
        this.b = i2;
        this.f87671c = bVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i2 = this.b;
        b bVar = this.f87671c;
        switch (i2) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = bVar.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null) {
                        if (bVar.f87661f.containsKey(entry.getKey())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return bVar.f87661f.containsKey(obj);
        }
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        int i2 = this.b;
        b bVar = this.f87671c;
        switch (i2) {
            case 0:
                break;
        }
        return bVar.f87661f.size();
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.b;
        b bVar = this.f87671c;
        switch (i2) {
            case 0:
                return new g(bVar, 0);
            default:
                return new g(bVar, 1);
        }
    }
}
