package com.google.android.gms.internal.mlkit_genai_prompt;

import com.appsflyer.attribution.RequestError;
import com.appsflyer.internal.k;
import com.google.gson.internal.c;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import defpackage.e;
import defpackage.w;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzapq<T> implements zzapx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzaqp.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzapn zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzaqi zzl;
    private final zzaoc zzm;

    private zzapq(int[] iArr, Object[] objArr, int i2, int i3, zzapn zzapnVar, boolean z, int[] iArr2, int i4, int i5, zzaps zzapsVar, zzapa zzapaVar, zzaqi zzaqiVar, zzaoc zzaocVar, zzapi zzapiVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        boolean z2 = false;
        if (zzaocVar != null && (zzapnVar instanceof zzaol)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i4;
        this.zzk = i5;
        this.zzl = zzaqiVar;
        this.zzm = zzaocVar;
        this.zzg = zzapnVar;
    }

    private final void zzA(Object obj, int i2, int i3) {
        zzaqp.zzn(obj, zzl(i3) & 1048575, i2);
    }

    private final void zzB(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzo(i2) & 1048575, obj2);
        zzz(obj, i2);
    }

    private final void zzC(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzo(i3) & 1048575, obj2);
        zzA(obj, i2, i3);
    }

    private final boolean zzD(Object obj, Object obj2, int i2) {
        return zzE(obj, i2) == zzE(obj2, i2);
    }

    private final boolean zzE(Object obj, int i2) {
        int iZzl = zzl(i2);
        long j2 = iZzl & 1048575;
        if (j2 != 1048575) {
            return ((1 << (iZzl >>> 20)) & zzaqp.zzc(obj, j2)) != 0;
        }
        int iZzo = zzo(i2);
        long j3 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzaqp.zza(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzaqp.zzb(obj, j3)) != 0;
            case 2:
                return zzaqp.zzd(obj, j3) != 0;
            case 3:
                return zzaqp.zzd(obj, j3) != 0;
            case 4:
                return zzaqp.zzc(obj, j3) != 0;
            case 5:
                return zzaqp.zzd(obj, j3) != 0;
            case 6:
                return zzaqp.zzc(obj, j3) != 0;
            case 7:
                return zzaqp.zzt(obj, j3);
            case 8:
                Object objZzf = zzaqp.zzf(obj, j3);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzanp) {
                    return !zzanp.zza.equals(objZzf);
                }
                kotlinx.io.a.w();
                return false;
            case 9:
                return zzaqp.zzf(obj, j3) != null;
            case 10:
                return !zzanp.zza.equals(zzaqp.zzf(obj, j3));
            case 11:
                return zzaqp.zzc(obj, j3) != 0;
            case 12:
                return zzaqp.zzc(obj, j3) != 0;
            case 13:
                return zzaqp.zzc(obj, j3) != 0;
            case 14:
                return zzaqp.zzd(obj, j3) != 0;
            case 15:
                return zzaqp.zzc(obj, j3) != 0;
            case 16:
                return zzaqp.zzd(obj, j3) != 0;
            case 17:
                return zzaqp.zzf(obj, j3) != null;
            default:
                kotlinx.io.a.w();
                return false;
        }
    }

    private final boolean zzF(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzE(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean zzG(Object obj, int i2, zzapx zzapxVar) {
        return zzapxVar.zzi(zzaqp.zzf(obj, i2 & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzaoo) {
            return ((zzaoo) obj).zzw();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i2, int i3) {
        return zzaqp.zzc(obj, (long) (zzl(i3) & 1048575)) == i2;
    }

    public static zzaqj zzc(Object obj) {
        zzaoo zzaooVar = (zzaoo) obj;
        zzaqj zzaqjVar = zzaooVar.zzc;
        if (zzaqjVar != zzaqj.zza()) {
            return zzaqjVar;
        }
        zzaqj zzaqjVarZzd = zzaqj.zzd();
        zzaooVar.zzc = zzaqjVarZzd;
        return zzaqjVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzapq zzj(Class cls, zzapk zzapkVar, zzaps zzapsVar, zzapa zzapaVar, zzaqi zzaqiVar, zzaoc zzaocVar, zzapi zzapiVar) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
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
        zzapw zzapwVar;
        int i18;
        Object[] objArr;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field fieldZzv;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldZzv2;
        Field fieldZzv3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzapkVar instanceof zzapw)) {
            throw null;
        }
        zzapw zzapwVar2 = (zzapw) zzapkVar;
        String strZzd = zzapwVar2.zzd();
        int length = strZzd.length();
        char c3 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i2 = i36 + 1;
                if (strZzd.charAt(i36) < 55296) {
                    break;
                }
                i36 = i2;
            }
        } else {
            i2 = 1;
        }
        int i37 = i2 + 1;
        int iCharAt2 = strZzd.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strZzd.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i7 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i6 = 0;
            iArr = zza;
            i8 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = strZzd.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i42 = 13;
                while (true) {
                    i16 = i40 + 1;
                    cCharAt8 = strZzd.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i16;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i16;
            }
            int i43 = i40 + 1;
            int iCharAt4 = strZzd.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i45 = 13;
                while (true) {
                    i15 = i43 + 1;
                    cCharAt7 = strZzd.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i15;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i15;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strZzd.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i48 = 13;
                while (true) {
                    i14 = i46 + 1;
                    cCharAt6 = strZzd.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i14;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i14;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strZzd.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i51 = 13;
                while (true) {
                    i13 = i49 + 1;
                    cCharAt5 = strZzd.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i13;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i13;
            }
            int i52 = i49 + 1;
            iCharAt = strZzd.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i54 = 13;
                while (true) {
                    i12 = i52 + 1;
                    cCharAt4 = strZzd.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i12;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i12;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strZzd.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i57 = 13;
                while (true) {
                    i11 = i55 + 1;
                    cCharAt3 = strZzd.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i11;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i11;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strZzd.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i60 = 13;
                while (true) {
                    i10 = i58 + 1;
                    cCharAt2 = strZzd.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i10;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i10;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strZzd.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i63 = 13;
                while (true) {
                    i9 = i61 + 1;
                    cCharAt = strZzd.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i9;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i9;
            }
            int i64 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i65 = iCharAt7;
            i3 = iCharAt5;
            i4 = i65;
            i5 = iCharAt6;
            i6 = iCharAt9;
            i7 = i64;
            iArr = iArr2;
            i8 = iCharAt3;
            i37 = i61;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzapwVar2.zze();
        Class<?> cls2 = zzapwVar2.zza().getClass();
        int i66 = i6 + i4;
        int i67 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i67];
        int i68 = i6;
        int i69 = i66;
        int i70 = 0;
        int i71 = 0;
        while (i37 < length) {
            int i72 = i37 + 1;
            int iCharAt10 = strZzd.charAt(i37);
            if (iCharAt10 >= c3) {
                int i73 = iCharAt10 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i34 = i74 + 1;
                    cCharAt12 = strZzd.charAt(i74);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i34;
                }
                iCharAt10 = i73 | (cCharAt12 << i75);
                i17 = i34;
            } else {
                i17 = i72;
            }
            int i76 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c3) {
                int i77 = iCharAt11 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i33 = i78 + 1;
                    cCharAt11 = strZzd.charAt(i78);
                    zzapwVar = zzapwVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                    zzapwVar2 = zzapwVar;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i18 = i33;
            } else {
                zzapwVar = zzapwVar2;
                i18 = i76;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i71] = i70;
                i71++;
            }
            int i80 = iCharAt11 & 255;
            int i81 = length;
            int i82 = iCharAt11 & Barcode.FORMAT_PDF417;
            if (i80 >= 51) {
                int i83 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i84 = iCharAt12 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i85 = i83;
                    int i86 = 13;
                    while (true) {
                        i31 = i85 + 1;
                        cCharAt10 = strZzd.charAt(i85);
                        i32 = i84;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i84 = i32 | ((cCharAt10 & 8191) << i86);
                        i86 += 13;
                        i85 = i31;
                    }
                    iCharAt12 = i32 | (cCharAt10 << i86);
                    i29 = i31;
                } else {
                    i29 = i83;
                }
                int i87 = iCharAt12;
                int i88 = i80 - 51;
                int i89 = i29;
                if (i88 == 9 || i88 == 17) {
                    objArr2[k.a(i70, 3, 1)] = objArrZze[i7];
                    i30 = i82;
                    i7++;
                } else if (i88 != 12) {
                    i30 = i82;
                } else if (zzapwVar.zzc() == 1 || i82 != 0) {
                    objArr2[k.a(i70, 3, 1)] = objArrZze[i7];
                    i7++;
                    i30 = i82;
                } else {
                    i30 = 0;
                }
                int i90 = i87 + i87;
                Object obj = objArrZze[i90];
                int i91 = i30;
                if (obj instanceof Field) {
                    fieldZzv2 = (Field) obj;
                } else {
                    fieldZzv2 = zzv(cls2, (String) obj);
                    objArrZze[i90] = fieldZzv2;
                }
                Object[] objArr3 = objArr2;
                int i92 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzv2);
                int i93 = i90 + 1;
                Object obj2 = objArrZze[i93];
                if (obj2 instanceof Field) {
                    fieldZzv3 = (Field) obj2;
                } else {
                    fieldZzv3 = zzv(cls2, (String) obj2);
                    objArrZze[i93] = fieldZzv3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzv3);
                i8 = i8;
                i24 = i92;
                i70 = i70;
                c2 = 55296;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i23 = iObjectFieldOffset3;
                i82 = i91;
                i19 = iCharAt10;
                i37 = i89;
                objArr = objArr3;
                i22 = 0;
            } else {
                Object[] objArr4 = objArr2;
                int i94 = i7 + 1;
                objArr = objArr4;
                Field fieldZzv4 = zzv(cls2, (String) objArrZze[i7]);
                i19 = iCharAt10;
                if (i80 == 9 || i80 == 17) {
                    i8 = i8;
                    objArr[k.a(i70, 3, 1)] = fieldZzv4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i28 = i7 + 2;
                            i26 = 3;
                            i27 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i8 = i8;
                            if (zzapwVar.zzc() == 1 || i82 != 0) {
                                i28 = i7 + 2;
                                objArr[k.a(i70, 3, 1)] = objArrZze[i94];
                                i94 = i28;
                            } else {
                                i70 = i70;
                                i82 = 0;
                            }
                        } else if (i80 == 50) {
                            int i95 = i7 + 2;
                            i68++;
                            iArr[i68] = i70;
                            int i96 = i70 / 3;
                            int i97 = i96 + i96;
                            objArr[i97] = objArrZze[i94];
                            if (i82 != 0) {
                                i94 = i7 + 3;
                                objArr[i97 + 1] = objArrZze[i95];
                            } else {
                                i94 = i95;
                                i82 = 0;
                            }
                            i8 = i8;
                        } else {
                            i8 = i8;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                            c2 = 55296;
                            i20 = i18;
                            i21 = 0;
                        } else {
                            int i98 = i18 + 1;
                            int iCharAt13 = strZzd.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i99 = iCharAt13 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                                int i100 = 13;
                                while (true) {
                                    i25 = i98 + 1;
                                    cCharAt9 = strZzd.charAt(i98);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt9 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i25;
                                }
                                iCharAt13 = i99 | (cCharAt9 << i100);
                            } else {
                                i25 = i98;
                            }
                            int i101 = (iCharAt13 / 32) + i8 + i8;
                            Object obj3 = objArrZze[i101];
                            if (obj3 instanceof Field) {
                                fieldZzv = (Field) obj3;
                            } else {
                                fieldZzv = zzv(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzv;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv);
                            i20 = i25;
                            c2 = 55296;
                        }
                        if (i80 >= 18 || i80 > 49) {
                            i22 = i21;
                            i23 = iObjectFieldOffset;
                            int i102 = i20;
                            i24 = i94;
                            i37 = i102;
                        } else {
                            int i103 = i69 + 1;
                            iArr[i69] = iObjectFieldOffset;
                            i22 = i21;
                            i23 = iObjectFieldOffset;
                            int i104 = i20;
                            i24 = i94;
                            i37 = i104;
                            i69 = i103;
                        }
                    } else {
                        i26 = 3;
                        i27 = 1;
                        i28 = i7 + 2;
                    }
                    objArr[k.a(i70, i26, i27)] = objArrZze[i94];
                    i94 = i28;
                }
                i70 = i70;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    c2 = 55296;
                    i20 = i18;
                    i21 = 0;
                } else {
                    c2 = 55296;
                    i20 = i18;
                    i21 = 0;
                }
                if (i80 >= 18) {
                    i22 = i21;
                    i23 = iObjectFieldOffset;
                    int i105 = i20;
                    i24 = i94;
                    i37 = i105;
                } else {
                    i22 = i21;
                    i23 = iObjectFieldOffset;
                    int i106 = i20;
                    i24 = i94;
                    i37 = i106;
                }
            }
            int i107 = i70 + 1;
            iArr3[i70] = i19;
            int i108 = i70 + 2;
            iArr3[i107] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i82 != 0 ? Integer.MIN_VALUE : 0) | (i80 << 20) | i23;
            iArr3[i108] = (i22 << 20) | iObjectFieldOffset2;
            i70 += 3;
            i7 = i24;
            length = i81;
            c3 = c2;
            zzapwVar2 = zzapwVar;
            i8 = i8;
            objArr2 = objArr;
        }
        return new zzapq(iArr3, objArr2, i3, i5, zzapwVar2.zza(), false, iArr, i6, i66, zzapsVar, zzapaVar, zzaqiVar, zzaocVar, zzapiVar);
    }

    private static int zzk(Object obj, long j2) {
        return ((Integer) zzaqp.zzf(obj, j2)).intValue();
    }

    private final int zzl(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzm(int i2, int i3) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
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

    private static int zzn(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzo(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzp(Object obj, long j2) {
        return ((Long) zzaqp.zzf(obj, j2)).longValue();
    }

    private final zzaor zzq(int i2) {
        int i3 = i2 / 3;
        return (zzaor) this.zzd[i3 + i3 + 1];
    }

    private final zzapx zzr(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzapx zzapxVar = (zzapx) objArr[i4];
        if (zzapxVar != null) {
            return zzapxVar;
        }
        zzapx zzapxVarZzb = zzapu.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zzapxVarZzb;
        return zzapxVarZzb;
    }

    private final Object zzs(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private final Object zzt(Object obj, int i2) {
        zzapx zzapxVarZzr = zzr(i2);
        int iZzo = zzo(i2) & 1048575;
        if (!zzE(obj, i2)) {
            return zzapxVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzapxVarZzr.zzd();
        if (object != null) {
            zzapxVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i2, int i3) {
        zzapx zzapxVarZzr = zzr(i3);
        if (!zzI(obj, i2, i3)) {
            return zzapxVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i3) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzapxVarZzr.zzd();
        if (object != null) {
            zzapxVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbW = w.w("Field ", str, " for ", name, " not found. Known fields are ");
            sbW.append(string);
            throw new RuntimeException(sbW.toString(), e2);
        }
    }

    private static void zzw(Object obj) {
        if (zzH(obj)) {
            return;
        }
        c.t("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzx(Object obj, Object obj2, int i2) {
        if (zzE(obj2, i2)) {
            int iZzo = zzo(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzo;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(androidx.activity.a.i(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzapx zzapxVarZzr = zzr(i2);
            if (!zzE(obj, i2)) {
                if (zzH(object)) {
                    Object objZzd = zzapxVarZzr.zzd();
                    zzapxVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j2, objZzd);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzz(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzH(object2)) {
                Object objZzd2 = zzapxVarZzr.zzd();
                zzapxVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j2, objZzd2);
                object2 = objZzd2;
            }
            zzapxVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzI(obj2, i3, i2)) {
            int iZzo = zzo(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzo;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(androidx.activity.a.i(iArr[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzapx zzapxVarZzr = zzr(i2);
            if (!zzI(obj, i3, i2)) {
                if (zzH(object)) {
                    Object objZzd = zzapxVarZzr.zzd();
                    zzapxVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j2, objZzd);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzA(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzH(object2)) {
                Object objZzd2 = zzapxVarZzr.zzd();
                zzapxVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j2, objZzd2);
                object2 = objZzd2;
            }
            zzapxVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i2) {
        int iZzl = zzl(i2);
        long j2 = 1048575 & iZzl;
        if (j2 == 1048575) {
            return;
        }
        zzaqp.zzn(obj, j2, (1 << (iZzl >>> 20)) | zzaqp.zzc(obj, j2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final int zza(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzc;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i5 >= iArr.length) {
                int iHashCode = ((zzaoo) obj).zzc.hashCode() + (i6 * 53);
                return this.zzh ? (iHashCode * 53) + ((zzaol) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzo = zzo(i5);
            int i7 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i8 = iArr[i5];
            long j2 = i7;
            int iHashCode2 = 37;
            switch (iZzn) {
                case 0:
                    i2 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzaqp.zza(obj, j2));
                    byte[] bArr = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 1:
                    i3 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzaqp.zzb(obj, j2));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzaqp.zzd(obj, j2);
                    byte[] bArr2 = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 3:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzaqp.zzd(obj, j2);
                    byte[] bArr3 = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 4:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 5:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzaqp.zzd(obj, j2);
                    byte[] bArr4 = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 6:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 7:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzaot.zza(zzaqp.zzt(obj, j2));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i6 * 53;
                    iFloatToIntBits = ((String) zzaqp.zzf(obj, j2)).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objZzf = zzaqp.zzf(obj, j2);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case 10:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 14:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzaqp.zzd(obj, j2);
                    byte[] bArr5 = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 15:
                    i2 = i6 * 53;
                    iZzc = zzaqp.zzc(obj, j2);
                    i6 = i2 + iZzc;
                    break;
                case 16:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzaqp.zzd(obj, j2);
                    byte[] bArr6 = zzaot.zza;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzc;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objZzf2 = zzaqp.zzf(obj, j2);
                    if (objZzf2 != null) {
                        iHashCode2 = objZzf2.hashCode();
                    }
                    i6 = i4 + iHashCode2;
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
                    i3 = i6 * 53;
                    iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzaqp.zzf(obj, j2)).doubleValue());
                        byte[] bArr7 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 52:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzaqp.zzf(obj, j2)).floatValue());
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr8 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 54:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr9 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 55:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 56:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr10 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 57:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 58:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzaot.zza(((Boolean) zzaqp.zzf(obj, j2)).booleanValue());
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = ((String) zzaqp.zzf(obj, j2)).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 64:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 65:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr11 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 66:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzc = zzk(obj, j2);
                        i6 = i2 + iZzc;
                    }
                    break;
                case 67:
                    if (zzI(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr12 = zzaot.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzc;
                    }
                    break;
                case 68:
                    if (zzI(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzaqp.zzf(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 39621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzb(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.mlkit_genai_prompt.zzane r41) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_genai_prompt.zzapq.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_genai_prompt.zzane):int");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final Object zzd() {
        return ((zzaoo) this.zzg).zzl();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzaoo) {
                zzaoo zzaooVar = (zzaoo) obj;
                zzaooVar.zzu(Integer.MAX_VALUE);
                zzaooVar.zza = 0;
                zzaooVar.zzs();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzo = zzo(i2);
                int i3 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j2 = i3;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 17:
                                if (zzE(obj, i2)) {
                                    zzr(i2).zze(zzb.getObject(obj, j2));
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
                                ((zzaos) zzaqp.zzf(obj, j2)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzaph) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (zzI(obj, iArr[i2], i2)) {
                        zzr(i2).zze(zzb.getObject(obj, j2));
                    }
                } else if (zzE(obj, i2)) {
                    zzr(i2).zze(zzb.getObject(obj, j2));
                }
            }
            this.zzl.zza(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                zzapy.zzd(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzapy.zzc(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzo = zzo(i2);
            int i3 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iZzn) {
                case 0:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzl(obj, j2, zzaqp.zza(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 1:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzm(obj, j2, zzaqp.zzb(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 2:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzo(obj, j2, zzaqp.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 3:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzo(obj, j2, zzaqp.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 4:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 5:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzo(obj, j2, zzaqp.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 6:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 7:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzk(obj, j2, zzaqp.zzt(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 8:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzp(obj, j2, zzaqp.zzf(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 9:
                    zzx(obj, obj2, i2);
                    break;
                case 10:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzp(obj, j2, zzaqp.zzf(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 11:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 12:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 13:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 14:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzo(obj, j2, zzaqp.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 15:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzn(obj, j2, zzaqp.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 16:
                    if (zzE(obj2, i2)) {
                        zzaqp.zzo(obj, j2, zzaqp.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 17:
                    zzx(obj, obj2, i2);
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
                    zzaos zzaosVarZzd = (zzaos) zzaqp.zzf(obj, j2);
                    zzaos zzaosVar = (zzaos) zzaqp.zzf(obj2, j2);
                    int size = zzaosVarZzd.size();
                    int size2 = zzaosVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzaosVarZzd.zzc()) {
                            zzaosVarZzd = zzaosVarZzd.zzd(size2 + size);
                        }
                        zzaosVarZzd.addAll(zzaosVar);
                    }
                    if (size > 0) {
                        zzaosVar = zzaosVarZzd;
                    }
                    zzaqp.zzp(obj, j2, zzaosVar);
                    break;
                case 50:
                    int i5 = zzapy.zza;
                    zzaqp.zzp(obj, j2, zzapi.zza(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2)));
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
                    if (zzI(obj2, i4, i2)) {
                        zzaqp.zzp(obj, j2, zzaqp.zzf(obj2, j2));
                        zzA(obj, i4, i2);
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    zzy(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzI(obj2, i4, i2)) {
                        zzaqp.zzp(obj, j2, zzaqp.zzf(obj2, j2));
                        zzA(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzy(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zzg(Object obj, byte[] bArr, int i2, int i3, zzane zzaneVar) throws IOException {
        zzb(obj, bArr, i2, i3, 0, zzaneVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZze;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzo = zzo(i2);
            long j2 = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i2) || Double.doubleToLongBits(zzaqp.zza(obj, j2)) != Double.doubleToLongBits(zzaqp.zza(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i2) || Float.floatToIntBits(zzaqp.zzb(obj, j2)) != Float.floatToIntBits(zzaqp.zzb(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzd(obj, j2) != zzaqp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzd(obj, j2) != zzaqp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzd(obj, j2) != zzaqp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzt(obj, j2) != zzaqp.zzt(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i2) || !zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i2) || !zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i2) || !zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzd(obj, j2) != zzaqp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzc(obj, j2) != zzaqp.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i2) || zzaqp.zzd(obj, j2) != zzaqp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i2) || !zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZze = zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2));
                    break;
                case 50:
                    zZze = zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2));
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
                    long jZzl = zzl(i2) & 1048575;
                    if (zzaqp.zzc(obj, jZzl) != zzaqp.zzc(obj2, jZzl) || !zzapy.zze(zzaqp.zzf(obj, j2), zzaqp.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZze) {
                return false;
            }
        }
        if (!((zzaoo) obj).zzc.equals(((zzaoo) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzaol) obj).zzb.equals(((zzaol) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[LOOP:1: B:44:0x00a0->B:49:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final boolean zzi(Object obj) {
        int i2;
        int i3;
        List list;
        zzapx zzapxVarZzr;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iZzo = zzo(i8);
            int i10 = iArr2[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = zzb.getInt(obj, i11);
                }
                i3 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i13;
            }
            if ((268435456 & iZzo) != 0 && !zzF(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzF(obj, i8, i2, i3, i12) && !zzG(obj, iZzo, zzr(i8))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzaqp.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzapxVarZzr = zzr(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzapxVarZzr.zzi(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzI(obj, i9, i8) && !zzG(obj, iZzo, zzr(i8))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzaqp.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzapxVarZzr = zzr(i8);
                    while (i4 < list.size()) {
                        if (!zzapxVarZzr.zzi(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn == 50 && !((zzaph) zzaqp.zzf(obj, iZzo & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i7 = i2;
            i5 = i3;
        }
        return !this.zzh || ((zzaol) obj).zzb.zzd();
    }
}
