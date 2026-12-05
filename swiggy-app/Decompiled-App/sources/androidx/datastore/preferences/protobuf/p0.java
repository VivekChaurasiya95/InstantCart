package androidx.datastore.preferences.protobuf;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements y0 {
    public static final int[] n = new int[0];
    public static final Unsafe o = m1.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f10458a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f10461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r0 f10466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f10467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e1 f10468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l0 f10469m;

    public p0(int[] iArr, Object[] objArr, int i2, int i3, a aVar, int[] iArr2, int i4, int i5, r0 r0Var, e0 e0Var, e1 e1Var, q qVar, l0 l0Var) {
        this.f10458a = iArr;
        this.b = objArr;
        this.f10459c = i2;
        this.f10460d = i3;
        this.f10462f = aVar instanceof z;
        this.f10463g = iArr2;
        this.f10464h = i4;
        this.f10465i = i5;
        this.f10466j = r0Var;
        this.f10467k = e0Var;
        this.f10468l = e1Var;
        this.f10461e = aVar;
        this.f10469m = l0Var;
    }

    public static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbV = defpackage.w.v("Field ", str, " for ");
            sbV.append(cls.getName());
            sbV.append(" not found. Known fields are ");
            sbV.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbV.toString());
        }
    }

    public static int J(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    public static void N(int i2, Object obj, j0 j0Var) throws IOException {
        if (!(obj instanceof String)) {
            j0Var.a(i2, (ByteString) obj);
        } else {
            ((m) j0Var.f10433a).z(i2, (String) obj);
        }
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof z) {
            return ((z) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x027a  */
    /* JADX WARN: Code duplicated, block: B:126:0x027d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0336  */
    /* JADX WARN: Code duplicated, block: B:179:0x0384  */
    /* JADX WARN: Code duplicated, block: B:182:0x0391  */
    public static p0 v(x0 x0Var, r0 r0Var, e0 e0Var, e1 e1Var, q qVar, l0 l0Var) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        int i22;
        Field fieldE;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldE2;
        int i26;
        Object obj2;
        Field fieldE3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        String str = x0Var.b;
        int length = str.length();
        int i31 = 55296;
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i2 = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i2;
            }
        } else {
            i2 = 1;
        }
        int i33 = i2 + 1;
        int iCharAt2 = str.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt13 = str.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i30;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i7 = 0;
            iCharAt = 0;
            i3 = 0;
            i6 = 0;
            i8 = 0;
            iArr = n;
            i5 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = str.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i38 = 13;
                while (true) {
                    i16 = i36 + 1;
                    cCharAt8 = str.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i16;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i16;
            }
            int i39 = i36 + 1;
            int iCharAt4 = str.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    cCharAt7 = str.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int iCharAt5 = str.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    cCharAt6 = str.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int iCharAt6 = str.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    cCharAt5 = str.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            iCharAt = str.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    cCharAt4 = str.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            int iCharAt7 = str.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    cCharAt3 = str.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int iCharAt8 = str.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    cCharAt2 = str.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int iCharAt9 = str.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i9;
            }
            int[] iArr3 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i60 = (iCharAt3 * 2) + iCharAt4;
            int i61 = iCharAt7;
            i3 = iCharAt5;
            i4 = i61;
            i5 = iCharAt3;
            i33 = i57;
            iArr = iArr3;
            i6 = iCharAt6;
            i7 = i60;
            i8 = iCharAt9;
        }
        Unsafe unsafe = o;
        Object[] objArr = x0Var.f10485c;
        Class<?> cls = x0Var.f10484a.getClass();
        int[] iArr4 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i62 = i8 + i4;
        int i63 = i62;
        int i64 = i8;
        int i65 = 0;
        int i66 = 0;
        while (i33 < length) {
            int i67 = i33 + 1;
            int iCharAt10 = str.charAt(i33);
            if (iCharAt10 >= i31) {
                int i68 = iCharAt10 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i29 = i69 + 1;
                    cCharAt12 = str.charAt(i69);
                    i17 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i29;
                    length = i17;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i18 = i29;
            } else {
                i17 = length;
                i18 = i67;
            }
            int i71 = i18 + 1;
            int iCharAt11 = str.charAt(i18);
            Object[] objArr3 = objArr;
            char c2 = 55296;
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i73 = 13;
                while (true) {
                    i28 = i71 + 1;
                    cCharAt11 = str.charAt(i71);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i71 = i28;
                    c2 = 55296;
                }
                iCharAt11 = i72 | (cCharAt11 << i73);
                i71 = i28;
            }
            int i74 = iCharAt11 & 255;
            int i75 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int i76 = i5;
            if (i74 >= 51) {
                int i77 = i71 + 1;
                int iCharAt12 = str.charAt(i71);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i79 = 13;
                    while (true) {
                        i27 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i27;
                        c3 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i27;
                }
                int i80 = i74 - 51;
                int i81 = i77;
                if (i80 == 9 || i80 == 17) {
                    i24 = i7 + 1;
                    objArr2[((i66 / 3) * 2) + 1] = objArr3[i7];
                } else {
                    if (i80 == 12 && (x0Var.a().equals(ProtoSyntax.PROTO2) || (iCharAt11 & Barcode.FORMAT_PDF417) != 0)) {
                        i24 = i7 + 1;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i7];
                    }
                    i25 = iCharAt12 * 2;
                    obj = objArr3[i25];
                    if (obj instanceof Field) {
                        fieldE2 = (Field) obj;
                    } else {
                        fieldE2 = E(cls, (String) obj);
                        objArr3[i25] = fieldE2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE2);
                    i26 = i25 + 1;
                    obj2 = objArr3[i26];
                    if (obj2 instanceof Field) {
                        fieldE3 = (Field) obj2;
                    } else {
                        fieldE3 = E(cls, (String) obj2);
                        objArr3[i26] = fieldE3;
                    }
                    i19 = i7;
                    i20 = i81;
                    i21 = 0;
                    cls = cls;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE3);
                    i22 = iObjectFieldOffset4;
                    iArr2 = iArr4;
                }
                i7 = i24;
                i25 = iCharAt12 * 2;
                obj = objArr3[i25];
                if (obj instanceof Field) {
                    fieldE2 = (Field) obj;
                } else {
                    fieldE2 = E(cls, (String) obj);
                    objArr3[i25] = fieldE2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldE2);
                i26 = i25 + 1;
                obj2 = objArr3[i26];
                if (obj2 instanceof Field) {
                    fieldE3 = (Field) obj2;
                } else {
                    fieldE3 = E(cls, (String) obj2);
                    objArr3[i26] = fieldE3;
                }
                i19 = i7;
                i20 = i81;
                i21 = 0;
                cls = cls;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE3);
                i22 = iObjectFieldOffset5;
                iArr2 = iArr4;
            } else {
                int i82 = i7 + 1;
                Field fieldE4 = E(cls, (String) objArr3[i7]);
                if (i74 == 9 || i74 == 17) {
                    iArr2 = iArr4;
                    objArr2[((i66 / 3) * 2) + 1] = fieldE4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        iArr2 = iArr4;
                        i23 = i7 + 2;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i82];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        iArr2 = iArr4;
                        if (x0Var.a() == ProtoSyntax.PROTO2 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                            i23 = i7 + 2;
                            objArr2[((i66 / 3) * 2) + 1] = objArr3[i82];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                        if ((iCharAt11 & 4096) != 0 || i74 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i71;
                            i21 = 0;
                        } else {
                            int i83 = i71 + 1;
                            int iCharAt13 = str.charAt(i71);
                            if (iCharAt13 >= 55296) {
                                int i84 = iCharAt13 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                                int i85 = 13;
                                while (true) {
                                    i20 = i83 + 1;
                                    cCharAt9 = str.charAt(i83);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i84 |= (cCharAt9 & 8191) << i85;
                                    i85 += 13;
                                    i83 = i20;
                                }
                                iCharAt13 = i84 | (cCharAt9 << i85);
                            } else {
                                i20 = i83;
                            }
                            int i86 = (iCharAt13 / 32) + (i76 * 2);
                            Object obj3 = objArr3[i86];
                            if (obj3 instanceof Field) {
                                fieldE = (Field) obj3;
                            } else {
                                fieldE = E(cls, (String) obj3);
                                objArr3[i86] = fieldE;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                            i21 = iCharAt13 % 32;
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i63] = iObjectFieldOffset;
                            i63++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i22 = iObjectFieldOffset;
                    } else {
                        if (i74 == 50) {
                            int i87 = i64 + 1;
                            iArr[i64] = i66;
                            int i88 = (i66 / 3) * 2;
                            int i89 = i7 + 2;
                            objArr2[i88] = objArr3[i82];
                            if ((iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                i19 = i7 + 3;
                                objArr2[i88 + 1] = objArr3[i89];
                                iArr2 = iArr4;
                                i64 = i87;
                            } else {
                                i19 = i89;
                                i64 = i87;
                                iArr2 = iArr4;
                            }
                        } else {
                            iArr2 = iArr4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i71;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i71;
                            i21 = 0;
                        }
                        if (i74 >= 18) {
                            iArr[i63] = iObjectFieldOffset;
                            i63++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i22 = iObjectFieldOffset;
                    }
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i71;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i71;
                        i21 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i22 = iObjectFieldOffset;
                }
                i19 = i82;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i71;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i71;
                    i21 = 0;
                }
                if (i74 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
                iObjectFieldOffset3 = iObjectFieldOffset2;
                i22 = iObjectFieldOffset;
            }
            int i90 = i66 + 1;
            iArr2[i66] = i75;
            int i91 = i66 + 2;
            String str2 = str;
            iArr2[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & Barcode.FORMAT_PDF417) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i22;
            i66 += 3;
            iArr2[i91] = (i21 << 20) | iObjectFieldOffset3;
            cls = cls;
            objArr = objArr3;
            i7 = i19;
            str = str2;
            length = i17;
            iArr4 = iArr2;
            i33 = i20;
            i5 = i76;
            i31 = 55296;
        }
        a aVar = x0Var.f10484a;
        x0Var.a();
        return new p0(iArr4, objArr2, i3, i6, aVar, iArr, i8, i62, r0Var, e0Var, e1Var, qVar, l0Var);
    }

    public static long w(int i2) {
        return i2 & 1048575;
    }

    public static int x(long j2, Object obj) {
        return ((Integer) m1.f10448c.h(j2, obj)).intValue();
    }

    public static long y(long j2, Object obj) {
        return ((Long) m1.f10448c.h(j2, obj)).longValue();
    }

    public final void A(Object obj, long j2, l lVar, y0 y0Var, p pVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iU;
        this.f10467k.getClass();
        b bVarA = e0.a(j2, obj);
        j jVar = lVar.f10436a;
        int i2 = lVar.b;
        if ((i2 & 7) != 3) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            z zVarNewInstance = y0Var.newInstance();
            lVar.b(zVarNewInstance, y0Var, pVar);
            y0Var.c(zVarNewInstance);
            ((w0) bVarA).add(zVarNewInstance);
            if (jVar.c() || lVar.f10438d != 0) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == i2);
        lVar.f10438d = iU;
    }

    public final void B(Object obj, int i2, l lVar, y0 y0Var, p pVar) throws InvalidProtocolBufferException {
        int iU;
        this.f10467k.getClass();
        b bVarA = e0.a(i2 & 1048575, obj);
        j jVar = lVar.f10436a;
        int i3 = lVar.b;
        if ((i3 & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            z zVarNewInstance = y0Var.newInstance();
            lVar.c(zVarNewInstance, y0Var, pVar);
            y0Var.c(zVarNewInstance);
            ((w0) bVarA).add(zVarNewInstance);
            if (jVar.c() || lVar.f10438d != 0) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == i3);
        lVar.f10438d = iU;
    }

    public final void C(int i2, l lVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((536870912 & i2) != 0) {
            lVar.w(2);
            m1.o(obj, i2 & 1048575, lVar.f10436a.t());
        } else if (!this.f10462f) {
            m1.o(obj, i2 & 1048575, lVar.e());
        } else {
            lVar.w(2);
            m1.o(obj, i2 & 1048575, lVar.f10436a.s());
        }
    }

    public final void D(int i2, l lVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i2) != 0;
        e0 e0Var = this.f10467k;
        if (z) {
            e0Var.getClass();
            lVar.s(e0.a(i2 & 1048575, obj), true);
        } else {
            e0Var.getClass();
            lVar.s(e0.a(i2 & 1048575, obj), false);
        }
    }

    public final void F(int i2, Object obj) {
        int i3 = this.f10458a[i2 + 2];
        long j2 = 1048575 & i3;
        if (j2 == 1048575) {
            return;
        }
        m1.m(j2, obj, (1 << (i3 >>> 20)) | m1.f10448c.f(j2, obj));
    }

    public final void G(int i2, int i3, Object obj) {
        m1.m(this.f10458a[i3 + 2] & 1048575, obj, i2);
    }

    public final void H(Object obj, int i2, a aVar) {
        o.putObject(obj, K(i2) & 1048575, aVar);
        F(i2, obj);
    }

    public final void I(Object obj, int i2, int i3, a aVar) {
        o.putObject(obj, K(i3) & 1048575, aVar);
        G(i2, i3, obj);
    }

    public final int K(int i2) {
        return this.f10458a[i2 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void L(Object obj, j0 j0Var) throws IOException {
        int i2;
        boolean z;
        p0 p0Var = this;
        int[] iArr = p0Var.f10458a;
        int length = iArr.length;
        Unsafe unsafe = o;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iK = p0Var.K(i5);
            int i7 = iArr[i5];
            int iJ = J(iK);
            if (iJ <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iK & i3;
            switch (iJ) {
                case 0:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        double d2 = m1.f10448c.d(j2, obj);
                        m mVar = (m) j0Var.f10433a;
                        mVar.getClass();
                        mVar.t(i7, Double.doubleToRawLongBits(d2));
                    }
                    break;
                case 1:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        float fE = m1.f10448c.e(j2, obj);
                        m mVar2 = (m) j0Var.f10433a;
                        mVar2.getClass();
                        mVar2.r(i7, Float.floatToRawIntBits(fE));
                    }
                    p0Var = this;
                    break;
                case 2:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).E(i7, unsafe.getLong(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 3:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).E(i7, unsafe.getLong(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 4:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).v(i7, unsafe.getInt(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 5:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).t(i7, unsafe.getLong(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 6:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).r(i7, unsafe.getInt(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 7:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).o(i7, m1.f10448c.c(j2, obj));
                    }
                    p0Var = this;
                    break;
                case 8:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        N(i7, unsafe.getObject(obj, j2), j0Var);
                    }
                    p0Var = this;
                    break;
                case 9:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).y(i7, (a) unsafe.getObject(obj, j2), p0Var.l(i5));
                    }
                    break;
                case 10:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        j0Var.a(i7, (ByteString) unsafe.getObject(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 11:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).C(i7, unsafe.getInt(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 12:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).v(i7, unsafe.getInt(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 13:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).r(i7, unsafe.getInt(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 14:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        ((m) j0Var.f10433a).t(i7, unsafe.getLong(obj, j2));
                    }
                    p0Var = this;
                    break;
                case 15:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        int i10 = unsafe.getInt(obj, j2);
                        ((m) j0Var.f10433a).C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    p0Var = this;
                    break;
                case 16:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((m) j0Var.f10433a).E(i7, (j3 >> 63) ^ (j3 << 1));
                    }
                    p0Var = this;
                    break;
                case 17:
                    if (p0Var.n(obj, i5, i4, i6, i2)) {
                        j0Var.b(i7, unsafe.getObject(obj, j2), p0Var.l(i5));
                    }
                    break;
                case 18:
                    z0.o(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    z0.s(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 20:
                    z0.v(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 21:
                    z0.D(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 22:
                    z0.u(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 23:
                    z0.r(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 24:
                    z0.q(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 25:
                    z0.m(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 26:
                    z0.B(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    z0.w(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, p0Var.l(i5));
                    break;
                case 28:
                    z0.n(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var);
                    break;
                case 29:
                    z = false;
                    z0.C(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 30:
                    z = false;
                    z0.p(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 31:
                    z = false;
                    z0.x(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 32:
                    z = false;
                    z0.y(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 33:
                    z = false;
                    z0.z(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case 34:
                    z = false;
                    z0.A(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    z0.o(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 36:
                    z0.s(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 37:
                    z0.v(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 38:
                    z0.D(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 39:
                    z0.u(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 40:
                    z0.r(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    z0.q(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 42:
                    z0.m(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 43:
                    z0.C(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 44:
                    z0.p(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 45:
                    z0.x(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 46:
                    z0.y(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 47:
                    z0.z(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    z0.A(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, true);
                    break;
                case 49:
                    z0.t(iArr[i5], (List) unsafe.getObject(obj, j2), j0Var, p0Var.l(i5));
                    break;
                case 50:
                    p0Var.M(j0Var, i7, unsafe.getObject(obj, j2), i5);
                    break;
                case 51:
                    if (p0Var.p(i7, i5, obj)) {
                        double dDoubleValue = ((Double) m1.f10448c.h(j2, obj)).doubleValue();
                        m mVar3 = (m) j0Var.f10433a;
                        mVar3.getClass();
                        mVar3.t(i7, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (p0Var.p(i7, i5, obj)) {
                        float fFloatValue = ((Float) m1.f10448c.h(j2, obj)).floatValue();
                        m mVar4 = (m) j0Var.f10433a;
                        mVar4.getClass();
                        mVar4.r(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).E(i7, y(j2, obj));
                    }
                    break;
                case 54:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).E(i7, y(j2, obj));
                    }
                    break;
                case 55:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).v(i7, x(j2, obj));
                    }
                    break;
                case 56:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).t(i7, y(j2, obj));
                    }
                    break;
                case 57:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).r(i7, x(j2, obj));
                    }
                    break;
                case 58:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).o(i7, ((Boolean) m1.f10448c.h(j2, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (p0Var.p(i7, i5, obj)) {
                        N(i7, unsafe.getObject(obj, j2), j0Var);
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).y(i7, (a) unsafe.getObject(obj, j2), p0Var.l(i5));
                    }
                    break;
                case 61:
                    if (p0Var.p(i7, i5, obj)) {
                        j0Var.a(i7, (ByteString) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).C(i7, x(j2, obj));
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).v(i7, x(j2, obj));
                    }
                    break;
                case 64:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).r(i7, x(j2, obj));
                    }
                    break;
                case 65:
                    if (p0Var.p(i7, i5, obj)) {
                        ((m) j0Var.f10433a).t(i7, y(j2, obj));
                    }
                    break;
                case 66:
                    if (p0Var.p(i7, i5, obj)) {
                        int iX = x(j2, obj);
                        ((m) j0Var.f10433a).C(i7, (iX >> 31) ^ (iX << 1));
                    }
                    break;
                case 67:
                    if (p0Var.p(i7, i5, obj)) {
                        long jY = y(j2, obj);
                        ((m) j0Var.f10433a).E(i7, (jY << 1) ^ (jY >> 63));
                    }
                    break;
                case 68:
                    if (p0Var.p(i7, i5, obj)) {
                        j0Var.b(i7, unsafe.getObject(obj, j2), p0Var.l(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        ((g1) p0Var.f10468l).getClass();
        ((z) obj).unknownFields.d(j0Var);
    }

    public final void M(j0 j0Var, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            Object obj2 = this.b[(i3 / 3) * 2];
            this.f10469m.getClass();
            com.facebook.applinks.c cVar = ((k0) obj2).f10435a;
            m mVar = (m) j0Var.f10433a;
            mVar.getClass();
            for (Map.Entry entry : ((MapFieldLite) obj).entrySet()) {
                mVar.B(i2, 2);
                mVar.D(k0.a(cVar, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                t.b(mVar, (WireFormat$FieldType) cVar.b, 1, key);
                t.b(mVar, (WireFormat$FieldType) cVar.f16241c, 2, value);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!o(obj)) {
            com.google.gson.internal.c.t(defpackage.w.j(obj, "Mutating immutable message: "));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.f10458a;
            if (i2 >= iArr.length) {
                z0.k(this.f10468l, obj, obj2);
                return;
            }
            int iK = K(i2);
            long j2 = 1048575 & iK;
            int i3 = iArr[i2];
            switch (J(iK)) {
                case 0:
                    if (!m(i2, obj2)) {
                        obj3 = obj;
                    } else {
                        l1 l1Var = m1.f10448c;
                        obj3 = obj;
                        l1Var.l(obj3, j2, l1Var.d(j2, obj2));
                        F(i2, obj3);
                    }
                    break;
                case 1:
                    if (m(i2, obj2)) {
                        l1 l1Var2 = m1.f10448c;
                        l1Var2.m(obj, j2, l1Var2.e(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m(i2, obj2)) {
                        m1.n(obj, j2, m1.f10448c.g(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m(i2, obj2)) {
                        m1.n(obj, j2, m1.f10448c.g(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m(i2, obj2)) {
                        m1.n(obj, j2, m1.f10448c.g(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m(i2, obj2)) {
                        l1 l1Var3 = m1.f10448c;
                        l1Var3.j(obj, j2, l1Var3.c(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m(i2, obj2)) {
                        m1.o(obj, j2, m1.f10448c.h(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    r(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m(i2, obj2)) {
                        m1.o(obj, j2, m1.f10448c.h(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m(i2, obj2)) {
                        m1.n(obj, j2, m1.f10448c.g(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m(i2, obj2)) {
                        m1.m(j2, obj, m1.f10448c.f(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m(i2, obj2)) {
                        m1.n(obj, j2, m1.f10448c.g(j2, obj2));
                        F(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    r(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                case 49:
                    this.f10467k.getClass();
                    l1 l1Var4 = m1.f10448c;
                    b0 b0VarG = (b0) l1Var4.h(j2, obj);
                    b0 b0Var = (b0) l1Var4.h(j2, obj2);
                    int size = b0VarG.size();
                    int size2 = b0Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((b) b0VarG).b()) {
                            b0VarG = ((w0) b0VarG).g(size2 + size);
                        }
                        b0VarG.addAll(b0Var);
                    }
                    if (size > 0) {
                        b0Var = b0VarG;
                    }
                    m1.o(obj, j2, b0Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = z0.f10487a;
                    l1 l1Var5 = m1.f10448c;
                    Object objH = l1Var5.h(j2, obj);
                    Object objH2 = l1Var5.h(j2, obj2);
                    this.f10469m.getClass();
                    m1.o(obj, j2, l0.a(objH, objH2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (p(i3, i2, obj2)) {
                        m1.o(obj, j2, m1.f10448c.h(j2, obj2));
                        G(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    s(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (p(i3, i2, obj2)) {
                        m1.o(obj, j2, m1.f10448c.h(j2, obj2));
                        G(i3, i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    s(i2, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i2 += 3;
            obj = obj3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final void b(Object obj, j0 j0Var) throws IOException {
        j0Var.getClass();
        m mVar = (m) j0Var.f10433a;
        if (Writer$FieldOrder.ASCENDING != Writer$FieldOrder.DESCENDING) {
            L(obj, j0Var);
            return;
        }
        ((g1) this.f10468l).getClass();
        ((z) obj).unknownFields.d(j0Var);
        int[] iArr = this.f10458a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iK = K(length);
            int i2 = iArr[length];
            switch (J(iK)) {
                case 0:
                    if (m(length, obj)) {
                        double d2 = m1.f10448c.d(iK & 1048575, obj);
                        mVar.getClass();
                        mVar.t(i2, Double.doubleToRawLongBits(d2));
                    }
                    break;
                case 1:
                    if (m(length, obj)) {
                        float fE = m1.f10448c.e(iK & 1048575, obj);
                        mVar.getClass();
                        mVar.r(i2, Float.floatToRawIntBits(fE));
                    }
                    break;
                case 2:
                    if (m(length, obj)) {
                        mVar.E(i2, m1.f10448c.g(iK & 1048575, obj));
                    }
                    break;
                case 3:
                    if (m(length, obj)) {
                        mVar.E(i2, m1.f10448c.g(iK & 1048575, obj));
                    }
                    break;
                case 4:
                    if (m(length, obj)) {
                        mVar.v(i2, m1.f10448c.f(iK & 1048575, obj));
                    }
                    break;
                case 5:
                    if (m(length, obj)) {
                        mVar.t(i2, m1.f10448c.g(iK & 1048575, obj));
                    }
                    break;
                case 6:
                    if (m(length, obj)) {
                        mVar.r(i2, m1.f10448c.f(iK & 1048575, obj));
                    }
                    break;
                case 7:
                    if (m(length, obj)) {
                        mVar.o(i2, m1.f10448c.c(iK & 1048575, obj));
                    }
                    break;
                case 8:
                    if (m(length, obj)) {
                        N(i2, m1.f10448c.h(iK & 1048575, obj), j0Var);
                    }
                    break;
                case 9:
                    if (m(length, obj)) {
                        mVar.y(i2, (a) m1.f10448c.h(iK & 1048575, obj), l(length));
                    }
                    break;
                case 10:
                    if (m(length, obj)) {
                        j0Var.a(i2, (ByteString) m1.f10448c.h(iK & 1048575, obj));
                    }
                    break;
                case 11:
                    if (m(length, obj)) {
                        mVar.C(i2, m1.f10448c.f(iK & 1048575, obj));
                    }
                    break;
                case 12:
                    if (m(length, obj)) {
                        mVar.v(i2, m1.f10448c.f(iK & 1048575, obj));
                    }
                    break;
                case 13:
                    if (m(length, obj)) {
                        mVar.r(i2, m1.f10448c.f(iK & 1048575, obj));
                    }
                    break;
                case 14:
                    if (m(length, obj)) {
                        mVar.t(i2, m1.f10448c.g(iK & 1048575, obj));
                    }
                    break;
                case 15:
                    if (m(length, obj)) {
                        int iF = m1.f10448c.f(iK & 1048575, obj);
                        mVar.C(i2, (iF >> 31) ^ (iF << 1));
                    }
                    break;
                case 16:
                    if (m(length, obj)) {
                        long jG = m1.f10448c.g(iK & 1048575, obj);
                        mVar.E(i2, (jG >> 63) ^ (jG << 1));
                    }
                    break;
                case 17:
                    if (m(length, obj)) {
                        j0Var.b(i2, m1.f10448c.h(iK & 1048575, obj), l(length));
                    }
                    break;
                case 18:
                    z0.o(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    z0.s(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 20:
                    z0.v(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 21:
                    z0.D(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 22:
                    z0.u(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 23:
                    z0.r(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 24:
                    z0.q(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 25:
                    z0.m(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 26:
                    z0.B(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    z0.w(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, l(length));
                    break;
                case 28:
                    z0.n(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var);
                    break;
                case 29:
                    z0.C(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 30:
                    z0.p(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 31:
                    z0.x(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 32:
                    z0.y(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 33:
                    z0.z(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case 34:
                    z0.A(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    z0.o(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 36:
                    z0.s(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 37:
                    z0.v(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 38:
                    z0.D(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 39:
                    z0.u(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 40:
                    z0.r(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    z0.q(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 42:
                    z0.m(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 43:
                    z0.C(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 44:
                    z0.p(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 45:
                    z0.x(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 46:
                    z0.y(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 47:
                    z0.z(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    z0.A(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, true);
                    break;
                case 49:
                    z0.t(iArr[length], (List) m1.f10448c.h(iK & 1048575, obj), j0Var, l(length));
                    break;
                case 50:
                    M(j0Var, i2, m1.f10448c.h(iK & 1048575, obj), length);
                    break;
                case 51:
                    if (p(i2, length, obj)) {
                        double dDoubleValue = ((Double) m1.f10448c.h(iK & 1048575, obj)).doubleValue();
                        mVar.getClass();
                        mVar.t(i2, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (p(i2, length, obj)) {
                        float fFloatValue = ((Float) m1.f10448c.h(iK & 1048575, obj)).floatValue();
                        mVar.getClass();
                        mVar.r(i2, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (p(i2, length, obj)) {
                        mVar.E(i2, y(iK & 1048575, obj));
                    }
                    break;
                case 54:
                    if (p(i2, length, obj)) {
                        mVar.E(i2, y(iK & 1048575, obj));
                    }
                    break;
                case 55:
                    if (p(i2, length, obj)) {
                        mVar.v(i2, x(iK & 1048575, obj));
                    }
                    break;
                case 56:
                    if (p(i2, length, obj)) {
                        mVar.t(i2, y(iK & 1048575, obj));
                    }
                    break;
                case 57:
                    if (p(i2, length, obj)) {
                        mVar.r(i2, x(iK & 1048575, obj));
                    }
                    break;
                case 58:
                    if (p(i2, length, obj)) {
                        mVar.o(i2, ((Boolean) m1.f10448c.h(iK & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (p(i2, length, obj)) {
                        N(i2, m1.f10448c.h(iK & 1048575, obj), j0Var);
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (p(i2, length, obj)) {
                        mVar.y(i2, (a) m1.f10448c.h(iK & 1048575, obj), l(length));
                    }
                    break;
                case 61:
                    if (p(i2, length, obj)) {
                        j0Var.a(i2, (ByteString) m1.f10448c.h(iK & 1048575, obj));
                    }
                    break;
                case 62:
                    if (p(i2, length, obj)) {
                        mVar.C(i2, x(iK & 1048575, obj));
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (p(i2, length, obj)) {
                        mVar.v(i2, x(iK & 1048575, obj));
                    }
                    break;
                case 64:
                    if (p(i2, length, obj)) {
                        mVar.r(i2, x(iK & 1048575, obj));
                    }
                    break;
                case 65:
                    if (p(i2, length, obj)) {
                        mVar.t(i2, y(iK & 1048575, obj));
                    }
                    break;
                case 66:
                    if (p(i2, length, obj)) {
                        int iX = x(iK & 1048575, obj);
                        mVar.C(i2, (iX >> 31) ^ (iX << 1));
                    }
                    break;
                case 67:
                    if (p(i2, length, obj)) {
                        long jY = y(iK & 1048575, obj);
                        mVar.E(i2, (jY >> 63) ^ (jY << 1));
                    }
                    break;
                case 68:
                    if (p(i2, length, obj)) {
                        j0Var.b(i2, m1.f10448c.h(iK & 1048575, obj), l(length));
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final void c(Object obj) {
        if (o(obj)) {
            if (obj instanceof z) {
                z zVar = (z) obj;
                zVar.k(Integer.MAX_VALUE);
                zVar.memoizedHashCode = 0;
                zVar.h();
            }
            int[] iArr = this.f10458a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iK = K(i2);
                long j2 = 1048575 & iK;
                int iJ = J(iK);
                if (iJ != 9) {
                    if (iJ != 60 && iJ != 68) {
                        switch (iJ) {
                            case 17:
                                if (m(i2, obj)) {
                                    l(i2).c(o.getObject(obj, j2));
                                }
                                break;
                            case 18:
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case RequestError.NO_DEV_KEY /* 41 */:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            case 49:
                                this.f10467k.getClass();
                                ((b) ((b0) m1.f10448c.h(j2, obj))).c();
                                break;
                            case 50:
                                Unsafe unsafe = o;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    this.f10469m.getClass();
                                    ((MapFieldLite) object).f10392a = false;
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (p(iArr[i2], i2, obj)) {
                        l(i2).c(o.getObject(obj, j2));
                    }
                } else if (m(i2, obj)) {
                    l(i2).c(o.getObject(obj, j2));
                }
            }
            ((g1) this.f10468l).getClass();
            f1 f1Var = ((z) obj).unknownFields;
            if (f1Var.f10414e) {
                f1Var.f10414e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final boolean d(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.f10464h) {
            int i7 = this.f10463g[i6];
            int[] iArr = this.f10458a;
            int i8 = iArr[i7];
            int iK = K(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i3 = i5;
                i2 = i10;
            } else {
                int i12 = i5;
                i2 = i4;
                i3 = i12;
            }
            if ((268435456 & iK) == 0 || n(obj, i7, i2, i3, i11)) {
                int iJ = J(iK);
                if (iJ == 9 || iJ == 17) {
                    if (n(obj, i7, i2, i3, i11)) {
                        if (!l(i7).d(m1.f10448c.h(iK & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                } else {
                    if (iJ != 27) {
                        if (iJ == 60 || iJ == 68) {
                            if (p(i8, i7, obj)) {
                                if (!l(i7).d(m1.f10448c.h(iK & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        } else if (iJ != 49) {
                            if (iJ != 50) {
                                continue;
                            } else {
                                Object objH = m1.f10448c.h(iK & 1048575, obj);
                                this.f10469m.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) objH;
                                if (mapFieldLite.isEmpty()) {
                                    continue;
                                } else {
                                    if (((WireFormat$FieldType) ((k0) this.b[(i7 / 3) * 2]).f10435a.f16241c).getJavaType() != WireFormat$JavaType.MESSAGE) {
                                        continue;
                                    } else {
                                        y0 y0VarA = null;
                                        for (Object obj2 : mapFieldLite.values()) {
                                            if (y0VarA == null) {
                                                y0VarA = v0.f10478c.a(obj2.getClass());
                                            }
                                            if (!y0VarA.d(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3;
                        }
                    }
                    List list = (List) m1.f10448c.h(iK & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        y0 y0VarL = l(i7);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (y0VarL.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final void e(java.lang.Object r19, androidx.datastore.preferences.protobuf.l r20, androidx.datastore.preferences.protobuf.p r21) {
        /*
            Method dump skipped, instruction units count: 1868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.p0.e(java.lang.Object, androidx.datastore.preferences.protobuf.l, androidx.datastore.preferences.protobuf.p):void");
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0390  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final int f(z zVar) {
        int i2;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iF;
        int iH7;
        int iA;
        int iC;
        int iH8;
        int size;
        int i3;
        int iH9;
        int iH10;
        int size2;
        int iH11;
        int i4;
        int iJ3;
        int iA2;
        int iH12;
        int i5;
        p0 p0Var = this;
        z zVar2 = zVar;
        Unsafe unsafe = o;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int iF2 = 0;
        while (true) {
            int[] iArr = p0Var.f10458a;
            if (i7 >= iArr.length) {
                ((g1) p0Var.f10468l).getClass();
                return zVar2.unknownFields.b() + iF2;
            }
            int iK = p0Var.K(i7);
            int iJ4 = J(iK);
            int i9 = iArr[i7];
            int i10 = iArr[i7 + 2];
            int i11 = i10 & 1048575;
            if (iJ4 <= 17) {
                if (i11 != i6) {
                    i8 = i11 == 1048575 ? 0 : unsafe.getInt(zVar2, i11);
                    i6 = i11;
                }
                i2 = 1 << (i10 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iK & 1048575;
            if (iJ4 >= FieldType.DOUBLE_LIST_PACKED.id()) {
                FieldType.SINT64_LIST_PACKED.id();
            }
            switch (iJ4) {
                case 0:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH = m.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 1:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH2 = m.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 2:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        long j3 = unsafe.getLong(zVar2, j2);
                        iH3 = m.h(i9);
                        iJ = m.j(j3);
                        iF2 += iJ + iH3;
                    }
                    p0Var = this;
                    break;
                case 3:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        long j4 = unsafe.getLong(zVar2, j2);
                        iH3 = m.h(i9);
                        iJ = m.j(j4);
                        iF2 += iJ + iH3;
                    }
                    p0Var = this;
                    break;
                case 4:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        int i12 = unsafe.getInt(zVar2, j2);
                        iH4 = m.h(i9);
                        iJ2 = m.j(i12);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    p0Var = this;
                    break;
                case 5:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH5 = m.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 6:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH2 = m.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 7:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH6 = m.h(i9) + 1;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 8:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        Object object = unsafe.getObject(zVar2, j2);
                        iF2 = (object instanceof ByteString ? m.f(i9, (ByteString) object) : m.g((String) object) + m.h(i9)) + iF2;
                    }
                    p0Var = this;
                    break;
                case 9:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        Object object2 = unsafe.getObject(zVar2, j2);
                        y0 y0VarL = p0Var.l(i7);
                        Class cls = z0.f10487a;
                        int iH13 = m.h(i9);
                        int iA3 = ((a) object2).a(y0VarL);
                        iF2 += m.i(iA3) + iA3 + iH13;
                    }
                    break;
                case 10:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iF = m.f(i9, (ByteString) unsafe.getObject(zVar2, j2));
                        iF2 += iF;
                    }
                    p0Var = this;
                    break;
                case 11:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        int i13 = unsafe.getInt(zVar2, j2);
                        iH4 = m.h(i9);
                        iJ2 = m.i(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    p0Var = this;
                    break;
                case 12:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        int i14 = unsafe.getInt(zVar2, j2);
                        iH4 = m.h(i9);
                        iJ2 = m.j(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    p0Var = this;
                    break;
                case 13:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH2 = m.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 14:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        iH5 = m.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    p0Var = this;
                    zVar2 = zVar;
                    break;
                case 15:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        int i15 = unsafe.getInt(zVar2, j2);
                        iH4 = m.h(i9);
                        iJ2 = m.i((i15 >> 31) ^ (i15 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    p0Var = this;
                    break;
                case 16:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        long j5 = unsafe.getLong(zVar2, j2);
                        iH3 = m.h(i9);
                        iJ = m.j((j5 << 1) ^ (j5 >> 63));
                        iF2 += iJ + iH3;
                    }
                    p0Var = this;
                    break;
                case 17:
                    if (p0Var.n(zVar2, i7, i6, i8, i2)) {
                        a aVar = (a) unsafe.getObject(zVar2, j2);
                        y0 y0VarL2 = p0Var.l(i7);
                        iH7 = m.h(i9) * 2;
                        iA = aVar.a(y0VarL2);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 18:
                    iC = z0.c(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    iC = z0.b(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(zVar2, j2);
                    Class cls2 = z0.f10487a;
                    if (list.size() == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = (m.h(i9) * list.size()) + z0.e(list);
                    }
                    iF2 += iH8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(zVar2, j2);
                    Class cls3 = z0.f10487a;
                    size = list2.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.i(list2);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(zVar2, j2);
                    Class cls4 = z0.f10487a;
                    size = list3.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.d(list3);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case 23:
                    iC = z0.c(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case 24:
                    iC = z0.b(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(zVar2, j2);
                    Class cls5 = z0.f10487a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (m.h(i9) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(zVar2, j2);
                    Class cls6 = z0.f10487a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = m.h(i9) * size4;
                        if (list5 instanceof d0) {
                            d0 d0Var = (d0) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object objL0 = d0Var.l0();
                                if (objL0 instanceof ByteString) {
                                    int size5 = ((ByteString) objL0).size();
                                    iH8 = m.i(size5) + size5 + iH8;
                                } else {
                                    iH8 = m.g((String) objL0) + iH8;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof ByteString) {
                                    int size6 = ((ByteString) obj).size();
                                    iH8 = m.i(size6) + size6 + iH8;
                                } else {
                                    iH8 = m.g((String) obj) + iH8;
                                }
                            }
                        }
                    }
                    iF2 += iH8;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    List list6 = (List) unsafe.getObject(zVar2, j2);
                    y0 y0VarL3 = p0Var.l(i7);
                    Class cls7 = z0.f10487a;
                    int size7 = list6.size();
                    if (size7 == 0) {
                        iH10 = 0;
                    } else {
                        iH10 = m.h(i9) * size7;
                        for (int i18 = 0; i18 < size7; i18++) {
                            int iA4 = ((a) list6.get(i18)).a(y0VarL3);
                            iH10 += m.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(zVar2, j2);
                    Class cls8 = z0.f10487a;
                    int size8 = list7.size();
                    if (size8 == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = m.h(i9) * size8;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int size9 = ((ByteString) list7.get(i19)).size();
                            iH8 += m.i(size9) + size9;
                        }
                    }
                    iF2 += iH8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(zVar2, j2);
                    Class cls9 = z0.f10487a;
                    size = list8.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.h(list8);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(zVar2, j2);
                    Class cls10 = z0.f10487a;
                    size = list9.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.a(list9);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case 31:
                    iC = z0.b(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case 32:
                    iC = z0.c(i9, (List) unsafe.getObject(zVar2, j2));
                    iF2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(zVar2, j2);
                    Class cls11 = z0.f10487a;
                    size = list10.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.f(list10);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(zVar2, j2);
                    Class cls12 = z0.f10487a;
                    size = list11.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i3 = z0.g(list11);
                        iH9 = m.h(i9);
                        iH8 = (iH9 * size) + i3;
                    }
                    iF2 += iH8;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    List list12 = (List) unsafe.getObject(zVar2, j2);
                    Class cls13 = z0.f10487a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(zVar2, j2);
                    Class cls14 = z0.f10487a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 37:
                    size2 = z0.e((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 38:
                    size2 = z0.i((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 39:
                    size2 = z0.d((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(zVar2, j2);
                    Class cls15 = z0.f10487a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    List list15 = (List) unsafe.getObject(zVar2, j2);
                    Class cls16 = z0.f10487a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(zVar2, j2);
                    Class cls17 = z0.f10487a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 43:
                    size2 = z0.h((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 44:
                    size2 = z0.a((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(zVar2, j2);
                    Class cls18 = z0.f10487a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(zVar2, j2);
                    Class cls19 = z0.f10487a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 47:
                    size2 = z0.f((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    size2 = z0.g((List) unsafe.getObject(zVar2, j2));
                    if (size2 > 0) {
                        iH11 = m.h(i9);
                        i4 = m.i(size2);
                        iJ3 = i4 + iH11;
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(zVar2, j2);
                    y0 y0VarL4 = p0Var.l(i7);
                    Class cls20 = z0.f10487a;
                    int size10 = list19.size();
                    if (size10 == 0) {
                        iA2 = 0;
                    } else {
                        iA2 = 0;
                        for (int i20 = 0; i20 < size10; i20++) {
                            iA2 += ((a) list19.get(i20)).a(y0VarL4) + (m.h(i9) * 2);
                        }
                    }
                    iF2 += iA2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(zVar2, j2);
                    Object obj2 = p0Var.b[(i7 / 3) * 2];
                    p0Var.f10469m.getClass();
                    MapFieldLite mapFieldLite = (MapFieldLite) object3;
                    k0 k0Var = (k0) obj2;
                    if (mapFieldLite.isEmpty()) {
                        iH10 = 0;
                    } else {
                        iH10 = 0;
                        for (Map.Entry entry : mapFieldLite.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            k0Var.getClass();
                            int iH14 = m.h(i9);
                            int iA5 = k0.a(k0Var.f10435a, key, value);
                            iH10 += m.i(iA5) + iA5 + iH14;
                        }
                    }
                    iF2 += iH10;
                    break;
                case 51:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH = m.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 52:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH12 = m.h(i9);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 53:
                    if (p0Var.p(i9, i7, zVar2)) {
                        long jY = y(j2, zVar2);
                        size2 = m.h(i9);
                        iJ3 = m.j(jY);
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 54:
                    if (p0Var.p(i9, i7, zVar2)) {
                        long jY2 = y(j2, zVar2);
                        size2 = m.h(i9);
                        iJ3 = m.j(jY2);
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 55:
                    if (p0Var.p(i9, i7, zVar2)) {
                        int iX = x(j2, zVar2);
                        iH7 = m.h(i9);
                        iA = m.j(iX);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 56:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH = m.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 57:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH12 = m.h(i9);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 58:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iC = m.h(i9) + 1;
                        iF2 += iC;
                    }
                    break;
                case 59:
                    if (p0Var.p(i9, i7, zVar2)) {
                        Object object4 = unsafe.getObject(zVar2, j2);
                        iF2 = (object4 instanceof ByteString ? m.f(i9, (ByteString) object4) : m.g((String) object4) + m.h(i9)) + iF2;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (p0Var.p(i9, i7, zVar2)) {
                        Object object5 = unsafe.getObject(zVar2, j2);
                        y0 y0VarL5 = p0Var.l(i7);
                        Class cls21 = z0.f10487a;
                        int iH15 = m.h(i9);
                        int iA6 = ((a) object5).a(y0VarL5);
                        i5 = m.i(iA6) + iA6 + iH15;
                        iF2 += i5;
                    }
                    break;
                case 61:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iC = m.f(i9, (ByteString) unsafe.getObject(zVar2, j2));
                        iF2 += iC;
                    }
                    break;
                case 62:
                    if (p0Var.p(i9, i7, zVar2)) {
                        int iX2 = x(j2, zVar2);
                        iH7 = m.h(i9);
                        iA = m.i(iX2);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (p0Var.p(i9, i7, zVar2)) {
                        int iX3 = x(j2, zVar2);
                        iH7 = m.h(i9);
                        iA = m.j(iX3);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 64:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH12 = m.h(i9);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 65:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iH = m.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 66:
                    if (p0Var.p(i9, i7, zVar2)) {
                        int iX4 = x(j2, zVar2);
                        iH7 = m.h(i9);
                        iA = m.i((iX4 >> 31) ^ (iX4 << 1));
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 67:
                    if (p0Var.p(i9, i7, zVar2)) {
                        long jY3 = y(j2, zVar2);
                        size2 = m.h(i9);
                        iJ3 = m.j((jY3 << 1) ^ (jY3 >> 63));
                        i5 = iJ3 + size2;
                        iF2 += i5;
                    }
                    break;
                case 68:
                    if (p0Var.p(i9, i7, zVar2)) {
                        iC = ((a) unsafe.getObject(zVar2, j2)).a(p0Var.l(i7)) + (m.h(i9) * 2);
                        iF2 += iC;
                    }
                    break;
            }
            i7 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final int g(z zVar) {
        int i2;
        int iB;
        int i3;
        int[] iArr = this.f10458a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iK = K(i5);
            int i6 = iArr[i5];
            long j2 = 1048575 & iK;
            int i7 = 1237;
            int iHashCode = 37;
            switch (J(iK)) {
                case 0:
                    i2 = i4 * 53;
                    iB = c0.b(Double.doubleToLongBits(m1.f10448c.d(j2, zVar)));
                    i4 = iB + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iB = Float.floatToIntBits(m1.f10448c.e(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iB = c0.b(m1.f10448c.g(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iB = c0.b(m1.f10448c.g(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 4:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iB = c0.b(m1.f10448c.g(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 6:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zC = m1.f10448c.c(j2, zVar);
                    Charset charset = c0.f10402a;
                    if (zC) {
                        i7 = 1231;
                    }
                    i4 = i7 + i3;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iB = ((String) m1.f10448c.h(j2, zVar)).hashCode();
                    i4 = iB + i2;
                    break;
                case 9:
                    Object objH = m1.f10448c.h(j2, zVar);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iB = m1.f10448c.h(j2, zVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iB = c0.b(m1.f10448c.g(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 15:
                    i2 = i4 * 53;
                    iB = m1.f10448c.f(j2, zVar);
                    i4 = iB + i2;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iB = c0.b(m1.f10448c.g(j2, zVar));
                    i4 = iB + i2;
                    break;
                case 17:
                    Object objH2 = m1.f10448c.h(j2, zVar);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 18:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                case 49:
                    i2 = i4 * 53;
                    iB = m1.f10448c.h(j2, zVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iB = m1.f10448c.h(j2, zVar).hashCode();
                    i4 = iB + i2;
                    break;
                case 51:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(Double.doubleToLongBits(((Double) m1.f10448c.h(j2, zVar)).doubleValue()));
                        i4 = iB + i2;
                    }
                    break;
                case 52:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = Float.floatToIntBits(((Float) m1.f10448c.h(j2, zVar)).floatValue());
                        i4 = iB + i2;
                    }
                    break;
                case 53:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(y(j2, zVar));
                        i4 = iB + i2;
                    }
                    break;
                case 54:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(y(j2, zVar));
                        i4 = iB + i2;
                    }
                    break;
                case 55:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case 56:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(y(j2, zVar));
                        i4 = iB + i2;
                    }
                    break;
                case 57:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case 58:
                    if (p(i6, i5, zVar)) {
                        i3 = i4 * 53;
                        boolean zBooleanValue = ((Boolean) m1.f10448c.h(j2, zVar)).booleanValue();
                        Charset charset2 = c0.f10402a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i4 = i7 + i3;
                    }
                    break;
                case 59:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = ((String) m1.f10448c.h(j2, zVar)).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = m1.f10448c.h(j2, zVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case 61:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = m1.f10448c.h(j2, zVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
                case 62:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case 64:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case 65:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(y(j2, zVar));
                        i4 = iB + i2;
                    }
                    break;
                case 66:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = x(j2, zVar);
                        i4 = iB + i2;
                    }
                    break;
                case 67:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = c0.b(y(j2, zVar));
                        i4 = iB + i2;
                    }
                    break;
                case 68:
                    if (p(i6, i5, zVar)) {
                        i2 = i4 * 53;
                        iB = m1.f10448c.h(j2, zVar).hashCode();
                        i4 = iB + i2;
                    }
                    break;
            }
        }
        ((g1) this.f10468l).getClass();
        return zVar.unknownFields.hashCode() + (i4 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.y0
    public final boolean h(z zVar, z zVar2) {
        int[] iArr = this.f10458a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean zL = true;
            if (i2 < length) {
                int iK = K(i2);
                long j2 = iK & 1048575;
                switch (J(iK)) {
                    case 0:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var = m1.f10448c;
                            if (Double.doubleToLongBits(l1Var.d(j2, zVar)) != Double.doubleToLongBits(l1Var.d(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var2 = m1.f10448c;
                            if (Float.floatToIntBits(l1Var2.e(j2, zVar)) != Float.floatToIntBits(l1Var2.e(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var3 = m1.f10448c;
                            if (l1Var3.g(j2, zVar) != l1Var3.g(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var4 = m1.f10448c;
                            if (l1Var4.g(j2, zVar) != l1Var4.g(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var5 = m1.f10448c;
                            if (l1Var5.f(j2, zVar) != l1Var5.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var6 = m1.f10448c;
                            if (l1Var6.g(j2, zVar) != l1Var6.g(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var7 = m1.f10448c;
                            if (l1Var7.f(j2, zVar) != l1Var7.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var8 = m1.f10448c;
                            if (l1Var8.c(j2, zVar) != l1Var8.c(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var9 = m1.f10448c;
                            if (!z0.l(l1Var9.h(j2, zVar), l1Var9.h(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var10 = m1.f10448c;
                            if (!z0.l(l1Var10.h(j2, zVar), l1Var10.h(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var11 = m1.f10448c;
                            if (!z0.l(l1Var11.h(j2, zVar), l1Var11.h(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var12 = m1.f10448c;
                            if (l1Var12.f(j2, zVar) != l1Var12.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var13 = m1.f10448c;
                            if (l1Var13.f(j2, zVar) != l1Var13.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var14 = m1.f10448c;
                            if (l1Var14.f(j2, zVar) != l1Var14.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var15 = m1.f10448c;
                            if (l1Var15.g(j2, zVar) != l1Var15.g(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var16 = m1.f10448c;
                            if (l1Var16.f(j2, zVar) != l1Var16.f(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var17 = m1.f10448c;
                            if (l1Var17.g(j2, zVar) != l1Var17.g(j2, zVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!i(zVar, zVar2, i2)) {
                            zL = false;
                        } else {
                            l1 l1Var18 = m1.f10448c;
                            if (!z0.l(l1Var18.h(j2, zVar), l1Var18.h(j2, zVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 18:
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case RequestError.NO_DEV_KEY /* 41 */:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    case 49:
                        l1 l1Var19 = m1.f10448c;
                        zL = z0.l(l1Var19.h(j2, zVar), l1Var19.h(j2, zVar2));
                        break;
                    case 50:
                        l1 l1Var20 = m1.f10448c;
                        zL = z0.l(l1Var20.h(j2, zVar), l1Var20.h(j2, zVar2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    case 61:
                    case 62:
                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j3 = iArr[i2 + 2] & 1048575;
                        l1 l1Var21 = m1.f10448c;
                        if (l1Var21.f(j3, zVar) != l1Var21.f(j3, zVar2) || !z0.l(l1Var21.h(j2, zVar), l1Var21.h(j2, zVar2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i2 += 3;
                }
            } else {
                g1 g1Var = (g1) this.f10468l;
                g1Var.getClass();
                f1 f1Var = zVar.unknownFields;
                g1Var.getClass();
                if (f1Var.equals(zVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(z zVar, z zVar2, int i2) {
        return m(i2, zVar) == m(i2, zVar2);
    }

    public final void j(int i2, Object obj, Object obj2) {
        int i3 = this.f10458a[i2];
        if (m1.f10448c.h(K(i2) & 1048575, obj) == null) {
            return;
        }
        k(i2);
    }

    public final void k(int i2) {
        if (this.b[((i2 / 3) * 2) + 1] == null) {
            return;
        }
        defpackage.e.c();
    }

    public final y0 l(int i2) {
        int i3 = (i2 / 3) * 2;
        Object[] objArr = this.b;
        y0 y0Var = (y0) objArr[i3];
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0VarA = v0.f10478c.a((Class) objArr[i3 + 1]);
        objArr[i3] = y0VarA;
        return y0VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean m(int i2, Object obj) {
        int i3 = this.f10458a[i2 + 2];
        long j2 = i3 & 1048575;
        if (j2 != 1048575) {
            if (((1 << (i3 >>> 20)) & m1.f10448c.f(j2, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iK = K(i2);
        long j3 = iK & 1048575;
        switch (J(iK)) {
            case 0:
                if (Double.doubleToRawLongBits(m1.f10448c.d(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(m1.f10448c.e(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (m1.f10448c.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (m1.f10448c.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (m1.f10448c.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return m1.f10448c.c(j3, obj);
            case 8:
                Object objH = m1.f10448c.h(j3, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof ByteString) {
                    return !ByteString.b.equals(objH);
                }
                kotlinx.io.a.w();
                return false;
            case 9:
                if (m1.f10448c.h(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ByteString.b.equals(m1.f10448c.h(j3, obj));
            case 11:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (m1.f10448c.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (m1.f10448c.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (m1.f10448c.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (m1.f10448c.h(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                kotlinx.io.a.w();
                return false;
        }
    }

    public final boolean n(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return m(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final z newInstance() {
        this.f10466j.getClass();
        return ((z) this.f10461e).i();
    }

    public final boolean p(int i2, int i3, Object obj) {
        return m1.f10448c.f((long) (this.f10458a[i3 + 2] & 1048575), obj) == i2;
    }

    public final void q(Object obj, int i2, Object obj2, p pVar, l lVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long jK = K(i2) & 1048575;
        Object objH = m1.f10448c.h(jK, obj);
        l0 l0Var = this.f10469m;
        if (objH == null) {
            l0Var.getClass();
            objH = MapFieldLite.b.b();
            m1.o(obj, jK, objH);
        } else {
            l0Var.getClass();
            if (!((MapFieldLite) objH).f10392a) {
                MapFieldLite mapFieldLiteB = MapFieldLite.b.b();
                l0.a(mapFieldLiteB, objH);
                m1.o(obj, jK, mapFieldLiteB);
                objH = mapFieldLiteB;
            }
        }
        l0Var.getClass();
        MapFieldLite mapFieldLite = (MapFieldLite) objH;
        com.facebook.applinks.c cVar = ((k0) obj2).f10435a;
        lVar.w(2);
        j jVar = lVar.f10436a;
        int iE = jVar.e(jVar.v());
        Object obj3 = cVar.f16242d;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = lVar.a();
                if (iA == Integer.MAX_VALUE || jVar.c()) {
                    break;
                }
                if (iA == 1) {
                    objI = lVar.i((WireFormat$FieldType) cVar.b, null, null);
                } else if (iA != 2) {
                    try {
                        if (!lVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!lVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = lVar.i((WireFormat$FieldType) cVar.f16241c, obj3.getClass(), pVar);
                }
            } catch (Throwable th) {
                jVar.d(iE);
                throw th;
            }
        }
        mapFieldLite.put(objI, objI2);
        jVar.d(iE);
    }

    public final void r(int i2, Object obj, Object obj2) {
        if (m(i2, obj2)) {
            long jK = K(i2) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jK);
            if (object == null) {
                in.swiggy.android.widget.dish.compose.factory.d.d(" is present but null: ", obj2, "Source subfield ", this.f10458a[i2]);
                return;
            }
            y0 y0VarL = l(i2);
            if (!m(i2, obj)) {
                if (o(object)) {
                    z zVarNewInstance = y0VarL.newInstance();
                    y0VarL.a(zVarNewInstance, object);
                    unsafe.putObject(obj, jK, zVarNewInstance);
                } else {
                    unsafe.putObject(obj, jK, object);
                }
                F(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jK);
            if (!o(object2)) {
                z zVarNewInstance2 = y0VarL.newInstance();
                y0VarL.a(zVarNewInstance2, object2);
                unsafe.putObject(obj, jK, zVarNewInstance2);
                object2 = zVarNewInstance2;
            }
            y0VarL.a(object2, object);
        }
    }

    public final void s(int i2, Object obj, Object obj2) {
        int[] iArr = this.f10458a;
        int i3 = iArr[i2];
        if (p(i3, i2, obj2)) {
            long jK = K(i2) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jK);
            if (object == null) {
                in.swiggy.android.widget.dish.compose.factory.d.d(" is present but null: ", obj2, "Source subfield ", iArr[i2]);
                return;
            }
            y0 y0VarL = l(i2);
            if (!p(i3, i2, obj)) {
                if (o(object)) {
                    z zVarNewInstance = y0VarL.newInstance();
                    y0VarL.a(zVarNewInstance, object);
                    unsafe.putObject(obj, jK, zVarNewInstance);
                } else {
                    unsafe.putObject(obj, jK, object);
                }
                G(i3, i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jK);
            if (!o(object2)) {
                z zVarNewInstance2 = y0VarL.newInstance();
                y0VarL.a(zVarNewInstance2, object2);
                unsafe.putObject(obj, jK, zVarNewInstance2);
                object2 = zVarNewInstance2;
            }
            y0VarL.a(object2, object);
        }
    }

    public final Object t(int i2, Object obj) {
        y0 y0VarL = l(i2);
        long jK = K(i2) & 1048575;
        if (!m(i2, obj)) {
            return y0VarL.newInstance();
        }
        Object object = o.getObject(obj, jK);
        if (o(object)) {
            return object;
        }
        z zVarNewInstance = y0VarL.newInstance();
        if (object != null) {
            y0VarL.a(zVarNewInstance, object);
        }
        return zVarNewInstance;
    }

    public final Object u(int i2, int i3, Object obj) {
        y0 y0VarL = l(i3);
        if (!p(i2, i3, obj)) {
            return y0VarL.newInstance();
        }
        Object object = o.getObject(obj, K(i3) & 1048575);
        if (o(object)) {
            return object;
        }
        z zVarNewInstance = y0VarL.newInstance();
        if (object != null) {
            y0VarL.a(zVarNewInstance, object);
        }
        return zVarNewInstance;
    }

    public final int z(int i2) {
        if (i2 < this.f10459c || i2 > this.f10460d) {
            return -1;
        }
        int[] iArr = this.f10458a;
        int length = (iArr.length / 3) - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }
}
