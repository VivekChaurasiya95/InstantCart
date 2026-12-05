package androidx.compose.runtime.saveable;

import androidx.collection.p0;
import androidx.collection.w0;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6680a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p0 f6681c;

    public g(Map map, Function1 function1) {
        p0 p0Var;
        this.f6680a = function1;
        if (map == null || map.isEmpty()) {
            p0Var = null;
        } else {
            p0Var = new p0(map.size());
            for (Map.Entry entry : map.entrySet()) {
                p0Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.b = p0Var;
    }

    @Override // androidx.compose.runtime.saveable.f
    public final e a(String str, Function0 function0) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!CharsKt.c(str.charAt(i2))) {
                p0 p0Var = this.f6681c;
                if (p0Var == null) {
                    long[] jArr = w0.f2204a;
                    p0Var = new p0();
                    this.f6681c = p0Var;
                }
                Object objG = p0Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    p0Var.m(str, objG);
                }
                ((List) objG).add(function0);
                return new com.facebook.applinks.c(2, p0Var, str, function0);
            }
        }
        com.google.gson.internal.c.t("Registered key is empty or blank");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    @Override // androidx.compose.runtime.saveable.f
    public final Map c() {
        char c2;
        long j2;
        long j3;
        long j4;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        p0 p0Var = this.b;
        if (p0Var == null && this.f6681c == null) {
            return kotlin.collections.p0.c();
        }
        int i4 = 0;
        int i5 = p0Var != null ? p0Var.f2185e : 0;
        p0 p0Var2 = this.f6681c;
        HashMap map = new HashMap(i5 + (p0Var2 != null ? p0Var2.f2185e : 0));
        char c3 = 7;
        long j5 = -9187201950435737472L;
        int i6 = 8;
        if (p0Var != null) {
            Object[] objArr = p0Var.b;
            Object[] objArr2 = p0Var.f2183c;
            long[] jArr3 = p0Var.f2182a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i7 = 0;
                j3 = 128;
                while (true) {
                    long j6 = jArr3[i7];
                    j4 = 255;
                    if ((((~j6) << c3) & j6 & j5) != j5) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j6 & 255) < 128) {
                                int i10 = (i7 << 3) + i9;
                                map.put((String) objArr[i10], (List) objArr2[i10]);
                            }
                            j6 >>= 8;
                            i9++;
                            c3 = c3;
                            j5 = j5;
                        }
                        c2 = c3;
                        j2 = j5;
                        if (i8 != 8) {
                            break;
                        }
                    } else {
                        c2 = c3;
                        j2 = j5;
                    }
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    c3 = c2;
                    j5 = j2;
                }
            } else {
                c2 = 7;
                j2 = -9187201950435737472L;
                j3 = 128;
                j4 = 255;
            }
        } else {
            c2 = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
            j4 = 255;
        }
        p0 p0Var3 = this.f6681c;
        if (p0Var3 != null) {
            Object[] objArr3 = p0Var3.b;
            Object[] objArr4 = p0Var3.f2183c;
            long[] jArr4 = p0Var3.f2182a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i11 = 0;
                while (true) {
                    long j7 = jArr4[i11];
                    if ((((~j7) << c2) & j7 & j2) != j2) {
                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                        int i13 = i4;
                        while (i13 < i12) {
                            if ((j7 & j4) < j3) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr3[i14];
                                List list = (List) objArr4[i14];
                                String str = (String) obj;
                                i3 = i6;
                                if (list.size() == 1) {
                                    Object objInvoke = ((Function0) list.get(i4)).invoke();
                                    if (objInvoke != null) {
                                        if (!canBeSaved(objInvoke)) {
                                            p.g(k.a(objInvoke));
                                            return null;
                                        }
                                        map.put(str, a0.e(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i4 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((Function0) list.get(i4)).invoke();
                                        if (objInvoke2 != null && !canBeSaved(objInvoke2)) {
                                            p.g(k.a(objInvoke2));
                                            return null;
                                        }
                                        arrayList.add(objInvoke2);
                                        i4++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i3 = i6;
                            }
                            j7 >>= i3;
                            i13++;
                            i6 = i3;
                            jArr4 = jArr2;
                            i4 = 0;
                        }
                        jArr = jArr4;
                        i2 = i6;
                        if (i12 != i2) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i2 = i6;
                    }
                    if (i11 == length2) {
                        break;
                    }
                    i11++;
                    i6 = i2;
                    jArr4 = jArr;
                    i4 = 0;
                }
            }
        }
        return map;
    }

    @Override // androidx.compose.runtime.saveable.f
    public final boolean canBeSaved(Object obj) {
        return ((Boolean) this.f6680a.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Object d(String str) {
        p0 p0Var = this.b;
        List list = p0Var != null ? (List) p0Var.k(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && p0Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = p0Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = p0Var.f2183c;
            Object obj = objArr[iF];
            p0Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
