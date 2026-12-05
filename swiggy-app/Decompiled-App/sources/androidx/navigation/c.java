package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends o0 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(boolean z, int i2) {
        super(z);
        this.r = i2;
    }

    public static float[] h(String str) {
        str.getClass();
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] i(String str) {
        str.getClass();
        return new int[]{((Number) o0.b.d(str)).intValue()};
    }

    public static long[] j(String str) {
        str.getClass();
        return new long[]{((Number) o0.f11069f.d(str)).longValue()};
    }

    public static boolean[] k(String str) {
        str.getClass();
        return new boolean[]{((Boolean) o0.f11075l.d(str)).booleanValue()};
    }

    @Override // androidx.navigation.o0
    public final Object a(Bundle bundle, String str) {
        Object objC;
        Object objC2;
        int i2 = 0;
        switch (this.r) {
            case 0:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                boolean[] booleanArray = bundle.getBooleanArray(str);
                if (booleanArray != null) {
                    return booleanArray;
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 1:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                boolean[] booleanArray2 = bundle.getBooleanArray(str);
                if (booleanArray2 == null) {
                    androidx.camera.core.impl.utils.p.L(str);
                    throw null;
                }
                booleanArray2.getClass();
                int length = booleanArray2.length;
                if (length == 0) {
                    objC = EmptyList.f87280a;
                } else {
                    if (length != 1) {
                        ArrayList arrayList = new ArrayList(booleanArray2.length);
                        int length2 = booleanArray2.length;
                        while (i2 < length2) {
                            arrayList.add(Boolean.valueOf(booleanArray2[i2]));
                            i2++;
                        }
                        return arrayList;
                    }
                    objC = kotlin.collections.z.c(Boolean.valueOf(booleanArray2[0]));
                }
                return objC;
            case 2:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                float[] floatArray = bundle.getFloatArray(str);
                if (floatArray != null) {
                    return floatArray;
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 3:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                float[] floatArray2 = bundle.getFloatArray(str);
                if (floatArray2 != null) {
                    return kotlin.collections.x.Q(floatArray2);
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 4:
                bundle.getClass();
                str.getClass();
                if (!com.google.android.play.core.appupdate.b.N(bundle, str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                return com.google.android.play.core.appupdate.b.e0(bundle, str);
            case 5:
                bundle.getClass();
                str.getClass();
                if (!com.google.android.play.core.appupdate.b.N(bundle, str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                return kotlin.collections.x.R(com.google.android.play.core.appupdate.b.e0(bundle, str));
            case 6:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                long[] longArray = bundle.getLongArray(str);
                if (longArray != null) {
                    return longArray;
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 7:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                long[] longArray2 = bundle.getLongArray(str);
                if (longArray2 == null) {
                    androidx.camera.core.impl.utils.p.L(str);
                    throw null;
                }
                longArray2.getClass();
                int length3 = longArray2.length;
                if (length3 == 0) {
                    objC2 = EmptyList.f87280a;
                } else {
                    if (length3 != 1) {
                        ArrayList arrayList2 = new ArrayList(longArray2.length);
                        int length4 = longArray2.length;
                        while (i2 < length4) {
                            arrayList2.add(Long.valueOf(longArray2[i2]));
                            i2++;
                        }
                        return arrayList2;
                    }
                    objC2 = kotlin.collections.z.c(Long.valueOf(longArray2[0]));
                }
                return objC2;
            case 8:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                String[] stringArray = bundle.getStringArray(str);
                if (stringArray != null) {
                    return stringArray;
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            default:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                String[] stringArray2 = bundle.getStringArray(str);
                if (stringArray2 != null) {
                    return kotlin.collections.x.S(stringArray2);
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
        }
    }

    @Override // androidx.navigation.o0
    public final String b() {
        switch (this.r) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case 5:
                return "List<Int>";
            case 6:
                return "long[]";
            case 7:
                return "List<Long>";
            case 8:
                return "string[]";
            default:
                return "List<String>";
        }
    }

    @Override // androidx.navigation.o0
    public final Object c(Object obj, String str) {
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return k(str);
                }
                boolean[] zArrK = k(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrK, 0, zArrCopyOf, length, 1);
                return zArrCopyOf;
            case 1:
                List list = (List) obj;
                d dVar = o0.f11075l;
                if (list != null) {
                    return CollectionsKt.j0(kotlin.collections.z.c(dVar.d(str)), list);
                }
                return kotlin.collections.z.c(dVar.d(str));
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return h(str);
                }
                float[] fArrH = h(str);
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArrH, 0, fArrCopyOf, length2, 1);
                return fArrCopyOf;
            case 3:
                List list2 = (List) obj;
                if (list2 != null) {
                    return CollectionsKt.j0(kotlin.collections.z.c(Float.valueOf(Float.parseFloat(str))), list2);
                }
                return kotlin.collections.z.c(Float.valueOf(Float.parseFloat(str)));
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return i(str);
                }
                int[] iArrI = i(str);
                int length3 = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(iArrI, 0, iArrCopyOf, length3, 1);
                return iArrCopyOf;
            case 5:
                List list3 = (List) obj;
                d dVar2 = o0.b;
                if (list3 != null) {
                    return CollectionsKt.j0(kotlin.collections.z.c(dVar2.d(str)), list3);
                }
                return kotlin.collections.z.c(dVar2.d(str));
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return j(str);
                }
                long[] jArrJ = j(str);
                int length4 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(jArrJ, 0, jArrCopyOf, length4, 1);
                return jArrCopyOf;
            case 7:
                List list4 = (List) obj;
                d dVar3 = o0.f11069f;
                if (list4 != null) {
                    return CollectionsKt.j0(kotlin.collections.z.c(dVar3.d(str)), list4);
                }
                return kotlin.collections.z.c(dVar3.d(str));
            case 8:
                String[] strArr = (String[]) obj;
                return strArr != null ? (String[]) kotlin.collections.u.q(strArr, new String[]{str}) : new String[]{str};
            default:
                List list5 = (List) obj;
                if (list5 != null) {
                    return CollectionsKt.j0(kotlin.collections.z.c(str), list5);
                }
                return kotlin.collections.z.c(str);
        }
    }

    @Override // androidx.navigation.o0
    public final Object d(String str) {
        switch (this.r) {
            case 0:
                return k(str);
            case 1:
                str.getClass();
                return kotlin.collections.z.c(o0.f11075l.d(str));
            case 2:
                return h(str);
            case 3:
                str.getClass();
                return kotlin.collections.z.c(Float.valueOf(Float.parseFloat(str)));
            case 4:
                return i(str);
            case 5:
                str.getClass();
                return kotlin.collections.z.c(o0.b.d(str));
            case 6:
                return j(str);
            case 7:
                str.getClass();
                return kotlin.collections.z.c(o0.f11069f.d(str));
            case 8:
                str.getClass();
                return new String[]{str};
            default:
                str.getClass();
                return kotlin.collections.z.c(str);
        }
    }

    @Override // androidx.navigation.o0
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                str.getClass();
                if (zArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, zArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, CollectionsKt.y0(list));
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                str.getClass();
                if (fArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, fArr);
                }
                break;
            case 3:
                List list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, CollectionsKt.B0(list2));
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                str.getClass();
                if (iArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putIntArray(str, iArr);
                }
                break;
            case 5:
                List list3 = (List) obj;
                str.getClass();
                if (list3 != null) {
                    bundle.putIntArray(str, CollectionsKt.D0(list3));
                }
                break;
            case 6:
                long[] jArr = (long[]) obj;
                str.getClass();
                if (jArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, jArr);
                }
                break;
            case 7:
                List list4 = (List) obj;
                str.getClass();
                if (list4 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, CollectionsKt.F0(list4));
                }
                break;
            case 8:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putStringArray(str, strArr);
                }
                break;
            default:
                List list5 = (List) obj;
                str.getClass();
                if (list5 == null) {
                    bundle.putString(str, null);
                } else {
                    String[] strArr2 = (String[]) list5.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
        }
    }

    @Override // androidx.navigation.o0
    public final boolean g(Object obj, Object obj2) {
        Boolean[] boolArr;
        Float[] fArr;
        Integer[] numArr;
        Long[] lArr;
        int i2 = 0;
        Object[] objArr = null;
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (zArr != null) {
                    boolArr = new Boolean[zArr.length];
                    int length = zArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        boolArr[i3] = Boolean.valueOf(zArr[i3]);
                    }
                } else {
                    boolArr = null;
                }
                if (zArr2 != null) {
                    objArr = new Boolean[zArr2.length];
                    int length2 = zArr2.length;
                    while (i2 < length2) {
                        objArr[i2] = Boolean.valueOf(zArr2[i2]);
                        i2++;
                    }
                }
                return kotlin.collections.t.b(boolArr, objArr);
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                return kotlin.collections.t.b(list != null ? (Boolean[]) list.toArray(new Boolean[0]) : null, list2 != null ? (Boolean[]) list2.toArray(new Boolean[0]) : null);
            case 2:
                float[] fArr2 = (float[]) obj;
                float[] fArr3 = (float[]) obj2;
                if (fArr2 != null) {
                    fArr = new Float[fArr2.length];
                    int length3 = fArr2.length;
                    for (int i4 = 0; i4 < length3; i4++) {
                        fArr[i4] = Float.valueOf(fArr2[i4]);
                    }
                } else {
                    fArr = null;
                }
                if (fArr3 != null) {
                    objArr = new Float[fArr3.length];
                    int length4 = fArr3.length;
                    while (i2 < length4) {
                        objArr[i2] = Float.valueOf(fArr3[i2]);
                        i2++;
                    }
                }
                return kotlin.collections.t.b(fArr, objArr);
            case 3:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                return kotlin.collections.t.b(list3 != null ? (Float[]) list3.toArray(new Float[0]) : null, list4 != null ? (Float[]) list4.toArray(new Float[0]) : null);
            case 4:
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (iArr != null) {
                    numArr = new Integer[iArr.length];
                    int length5 = iArr.length;
                    for (int i5 = 0; i5 < length5; i5++) {
                        numArr[i5] = Integer.valueOf(iArr[i5]);
                    }
                } else {
                    numArr = null;
                }
                if (iArr2 != null) {
                    objArr = new Integer[iArr2.length];
                    int length6 = iArr2.length;
                    while (i2 < length6) {
                        objArr[i2] = Integer.valueOf(iArr2[i2]);
                        i2++;
                    }
                }
                return kotlin.collections.t.b(numArr, objArr);
            case 5:
                List list5 = (List) obj;
                List list6 = (List) obj2;
                return kotlin.collections.t.b(list5 != null ? (Integer[]) list5.toArray(new Integer[0]) : null, list6 != null ? (Integer[]) list6.toArray(new Integer[0]) : null);
            case 6:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (jArr != null) {
                    lArr = new Long[jArr.length];
                    int length7 = jArr.length;
                    for (int i6 = 0; i6 < length7; i6++) {
                        lArr[i6] = Long.valueOf(jArr[i6]);
                    }
                } else {
                    lArr = null;
                }
                if (jArr2 != null) {
                    objArr = new Long[jArr2.length];
                    int length8 = jArr2.length;
                    while (i2 < length8) {
                        objArr[i2] = Long.valueOf(jArr2[i2]);
                        i2++;
                    }
                }
                return kotlin.collections.t.b(lArr, objArr);
            case 7:
                List list7 = (List) obj;
                List list8 = (List) obj2;
                return kotlin.collections.t.b(list7 != null ? (Long[]) list7.toArray(new Long[0]) : null, list8 != null ? (Long[]) list8.toArray(new Long[0]) : null);
            case 8:
                return kotlin.collections.t.b((String[]) obj, (String[]) obj2);
            default:
                List list9 = (List) obj;
                List list10 = (List) obj2;
                return kotlin.collections.t.b(list9 != null ? (String[]) list9.toArray(new String[0]) : null, list10 != null ? (String[]) list10.toArray(new String[0]) : null);
        }
    }
}
