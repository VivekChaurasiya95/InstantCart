package coil.memory;

import android.graphics.Bitmap;
import coil3.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13300a;
    public int b;

    public f(int i2) {
        switch (i2) {
            case 1:
                this.f13300a = new LinkedHashMap();
                break;
            default:
                this.f13300a = new LinkedHashMap();
                break;
        }
    }

    public void a() {
        this.b = 0;
        Iterator it = this.f13300a.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                e eVar = (e) CollectionsKt.firstOrNull(arrayList);
                if ((eVar == null ? null : (Bitmap) eVar.b.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i2 < size) {
                    int i4 = i2 + 1;
                    int i5 = i2 - i3;
                    if (((e) arrayList.get(i5)).b.get() == null) {
                        arrayList.remove(i5);
                        i3++;
                    }
                    i2 = i4;
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public void b() {
        int i2 = this.b;
        this.b = i2 + 1;
        if (i2 >= 10) {
            this.b = 0;
            Iterator it = this.f13300a.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    coil3.memory.f fVar = (coil3.memory.f) CollectionsKt.firstOrNull(arrayList);
                    if ((fVar != null ? (j) fVar.f13689a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        int i5 = i4 - i3;
                        if (((coil3.memory.f) arrayList.get(i5)).f13689a.get() == null) {
                            arrayList.remove(i5);
                            i3++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public synchronized a c(MemoryCache$Key memoryCache$Key) {
        try {
            ArrayList arrayList = (ArrayList) this.f13300a.get(memoryCache$Key);
            a aVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                e eVar = (e) arrayList.get(i2);
                Bitmap bitmap = (Bitmap) eVar.b.get();
                a aVar2 = bitmap == null ? null : new a(bitmap, eVar.f13298c);
                if (aVar2 != null) {
                    aVar = aVar2;
                    break;
                }
                i2 = i3;
            }
            int i4 = this.b;
            this.b = i4 + 1;
            if (i4 >= 10) {
                a();
            }
            return aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i2) {
        try {
            LinkedHashMap linkedHashMap = this.f13300a;
            Object arrayList = linkedHashMap.get(memoryCache$Key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(memoryCache$Key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            e eVar = new e(iIdentityHashCode, new WeakReference(bitmap), map, i2);
            int size = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList2.add(eVar);
                    break;
                }
                int i4 = i3 + 1;
                e eVar2 = (e) arrayList2.get(i3);
                if (i2 >= eVar2.f13299d) {
                    if (eVar2.f13297a != iIdentityHashCode || eVar2.b.get() != bitmap) {
                        arrayList2.add(i3, eVar);
                        break;
                    } else {
                        arrayList2.set(i3, eVar);
                        break;
                    }
                }
                i3 = i4;
            }
            int i5 = this.b;
            this.b = i5 + 1;
            if (i5 >= 10) {
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e(coil3.memory.a aVar, j jVar, Map map, long j2) {
        LinkedHashMap linkedHashMap = this.f13300a;
        Object arrayList = linkedHashMap.get(aVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(aVar, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        coil3.memory.f fVar = new coil3.memory.f(new WeakReference(jVar), map, j2);
        if (arrayList2.isEmpty()) {
            arrayList2.add(fVar);
        } else {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                coil3.memory.f fVar2 = (coil3.memory.f) arrayList2.get(i2);
                if (j2 >= fVar2.f13690c) {
                    if (fVar2.f13689a.get() == jVar) {
                        arrayList2.set(i2, fVar);
                        break;
                    } else {
                        arrayList2.add(i2, fVar);
                        break;
                    }
                }
            }
        }
        b();
    }
}
