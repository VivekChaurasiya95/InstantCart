package io.ktor.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Map, kotlin.jvm.internal.markers.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f86249i = new String[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f86250j = new Object[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f86251k = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String[] f86252a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f86254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f86256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f86257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j f86258h;

    public final int a(String str) {
        if (this.f86253c == 0) {
            return -1;
        }
        int iB = in.swiggy.dls.componentkit.snackbar.helpers.c.b(str);
        int length = this.f86252a.length;
        while (true) {
            int i2 = iB & (length - 1);
            String str2 = this.f86252a[i2];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i2;
            }
            iB = i2 + 1;
            length = this.f86252a.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Object obj, String str) {
        int i2;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i3 = 0;
        if (this.f86252a == f86249i) {
            this.f86252a = new String[8];
            this.b = new Object[8];
            int[] iArr2 = new int[8];
            for (int i4 = 0; i4 < 8; i4++) {
                iArr2[i4] = -1;
            }
            this.f86254d = iArr2;
        }
        int iB = in.swiggy.dls.componentkit.snackbar.helpers.c.b(str);
        int length = (this.f86252a.length - 1) & iB;
        while (true) {
            String str3 = this.f86252a[length];
            if (str3 == null) {
                int i5 = this.f86253c * 4;
                String[] strArr = this.f86252a;
                if (i5 >= strArr.length * 3) {
                    int length2 = strArr.length * 2;
                    Object[] objArr = this.b;
                    int[] iArr3 = this.f86254d;
                    int i6 = this.f86255e;
                    this.f86252a = new String[length2];
                    this.b = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i7 = 0; i7 < length2; i7++) {
                        iArr4[i7] = -1;
                    }
                    this.f86254d = iArr4;
                    this.f86253c = 0;
                    this.f86255e = 0;
                    for (int i8 = 0; i8 < i6; i8++) {
                        int i9 = iArr3[i8];
                        if (i9 >= 0 && (str2 = strArr[i9]) != null) {
                            Object obj2 = objArr[i9];
                            obj2.getClass();
                            put(obj2, str2);
                        }
                    }
                }
                int length3 = this.f86252a.length;
                while (true) {
                    i2 = iB & (length3 - 1);
                    String[] strArr2 = this.f86252a;
                    if (strArr2[i2] == null) {
                        break;
                    }
                    iB = i2 + 1;
                    length3 = strArr2.length;
                }
                int i10 = this.f86255e;
                if (i10 == this.f86254d.length && i10 != 0) {
                    int i11 = 0;
                    while (true) {
                        iArr = this.f86254d;
                        if (i3 >= i10) {
                            break;
                        }
                        int i12 = iArr[i3];
                        if (i12 >= 0 && this.f86252a[i12] != null) {
                            iArr[i11] = i12;
                            i11++;
                        }
                        i3++;
                    }
                    int length4 = iArr.length;
                    for (int i13 = i11; i13 < length4; i13++) {
                        this.f86254d[i13] = -1;
                    }
                    this.f86255e = i11;
                }
                this.f86252a[i2] = str;
                this.b[i2] = obj;
                int[] iArr5 = this.f86254d;
                int i14 = this.f86255e;
                this.f86255e = i14 + 1;
                iArr5[i14] = i2;
                this.f86253c++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.b;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.f86252a.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.f86253c > 0) {
            String[] strArr = this.f86252a;
            u.l(0, strArr.length, null, strArr);
            Object[] objArr = this.b;
            u.l(0, objArr.length, null, objArr);
            u.m(-1, 0, 6, this.f86254d);
            this.f86253c = 0;
            this.f86255e = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null || this.f86253c == 0) {
            return false;
        }
        int length = this.b.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f86252a[i2] != null && Intrinsics.e(this.b[i2], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        c cVar = this.f86257g;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 0);
        this.f86257g = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f86253c != this.f86253c) {
            return false;
        }
        int length = this.f86252a.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = this.f86252a[i2];
            if (str != null) {
                if (!Intrinsics.e(dVar.get(str), this.b[i2])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA;
        if ((obj instanceof String) && (iA = a((String) obj)) >= 0) {
            return this.b[iA];
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.f86252a.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = this.f86252a[i2];
            if (str != null) {
                int iB = in.swiggy.dls.componentkit.snackbar.helpers.c.b(str);
                Object obj = this.b[i2];
                iHashCode += iB ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f86253c == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c cVar = this.f86256f;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 1);
        this.f86256f = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA;
        int i2;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.b[iA];
        int i3 = this.f86255e;
        for (int i4 = 0; i4 < i3; i4++) {
            int[] iArr = this.f86254d;
            if (iArr[i4] == iA) {
                iArr[i4] = -1;
                break;
            }
        }
        String[] strArr = this.f86252a;
        strArr[iA] = null;
        this.b[iA] = null;
        this.f86253c--;
        int i5 = iA + 1;
        int length = strArr.length;
        while (true) {
            int i6 = i5 & (length - 1);
            String[] strArr2 = this.f86252a;
            String str = strArr2[i6];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.b;
            Object obj3 = objArr[i6];
            strArr2[i6] = null;
            objArr[i6] = null;
            this.f86253c--;
            obj3.getClass();
            int iB = in.swiggy.dls.componentkit.snackbar.helpers.c.b(str);
            int length2 = this.f86252a.length;
            while (true) {
                i2 = iB & (length2 - 1);
                String[] strArr3 = this.f86252a;
                String str2 = strArr3[i2];
                if (str2 == null) {
                    strArr3[i2] = str;
                    this.b[i2] = obj3;
                    this.f86253c++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.b[i2] = obj3;
                    break;
                }
                iB = i2 + 1;
                length2 = this.f86252a.length;
            }
            int i7 = this.f86255e;
            for (int i8 = 0; i8 < i7; i8++) {
                int[] iArr2 = this.f86254d;
                if (iArr2[i8] == i6) {
                    iArr2[i8] = i2;
                    break;
                }
            }
            i5 = i6 + 1;
            length = this.f86252a.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f86253c;
    }

    @Override // java.util.Map
    public final Collection values() {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j jVar = this.f86258h;
        if (jVar != null) {
            return jVar;
        }
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j jVar2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.j(this);
        this.f86258h = jVar2;
        return jVar2;
    }
}
