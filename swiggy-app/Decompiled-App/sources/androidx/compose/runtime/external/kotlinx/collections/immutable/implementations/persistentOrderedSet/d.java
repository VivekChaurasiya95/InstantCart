package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import androidx.camera.camera2.internal.l;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.sequences.t;

/* JADX INFO: loaded from: classes3.dex */
public class d implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6510a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6512d;

    public d(Object obj, Map map, int i2) {
        this.f6510a = i2;
        switch (i2) {
            case 1:
                map.getClass();
                this.b = obj;
                this.f6511c = map;
                break;
            case 2:
                map.getClass();
                this.b = obj;
                this.f6511c = map;
                break;
            default:
                this.b = obj;
                this.f6511c = map;
                break;
        }
    }

    public kotlinx.collections.immutable.implementations.persistentOrderedMap.a a() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object obj = ((Map) this.f6511c).get(this.b);
        if (obj == null) {
            throw new ConcurrentModificationException(androidx.activity.a.o(new StringBuilder("Hash code of a key ("), this.b, ") has changed after it was added to the persistent map."));
        }
        kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) obj;
        this.f6512d++;
        this.b = aVar.f87657c;
        return aVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f6510a;
        Object obj = this.f6511c;
        switch (i2) {
            case 0:
                return this.f6512d < ((Map) obj).size();
            case 1:
                return this.f6512d < ((Map) obj).size();
            case 2:
                return this.f6512d < ((Map) obj).size();
            default:
                t tVar = (t) obj;
                Iterator it = (Iterator) this.b;
                while (this.f6512d < tVar.b && it.hasNext()) {
                    it.next();
                    this.f6512d++;
                }
                return this.f6512d < tVar.f87530c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        int i2 = this.f6510a;
        Object obj = null;
        Object obj2 = this.f6511c;
        switch (i2) {
            case 0:
                if (hasNext()) {
                    obj = this.b;
                    this.f6512d++;
                    Object obj3 = ((Map) obj2).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException(l.m(obj, "Hash code of an element (", ") has changed after it was added to the persistent set."));
                    }
                    this.b = ((a) obj3).b;
                } else {
                    retrofit2.b.a();
                }
                return obj;
            case 1:
                return a();
            case 2:
                if (hasNext()) {
                    obj = this.b;
                    this.f6512d++;
                    Object obj4 = ((Map) obj2).get(obj);
                    if (obj4 == null) {
                        throw new ConcurrentModificationException(l.m(obj, "Hash code of an element (", ") has changed after it was added to the persistent set."));
                    }
                    this.b = ((kotlinx.collections.immutable.implementations.persistentOrderedSet.a) obj4).b;
                } else {
                    retrofit2.b.a();
                }
                return obj;
            default:
                t tVar = (t) obj2;
                Iterator it = (Iterator) this.b;
                while (this.f6512d < tVar.b && it.hasNext()) {
                    it.next();
                    this.f6512d++;
                }
                int i3 = this.f6512d;
                if (i3 < tVar.f87530c) {
                    this.f6512d = i3 + 1;
                    return it.next();
                }
                retrofit2.b.a();
                return null;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.f6510a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(t tVar) {
        this.f6510a = 3;
        this.f6511c = tVar;
        this.b = tVar.f87529a.iterator();
    }
}
