package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends kotlin.collections.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6492a;
    public final Object b;

    public j(io.ktor.util.d dVar) {
        this.f6492a = 1;
        this.b = dVar;
    }

    @Override // kotlin.collections.j
    public final int a() {
        int i2 = this.f6492a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((e) obj).c();
            case 1:
                return ((io.ktor.util.d) obj).f86253c;
            case 2:
                return ((kotlinx.collections.immutable.implementations.immutableMap.d) obj).c();
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj).f87664d.c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f6492a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                obj.getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        switch (this.f6492a) {
            case 0:
                ((e) this.b).clear();
                break;
            case 1:
            default:
                super.clear();
                break;
            case 2:
                ((kotlinx.collections.immutable.implementations.immutableMap.d) this.b).clear();
                break;
            case 3:
                ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f6492a) {
            case 0:
                return ((e) this.b).containsValue(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((kotlinx.collections.immutable.implementations.immutableMap.d) this.b).containsValue(obj);
            case 3:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) this.b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.f6492a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                r[] rVarArr = new r[8];
                while (i3 < 8) {
                    rVarArr[i3] = new t(1);
                    i3++;
                }
                return new i(eVar, rVarArr);
            case 1:
                return new io.ktor.util.b((io.ktor.util.d) obj, 2);
            case 2:
                kotlinx.collections.immutable.implementations.immutableMap.d dVar = (kotlinx.collections.immutable.implementations.immutableMap.d) obj;
                dVar.getClass();
                kotlinx.collections.immutable.implementations.immutableMap.k[] kVarArr = new kotlinx.collections.immutable.implementations.immutableMap.k[8];
                while (i3 < 8) {
                    kVarArr[i3] = new kotlinx.collections.immutable.implementations.immutableMap.l(2);
                    i3++;
                }
                return new kotlinx.collections.immutable.implementations.immutableMap.g(dVar, kVarArr);
            default:
                return new kotlinx.collections.immutable.implementations.persistentOrderedMap.d((kotlinx.collections.immutable.implementations.persistentOrderedMap.c) obj, 2);
        }
    }

    public /* synthetic */ j(kotlin.collections.l lVar, int i2) {
        this.f6492a = i2;
        this.b = lVar;
    }
}
