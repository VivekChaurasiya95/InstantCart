package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class w {
    private int createCount;
    private int evictionCount;
    private int hitCount;

    @NotNull
    private final androidx.collection.internal.b lock;

    @NotNull
    private final androidx.collection.internal.c map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public w(int i2) {
        this.maxSize = i2;
        if (i2 <= 0) {
            in.swiggy.android.swiggylynx.utils.f.Q("maxSize <= 0");
            throw null;
        }
        this.map = new androidx.collection.internal.c();
        this.lock = new androidx.collection.internal.b();
    }

    public final int a(Object obj, Object obj2) {
        int iSizeOf = sizeOf(obj, obj2);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        in.swiggy.android.swiggylynx.utils.f.R("Negative size: " + obj + '=' + obj2);
        throw null;
    }

    public Object create(@NotNull Object obj) {
        obj.getClass();
        return null;
    }

    public final int createCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.createCount;
        }
        return i2;
    }

    public void entryRemoved(boolean z, @NotNull Object obj, @NotNull Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.evictionCount;
        }
        return i2;
    }

    public final Object get(@NotNull Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (this.lock) {
            androidx.collection.internal.c cVar = this.map;
            cVar.getClass();
            Object obj2 = cVar.f2153a.get(obj);
            if (obj2 != null) {
                this.hitCount++;
                return obj2;
            }
            this.missCount++;
            Object objCreate = create(obj);
            if (objCreate == null) {
                return null;
            }
            synchronized (this.lock) {
                try {
                    this.createCount++;
                    androidx.collection.internal.c cVar2 = this.map;
                    cVar2.getClass();
                    objPut = cVar2.f2153a.put(obj, objCreate);
                    if (objPut != null) {
                        androidx.collection.internal.c cVar3 = this.map;
                        cVar3.getClass();
                        cVar3.f2153a.put(obj, objPut);
                    } else {
                        this.size += a(obj, objCreate);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objPut != null) {
                entryRemoved(false, obj, objCreate, objPut);
                return objPut;
            }
            trimToSize(this.maxSize);
            return objCreate;
        }
    }

    public final int hitCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.hitCount;
        }
        return i2;
    }

    public final int maxSize() {
        int i2;
        synchronized (this.lock) {
            i2 = this.maxSize;
        }
        return i2;
    }

    public final int missCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.missCount;
        }
        return i2;
    }

    public final Object put(@NotNull Object obj, @NotNull Object obj2) {
        Object objPut;
        obj.getClass();
        obj2.getClass();
        synchronized (this.lock) {
            this.putCount++;
            this.size += a(obj, obj2);
            androidx.collection.internal.c cVar = this.map;
            cVar.getClass();
            objPut = cVar.f2153a.put(obj, obj2);
            if (objPut != null) {
                this.size -= a(obj, objPut);
            }
        }
        if (objPut != null) {
            entryRemoved(false, obj, objPut, obj2);
        }
        trimToSize(this.maxSize);
        return objPut;
    }

    public final int putCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.putCount;
        }
        return i2;
    }

    public final Object remove(@NotNull Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.lock) {
            androidx.collection.internal.c cVar = this.map;
            cVar.getClass();
            objRemove = cVar.f2153a.remove(obj);
            if (objRemove != null) {
                this.size -= a(obj, objRemove);
            }
        }
        if (objRemove != null) {
            entryRemoved(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public void resize(int i2) {
        if (i2 <= 0) {
            in.swiggy.android.swiggylynx.utils.f.Q("maxSize <= 0");
            throw null;
        }
        synchronized (this.lock) {
            this.maxSize = i2;
        }
        trimToSize(i2);
    }

    public final int size() {
        int i2;
        synchronized (this.lock) {
            i2 = this.size;
        }
        return i2;
    }

    public int sizeOf(@NotNull Object obj, @NotNull Object obj2) {
        obj.getClass();
        obj2.getClass();
        return 1;
    }

    @NotNull
    public final Map<Object, Object> snapshot() {
        LinkedHashMap linkedHashMap;
        synchronized (this.lock) {
            Set setEntrySet = this.map.f2153a.entrySet();
            setEntrySet.getClass();
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry> setEntrySet2 = this.map.f2153a.entrySet();
            setEntrySet2.getClass();
            for (Map.Entry entry : setEntrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i2 = this.hitCount;
                int i3 = this.missCount + i2;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public void trimToSize(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.lock) {
                try {
                    if (this.size < 0 || (this.map.f2153a.isEmpty() && this.size != 0)) {
                        break;
                    }
                    if (this.size > i2 && !this.map.f2153a.isEmpty()) {
                        Set setEntrySet = this.map.f2153a.entrySet();
                        setEntrySet.getClass();
                        Map.Entry entry = (Map.Entry) CollectionsKt.V(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        androidx.collection.internal.c cVar = this.map;
                        cVar.getClass();
                        key.getClass();
                        cVar.f2153a.remove(key);
                        this.size -= a(key, value);
                        this.evictionCount++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            entryRemoved(true, key, value, null);
        }
        in.swiggy.android.swiggylynx.utils.f.R("LruCache.sizeOf() is reporting inconsistent results!");
        throw null;
    }
}
