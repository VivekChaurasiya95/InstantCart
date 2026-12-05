package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public class x extends u {
    public static int A(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    public static Integer B(int i2, int[] iArr) {
        iArr.getClass();
        if (i2 < 0 || i2 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i2]);
    }

    public static Object C(int i2, Object[] objArr) {
        objArr.getClass();
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    public static int D(Object[] objArr, Object obj) {
        objArr.getClass();
        int i2 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i2 < length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i2 < length2) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static String E(byte[] bArr, String str, Function1 function1, int i2) {
        String str2 = (i2 & 2) != 0 ? "" : "[";
        String str3 = (i2 & 4) == 0 ? "]" : "";
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        bArr.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i3 = 0;
        for (byte b : bArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (function1 != null) {
                sb.append((CharSequence) function1.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String F(Object[] objArr, Function1 function1, int i2) {
        String str = (i2 & 2) != 0 ? "" : "innermostOf(";
        String str2 = (i2 & 4) != 0 ? "" : ")";
        int i3 = (i2 & 8) != 0 ? -1 : 2;
        String str3 = (i2 & 16) != 0 ? "..." : "";
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        int i4 = 0;
        for (Object obj : objArr) {
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) ", ");
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            }
            kotlin.text.q.a(sb, obj, function1);
        }
        if (i3 >= 0 && i4 > i3) {
            sb.append((CharSequence) str3);
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    public static int G(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[iArr.length - 1];
        }
        com.google.gson.internal.c.u("Array is empty.");
        return 0;
    }

    public static Object H(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        com.google.gson.internal.c.u("Array is empty.");
        return null;
    }

    public static int I(Object[] objArr, Object obj) {
        objArr.getClass();
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i2 >= 0) {
                        length = i2;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i3 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    length2 = i3;
                }
            }
        }
        return -1;
    }

    public static Float J(float[] fArr) {
        fArr.getClass();
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        int i2 = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMax = Math.max(fMax, fArr[i2]);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fMax);
    }

    public static int K(int[] iArr) {
        if (iArr.length == 0) {
            retrofit2.b.a();
            return 0;
        }
        int i2 = iArr[0];
        int i3 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i4 = iArr[i3];
                if (i2 < i4) {
                    i2 = i4;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
            }
        }
        return i2;
    }

    public static Float L(float[] fArr) {
        fArr.getClass();
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int i2 = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMin = Math.min(fMin, fArr[i2]);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return Float.valueOf(fMin);
    }

    public static void M(Object[] objArr) {
        objArr.getClass();
        int length = (objArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int length2 = objArr.length - 1;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            Object obj = objArr[i2];
            objArr[i2] = objArr[length2];
            objArr[length2] = obj;
            length2--;
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static char N(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            com.google.gson.internal.c.u("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        com.google.gson.internal.c.t("Array has more than one element.");
        return (char) 0;
    }

    public static int O(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            com.google.gson.internal.c.u("Array is empty.");
            return 0;
        }
        if (length == 1) {
            return iArr[0];
        }
        com.google.gson.internal.c.t("Array has more than one element.");
        return 0;
    }

    public static final void P(Object[] objArr, HashSet hashSet) {
        objArr.getClass();
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    public static List Q(float[] fArr) {
        fArr.getClass();
        int length = fArr.length;
        if (length == 0) {
            return EmptyList.f87280a;
        }
        if (length == 1) {
            return z.c(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f2 : fArr) {
            arrayList.add(Float.valueOf(f2));
        }
        return arrayList;
    }

    public static List R(int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        if (length == 0) {
            return EmptyList.f87280a;
        }
        if (length == 1) {
            return z.c(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    public static List S(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return EmptyList.f87280a;
        }
        if (length == 1) {
            return z.c(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    public static ArrayList T(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(new p(objArr, false));
    }

    public static Set U(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return EmptySet.f87282a;
        }
        if (length == 1) {
            return x0.b(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(o0.a(objArr.length));
        P(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Sequence r(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? kotlin.sequences.h.f87518a : new w(objArr, 0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    public static boolean s(int i2, int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        int i3 = 0;
        while (i3 < length) {
            if (i2 == iArr[i3]) {
                if (i3 >= 0) {
                    return true;
                }
                return false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[RETURN] */
    public static boolean t(char[] cArr, char c2) {
        cArr.getClass();
        cArr.getClass();
        int length = cArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (c2 == cArr[i2]) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean u(Object[] objArr, Object obj) {
        objArr.getClass();
        return D(objArr, obj) >= 0;
    }

    public static List v(Object[] objArr) {
        objArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int w(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[0];
        }
        com.google.gson.internal.c.u("Array is empty.");
        return 0;
    }

    public static Object x(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        com.google.gson.internal.c.u("Array is empty.");
        return null;
    }

    public static Object y(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static IntRange z(int[] iArr) {
        return new IntRange(0, iArr.length - 1, 1);
    }
}
