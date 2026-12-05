package kotlin.collections.builders;

import androidx.work.impl.model.p;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u0010*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\u0006\u0011\u0012\u0012\u0012\u0012\u0013B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "n", "kotlin/collections/builders/e", "kotlin/collections/builders/f", "kotlin/collections/builders/g", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, kotlin.jvm.internal.markers.e {

    @NotNull
    public static final e n = new e(null);
    public static final MapBuilder o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f87303a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f87304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f87305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f87309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f87310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f87311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f87312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f87313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f87314m;

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.f87314m = true;
        o = mapBuilder;
    }

    public MapBuilder(int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i2];
        int[] iArr = new int[i2];
        n.getClass();
        int iHighestOneBit = Integer.highestOneBit((i2 < 1 ? 1 : i2) * 3);
        this.f87303a = objArr;
        this.b = null;
        this.f87304c = iArr;
        this.f87305d = new int[iHighestOneBit];
        this.f87306e = 2;
        this.f87307f = 0;
        this.f87308g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    private final void readObject(ObjectInputStream input) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f87314m) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i2 = this.f87306e * 2;
            int length = this.f87305d.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.f87305d;
                int i4 = iArr[iJ];
                if (i4 == 0) {
                    int i5 = this.f87307f;
                    Object[] objArr = this.f87303a;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.f87307f = i6;
                    objArr[i5] = obj;
                    this.f87304c[i5] = iJ;
                    iArr[iJ] = i6;
                    this.f87310i++;
                    this.f87309h++;
                    if (i3 > this.f87306e) {
                        this.f87306e = i3;
                    }
                    return i5;
                }
                if (Intrinsics.e(this.f87303a[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    k(this.f87305d.length * 2);
                    break;
                }
                iJ = iJ == 0 ? this.f87305d.length - 1 : iJ - 1;
            }
        }
    }

    public final MapBuilder b() {
        c();
        this.f87314m = true;
        if (this.f87310i > 0) {
            return this;
        }
        MapBuilder mapBuilder = o;
        mapBuilder.getClass();
        return mapBuilder;
    }

    public final void c() {
        if (this.f87314m) {
            p.k();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i2 = this.f87307f - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.f87304c;
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    this.f87305d[i4] = 0;
                    iArr[i3] = -1;
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        com.google.android.play.core.appupdate.b.F0(this.f87303a, 0, this.f87307f);
        Object[] objArr = this.b;
        if (objArr != null) {
            com.google.android.play.core.appupdate.b.F0(objArr, 0, this.f87307f);
        }
        this.f87310i = 0;
        this.f87307f = 0;
        this.f87309h++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z) {
        int i2;
        Object[] objArr = this.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = this.f87307f;
            if (i3 >= i2) {
                break;
            }
            int[] iArr = this.f87304c;
            int i5 = iArr[i3];
            if (i5 >= 0) {
                Object[] objArr2 = this.f87303a;
                objArr2[i4] = objArr2[i3];
                if (objArr != null) {
                    objArr[i4] = objArr[i3];
                }
                if (z) {
                    iArr[i4] = i5;
                    this.f87305d[i5] = i4 + 1;
                }
                i4++;
            }
            i3++;
        }
        com.google.android.play.core.appupdate.b.F0(this.f87303a, i4, i2);
        if (objArr != null) {
            com.google.android.play.core.appupdate.b.F0(objArr, i4, this.f87307f);
        }
        this.f87307f = i4;
    }

    public final boolean e(Collection collection) {
        boolean zE;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = h(entry.getKey());
                    if (iH < 0) {
                        zE = false;
                    } else {
                        Object[] objArr = this.b;
                        objArr.getClass();
                        zE = Intrinsics.e(objArr[iH], entry.getValue());
                    }
                    if (!zE) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        h hVar = this.f87313l;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this);
        this.f87313l = hVar2;
        return hVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f87310i == map.size() && e(map.entrySet());
    }

    public final void f(int i2) {
        Object[] objArr = this.f87303a;
        int length = objArr.length;
        int i3 = this.f87307f;
        int i4 = length - i3;
        int i5 = i3 - this.f87310i;
        if (i4 < i2 && i4 + i5 >= i2 && i5 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i6 = i3 + i2;
        if (i6 < 0) {
            com.google.gson.internal.c.e();
            return;
        }
        if (i6 > objArr.length) {
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int length2 = objArr.length;
            cVar.getClass();
            int iE = kotlin.collections.c.e(length2, i6);
            Object[] objArr2 = this.f87303a;
            objArr2.getClass();
            this.f87303a = Arrays.copyOf(objArr2, iE);
            Object[] objArr3 = this.b;
            this.b = objArr3 != null ? Arrays.copyOf(objArr3, iE) : null;
            this.f87304c = Arrays.copyOf(this.f87304c, iE);
            n.getClass();
            int iHighestOneBit = Integer.highestOneBit((iE >= 1 ? iE : 1) * 3);
            if (iHighestOneBit > this.f87305d.length) {
                k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iJ = j(obj);
        int i2 = this.f87306e;
        while (true) {
            int i3 = this.f87305d[iJ];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (Intrinsics.e(this.f87303a[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.f87305d.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        f fVar = new f(this, 0);
        int i2 = 0;
        while (fVar.hasNext()) {
            int i3 = fVar.b;
            MapBuilder mapBuilder = fVar.f87326a;
            if (i3 >= mapBuilder.f87307f) {
                retrofit2.b.a();
                return 0;
            }
            fVar.b = i3 + 1;
            fVar.f87327c = i3;
            Object obj = mapBuilder.f87303a[i3];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mapBuilder.b;
            objArr.getClass();
            Object obj2 = objArr[fVar.f87327c];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            fVar.b();
            i2 += iHashCode ^ iHashCode2;
        }
        return i2;
    }

    public final int i(Object obj) {
        int i2 = this.f87307f;
        while (true) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
            if (this.f87304c[i2] >= 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                if (Intrinsics.e(objArr[i2], obj)) {
                    return i2;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f87310i == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f87308g;
    }

    public final void k(int i2) {
        int[] iArr;
        this.f87309h++;
        int i3 = 0;
        if (this.f87307f > this.f87310i) {
            d(false);
        }
        this.f87305d = new int[i2];
        n.getClass();
        this.f87308g = Integer.numberOfLeadingZeros(i2) + 1;
        while (i3 < this.f87307f) {
            int i4 = i3 + 1;
            int iJ = j(this.f87303a[i3]);
            int i5 = this.f87306e;
            while (true) {
                iArr = this.f87305d;
                if (iArr[iJ] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    defpackage.e.f("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iJ = iJ == 0 ? iArr.length - 1 : iJ - 1;
            }
            iArr[iJ] = i4;
            this.f87304c[i3] = iJ;
            i3 = i4;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        i iVar = this.f87311j;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this, 0);
        this.f87311j = iVar2;
        return iVar2;
    }

    public final void l(int i2) {
        int i3;
        int i4;
        int iJ;
        int[] iArr;
        Object[] objArr = this.f87303a;
        objArr.getClass();
        objArr[i2] = null;
        Object[] objArr2 = this.b;
        if (objArr2 != null) {
            objArr2[i2] = null;
        }
        int length = this.f87304c[i2];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.f87305d.length - 1 : length - 1;
                int[] iArr2 = this.f87305d;
                i3 = iArr2[length];
                i6++;
                if (i6 > this.f87306e) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i3 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i4 = i3 - 1;
                    iJ = j(this.f87303a[i4]) - length;
                    iArr = this.f87305d;
                }
            } while ((iJ & (iArr.length - 1)) < i6);
            iArr[i5] = i3;
            this.f87304c[i4] = i5;
        }
        this.f87304c[i2] = -1;
        this.f87310i--;
        this.f87309h++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.b;
        if (objArr == null) {
            int length = this.f87303a.length;
            if (length < 0) {
                com.google.gson.internal.c.t("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.b = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i2 = (-iA) - 1;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry<K, V> entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.b;
            if (objArr == null) {
                int length = this.f87303a.length;
                if (length < 0) {
                    com.google.gson.internal.c.t("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.b = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i2 = (-iA) - 1;
                if (!Intrinsics.e(entry.getValue(), objArr[i2])) {
                    objArr[i2] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        Object obj2 = objArr[iH];
        l(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f87310i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f87310i * 3) + 2);
        sb.append("{");
        int i2 = 0;
        f fVar = new f(this, 0);
        while (fVar.hasNext()) {
            if (i2 > 0) {
                sb.append(", ");
            }
            int i3 = fVar.b;
            MapBuilder mapBuilder = fVar.f87326a;
            if (i3 >= mapBuilder.f87307f) {
                retrofit2.b.a();
                return null;
            }
            fVar.b = i3 + 1;
            fVar.f87327c = i3;
            Object obj = mapBuilder.f87303a[i3];
            if (obj == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = mapBuilder.b;
            objArr.getClass();
            Object obj2 = objArr[fVar.f87327c];
            if (obj2 == mapBuilder) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            fVar.b();
            i2++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        j jVar = this.f87312k;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this);
        this.f87312k = jVar2;
        return jVar2;
    }

    public MapBuilder() {
        this(8);
    }
}
