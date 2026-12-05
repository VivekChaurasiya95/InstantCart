package com.nimbusds.jose.shaded.json;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25041a = e.f25037e;
    public static final com.nimbusds.jose.shaded.json.reader.c b;

    static {
        com.nimbusds.jose.shaded.json.reader.c cVar = new com.nimbusds.jose.shaded.json.reader.c();
        cVar.f25069a = new HashMap();
        cVar.b = new LinkedList();
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(0), String.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(1), Boolean.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(2), Double.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(3), Date.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(4), Float.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(5), Integer.class, Long.class, Byte.class, Short.class, BigInteger.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(6), Boolean.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(7), Boolean.class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(8), int[].class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(9), short[].class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(11), long[].class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(12), float[].class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(13), double[].class);
        cVar.b(new com.nimbusds.jose.shaded.json.reader.a(14), boolean[].class);
        cVar.a(d.class, com.nimbusds.jose.shaded.json.reader.c.f25061d);
        cVar.a(c.class, com.nimbusds.jose.shaded.json.reader.c.f25060c);
        cVar.a(b.class, com.nimbusds.jose.shaded.json.reader.c.f25062e);
        cVar.a(a.class, com.nimbusds.jose.shaded.json.reader.c.f25063f);
        cVar.a(Map.class, com.nimbusds.jose.shaded.json.reader.c.f25066i);
        cVar.a(Iterable.class, com.nimbusds.jose.shaded.json.reader.c.f25064g);
        cVar.a(Enum.class, com.nimbusds.jose.shaded.json.reader.c.f25065h);
        b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Object obj, StringBuilder sb, e eVar) {
        boolean z;
        Object declaredMethod;
        int i2;
        Method declaredMethod2;
        Object objInvoke;
        Class<?> type;
        if (obj == null) {
            sb.append("null");
        }
        Class<?> cls = obj.getClass();
        com.nimbusds.jose.shaded.json.reader.c cVar = b;
        com.nimbusds.jose.shaded.json.reader.a aVar = (com.nimbusds.jose.shaded.json.reader.a) cVar.f25069a.get(cls);
        Class<?>[] clsArr = null;
        if (aVar == null) {
            if (cls.isArray()) {
                aVar = com.nimbusds.jose.shaded.json.reader.c.f25068k;
            } else {
                Class<?> cls2 = obj.getClass();
                Iterator it = cVar.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    com.nimbusds.jose.shaded.json.reader.b bVar = (com.nimbusds.jose.shaded.json.reader.b) it.next();
                    if (bVar.f25059a.isAssignableFrom(cls2)) {
                        aVar = bVar.b;
                        break;
                    }
                }
                if (aVar == null) {
                    aVar = com.nimbusds.jose.shaded.json.reader.c.f25067j;
                }
            }
            cVar.b(aVar, cls);
        }
        int i3 = 0;
        switch (aVar.f25058a) {
            case 0:
                eVar.a(sb, (String) obj);
                break;
            case 1:
                sb.append((CharSequence) ((Boolean) obj).toString());
                break;
            case 2:
                Double d2 = (Double) obj;
                if (d2.isInfinite()) {
                    sb.append("null");
                } else {
                    sb.append((CharSequence) d2.toString());
                }
                break;
            case 3:
                sb.append('\"');
                String string = ((Date) obj).toString();
                if (string != null) {
                    eVar.f25040d.i(sb, string);
                }
                sb.append('\"');
                break;
            case 4:
                Float f2 = (Float) obj;
                if (f2.isInfinite()) {
                    sb.append("null");
                } else {
                    sb.append((CharSequence) f2.toString());
                }
                break;
            case 5:
                sb.append((CharSequence) ((Number) obj).toString());
                break;
            case 6:
                sb.append((CharSequence) ((Boolean) obj).toString());
                break;
            case 7:
                sb.append((CharSequence) ((Boolean) obj).toString());
                break;
            case 8:
                boolean z2 = false;
                int[] iArr = (int[]) obj;
                eVar.getClass();
                sb.append('[');
                int length = iArr.length;
                while (i3 < length) {
                    int i4 = iArr[i3];
                    if (z2) {
                        sb.append(',');
                    } else {
                        z2 = true;
                    }
                    sb.append((CharSequence) Integer.toString(i4));
                    i3++;
                }
                sb.append(']');
                break;
            case 9:
                boolean z3 = false;
                short[] sArr = (short[]) obj;
                eVar.getClass();
                sb.append('[');
                int length2 = sArr.length;
                while (i3 < length2) {
                    short s = sArr[i3];
                    if (z3) {
                        sb.append(',');
                    } else {
                        z3 = true;
                    }
                    sb.append((CharSequence) Short.toString(s));
                    i3++;
                }
                sb.append(']');
                break;
            case 10:
                ((d) obj).c(sb);
                break;
            case 11:
                boolean z4 = false;
                long[] jArr = (long[]) obj;
                eVar.getClass();
                sb.append('[');
                int length3 = jArr.length;
                while (i3 < length3) {
                    long j2 = jArr[i3];
                    if (z4) {
                        sb.append(',');
                    } else {
                        z4 = true;
                    }
                    sb.append((CharSequence) Long.toString(j2));
                    i3++;
                }
                sb.append(']');
                break;
            case 12:
                boolean z5 = false;
                float[] fArr = (float[]) obj;
                eVar.getClass();
                sb.append('[');
                int length4 = fArr.length;
                while (i3 < length4) {
                    float f3 = fArr[i3];
                    if (z5) {
                        sb.append(',');
                    } else {
                        z5 = true;
                    }
                    sb.append((CharSequence) Float.toString(f3));
                    i3++;
                }
                sb.append(']');
                break;
            case 13:
                boolean z6 = false;
                double[] dArr = (double[]) obj;
                eVar.getClass();
                sb.append('[');
                int length5 = dArr.length;
                while (i3 < length5) {
                    double d3 = dArr[i3];
                    if (z6) {
                        sb.append(',');
                    } else {
                        z6 = true;
                    }
                    sb.append((CharSequence) Double.toString(d3));
                    i3++;
                }
                sb.append(']');
                break;
            case 14:
                boolean z7 = false;
                boolean[] zArr = (boolean[]) obj;
                eVar.getClass();
                sb.append('[');
                int length6 = zArr.length;
                while (i3 < length6) {
                    boolean z8 = zArr[i3];
                    if (z7) {
                        sb.append(',');
                    } else {
                        z7 = true;
                    }
                    sb.append((CharSequence) Boolean.toString(z8));
                    i3++;
                }
                sb.append(']');
                break;
            case 15:
                ((d) obj).d(sb, eVar);
                break;
            case 16:
                sb.append((CharSequence) ((b) obj).b(eVar));
                break;
            case 17:
                sb.append((CharSequence) ((a) obj).a());
                break;
            case 18:
                eVar.getClass();
                sb.append('[');
                boolean z9 = true;
                for (Object obj2 : (Iterable) obj) {
                    if (z9) {
                        z9 = false;
                    } else {
                        sb.append(',');
                    }
                    if (obj2 == null) {
                        sb.append("null");
                    } else {
                        a(obj2, sb, eVar);
                    }
                }
                sb.append(']');
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                eVar.a(sb, ((Enum) obj).name());
                break;
            case 20:
                eVar.getClass();
                sb.append('{');
                boolean z10 = true;
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object value = entry.getValue();
                    if (value != null || !eVar.f25038a) {
                        if (z10) {
                            z10 = false;
                        } else {
                            sb.append(',');
                        }
                        com.nimbusds.jose.shaded.json.reader.c.c(entry.getKey().toString(), value, sb, eVar);
                    }
                }
                sb.append('}');
                break;
            case 21:
                try {
                    Class<?> superclass = obj.getClass();
                    eVar.getClass();
                    sb.append('{');
                    boolean z11 = false;
                    while (superclass != Object.class) {
                        Field[] declaredFields = superclass.getDeclaredFields();
                        int length7 = declaredFields.length;
                        int i5 = i3;
                        while (i5 < length7) {
                            Field field = declaredFields[i5];
                            int modifiers = field.getModifiers();
                            if ((modifiers & 152) > 0) {
                                i2 = i3;
                            } else {
                                if ((modifiers & 1) > 0) {
                                    objInvoke = field.get(obj);
                                    i2 = i3;
                                    z = true;
                                } else {
                                    String name = field.getName();
                                    int length8 = name.length();
                                    z = true;
                                    char[] cArr = new char[length8 + 3];
                                    cArr[i3] = 'g';
                                    cArr[1] = 'e';
                                    cArr[2] = 't';
                                    char cCharAt = name.charAt(i3);
                                    int i6 = i3;
                                    if (cCharAt >= 'a' && cCharAt <= 'z') {
                                        cCharAt = (char) (cCharAt - ' ');
                                    }
                                    cArr[3] = cCharAt;
                                    for (int i7 = 1; i7 < length8; i7++) {
                                        cArr[i7 + 3] = name.charAt(i7);
                                    }
                                    try {
                                        declaredMethod = superclass.getDeclaredMethod(new String(cArr), clsArr);
                                    } catch (Exception unused) {
                                        declaredMethod = clsArr;
                                    }
                                    if (declaredMethod == null && ((type = field.getType()) == Boolean.TYPE || type == Boolean.class)) {
                                        String name2 = field.getName();
                                        int length9 = name2.length();
                                        char[] cArr2 = new char[length9 + 2];
                                        cArr2[i6] = 'i';
                                        cArr2[1] = 's';
                                        i2 = i6;
                                        char cCharAt2 = name2.charAt(i2);
                                        if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                                            cCharAt2 = (char) (cCharAt2 - ' ');
                                        }
                                        cArr2[2] = cCharAt2;
                                        for (int i8 = 1; i8 < length9; i8++) {
                                            cArr2[i8 + 2] = name2.charAt(i8);
                                        }
                                        declaredMethod2 = superclass.getDeclaredMethod(new String(cArr2), null);
                                    } else {
                                        i2 = i6;
                                        declaredMethod2 = declaredMethod;
                                    }
                                    if (declaredMethod2 == 0) {
                                        clsArr = null;
                                    } else {
                                        clsArr = null;
                                        objInvoke = declaredMethod2.invoke(obj, null);
                                    }
                                }
                                if (objInvoke != null || !eVar.f25038a) {
                                    if (z11) {
                                        sb.append(',');
                                    } else {
                                        z11 = z;
                                    }
                                    com.nimbusds.jose.shaded.json.reader.c.c(field.getName(), objInvoke, sb, eVar);
                                }
                            }
                            i5++;
                            i3 = i2;
                            break;
                        }
                        superclass = superclass.getSuperclass();
                        i3 = i3;
                    }
                    sb.append('}');
                } catch (Exception e2) {
                    kotlinx.io.a.n(e2);
                    return;
                }
                break;
            default:
                eVar.getClass();
                sb.append('[');
                Object[] objArr = (Object[]) obj;
                int length10 = objArr.length;
                boolean z12 = false;
                while (i3 < length10) {
                    Object obj3 = objArr[i3];
                    if (z12) {
                        sb.append(',');
                    } else {
                        z12 = true;
                    }
                    a(obj3, sb, eVar);
                    i3++;
                }
                sb.append(']');
                break;
        }
    }
}
