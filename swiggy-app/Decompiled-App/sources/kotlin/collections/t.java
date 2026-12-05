package kotlin.collections;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class t extends s {
    public static boolean b(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr != null && objArr2 != null && objArr.length == objArr2.length) {
            int length = objArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = objArr[i2];
                Object obj2 = objArr2[i2];
                if (obj != obj2) {
                    if (obj != null && obj2 != null) {
                        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                            if (!b((Object[]) obj, (Object[]) obj2)) {
                            }
                        } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            }
                        } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                            if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            }
                        } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                            if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            }
                        } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                            if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            }
                        } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                            if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            }
                        } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                            if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            }
                        } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                            if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            }
                        } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                            if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            }
                        } else if ((obj instanceof kotlin.q) && (obj2 instanceof kotlin.q)) {
                            if (!kotlin.collections.unsigned.b.c(((kotlin.q) obj).f87472a, ((kotlin.q) obj2).f87472a)) {
                            }
                        } else if ((obj instanceof kotlin.a0) && (obj2 instanceof kotlin.a0)) {
                            if (!kotlin.collections.unsigned.b.a(((kotlin.a0) obj).f87276a, ((kotlin.a0) obj2).f87276a)) {
                            }
                        } else if ((obj instanceof kotlin.t) && (obj2 instanceof kotlin.t)) {
                            if (!kotlin.collections.unsigned.b.b(((kotlin.t) obj).f87532a, ((kotlin.t) obj2).f87532a)) {
                            }
                        } else if ((obj instanceof kotlin.w) && (obj2 instanceof kotlin.w)) {
                            if (!kotlin.collections.unsigned.b.d(((kotlin.w) obj).f87599a, ((kotlin.w) obj2).f87599a)) {
                            }
                        } else if (!obj.equals(obj2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
