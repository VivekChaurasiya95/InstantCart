package com.google.android.gms.internal.auth;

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
import kotlinx.io.a;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i2, int i3, zzfx zzfxVar, int i4, boolean z, int[] iArr2, int i5, int i6, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzh = iArr2;
        this.zzi = i5;
        this.zzj = i6;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i2, int i3) {
        zzhj.zzn(obj, zzl(i3) & 1048575, i2);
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
            return ((1 << (iZzl >>> 20)) & zzhj.zzc(obj, j2)) != 0;
        }
        int iZzo = zzo(i2);
        long j3 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j3)) != 0;
            case 2:
                return zzhj.zzd(obj, j3) != 0;
            case 3:
                return zzhj.zzd(obj, j3) != 0;
            case 4:
                return zzhj.zzc(obj, j3) != 0;
            case 5:
                return zzhj.zzd(obj, j3) != 0;
            case 6:
                return zzhj.zzc(obj, j3) != 0;
            case 7:
                return zzhj.zzt(obj, j3);
            case 8:
                Object objZzf = zzhj.zzf(obj, j3);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzef) {
                    return !zzef.zzb.equals(objZzf);
                }
                a.w();
                return false;
            case 9:
                return zzhj.zzf(obj, j3) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j3));
            case 11:
                return zzhj.zzc(obj, j3) != 0;
            case 12:
                return zzhj.zzc(obj, j3) != 0;
            case 13:
                return zzhj.zzc(obj, j3) != 0;
            case 14:
                return zzhj.zzd(obj, j3) != 0;
            case 15:
                return zzhj.zzc(obj, j3) != 0;
            case 16:
                return zzhj.zzd(obj, j3) != 0;
            case 17:
                return zzhj.zzf(obj, j3) != null;
            default:
                a.w();
                return false;
        }
    }

    private final boolean zzF(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzE(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean zzG(Object obj, int i2, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i2 & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i2, int i3) {
        return zzhj.zzc(obj, (long) (zzl(i3) & 1048575)) == i2;
    }

    public static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzhaVarZzd = zzha.zzd();
        zzevVar.zzc = zzhaVarZzd;
        return zzhaVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0351  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ab  */
    public static zzga zzj(Class cls, zzfu zzfuVar, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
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
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        Field fieldZzv;
        char cCharAt9;
        int i23;
        Field fieldZzv2;
        Field fieldZzv3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        if (!(zzfuVar instanceof zzgh)) {
            throw null;
        }
        zzgh zzghVar = (zzgh) zzfuVar;
        String strZzd = zzghVar.zzd();
        int length = strZzd.length();
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i2 = i28 + 1;
                if (strZzd.charAt(i28) < 55296) {
                    break;
                }
                i28 = i2;
            }
        } else {
            i2 = 1;
        }
        int i29 = i2 + 1;
        int iCharAt2 = strZzd.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i30 = iCharAt2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strZzd.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt2 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt2 == 0) {
            i5 = 0;
            iCharAt = 0;
            i4 = 0;
            i6 = 0;
            i3 = 0;
            i7 = 0;
            iArr = zza;
            i8 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt3 = strZzd.charAt(i29);
            if (iCharAt3 >= 55296) {
                int i33 = iCharAt3 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i34 = 13;
                while (true) {
                    i16 = i32 + 1;
                    cCharAt8 = strZzd.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i16;
                }
                iCharAt3 = i33 | (cCharAt8 << i34);
                i32 = i16;
            }
            int i35 = i32 + 1;
            int iCharAt4 = strZzd.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt7 = strZzd.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt4 = i36 | (cCharAt7 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt5 = strZzd.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt6 = strZzd.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt5 = i39 | (cCharAt6 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt6 = strZzd.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt5 = strZzd.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt6 = i42 | (cCharAt5 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            iCharAt = strZzd.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt4 = strZzd.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            int iCharAt7 = strZzd.charAt(i44);
            if (iCharAt7 >= 55296) {
                int i48 = iCharAt7 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt3 = strZzd.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt7 = i48 | (cCharAt3 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt8 = strZzd.charAt(i47);
            if (iCharAt8 >= 55296) {
                int i51 = iCharAt8 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt2 = strZzd.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt8 = i51 | (cCharAt2 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strZzd.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt9 = i54 | (cCharAt << i55);
                i53 = i9;
            }
            i3 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i56 = iCharAt7;
            i4 = iCharAt5;
            i5 = i56;
            iArr = iArr2;
            i6 = iCharAt6;
            i7 = iCharAt9;
            i8 = iCharAt3;
            i29 = i53;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzghVar.zze();
        Class<?> cls2 = zzghVar.zza().getClass();
        int i57 = i7 + i5;
        int i58 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i58];
        int i59 = i7;
        int i60 = i57;
        int i61 = 0;
        int i62 = 0;
        while (i29 < length) {
            int i63 = i29 + 1;
            int iCharAt10 = strZzd.charAt(i29);
            if (iCharAt10 >= c2) {
                int i64 = iCharAt10 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i26 = i65 + 1;
                    cCharAt12 = strZzd.charAt(i65);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i26;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i17 = i26;
            } else {
                i17 = i63;
            }
            int i67 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c2) {
                int i68 = iCharAt11 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i25 = i69 + 1;
                    cCharAt11 = strZzd.charAt(i69);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i25;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i18 = i25;
            } else {
                i18 = i67;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i62] = i61;
                i62++;
            }
            int i71 = iCharAt11 & 255;
            zzgh zzghVar2 = zzghVar;
            if (i71 >= 51) {
                int i72 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i73 = iCharAt12 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i24 = i74 + 1;
                        cCharAt10 = strZzd.charAt(i74);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i73 |= (cCharAt10 & 8191) << i75;
                        i75 += 13;
                        i74 = i24;
                        c3 = 55296;
                    }
                    iCharAt12 = i73 | (cCharAt10 << i75);
                    i23 = i24;
                } else {
                    i23 = i72;
                }
                i21 = i23;
                int i76 = i71 - 51;
                i19 = length;
                if (i76 == 9 || i76 == 17) {
                    objArr[k.a(i61, 3, 1)] = objArrZze[i3];
                    i3++;
                } else if (i76 == 12 && (zzghVar2.zzc() == 1 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0)) {
                    objArr[k.a(i61, 3, 1)] = objArrZze[i3];
                    i3++;
                }
                int i77 = iCharAt12 + iCharAt12;
                Object obj = objArrZze[i77];
                if (obj instanceof Field) {
                    fieldZzv2 = (Field) obj;
                } else {
                    fieldZzv2 = zzv(cls2, (String) obj);
                    objArrZze[i77] = fieldZzv2;
                }
                int i78 = i8;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzv2);
                int i79 = i77 + 1;
                Object obj2 = objArrZze[i79];
                if (obj2 instanceof Field) {
                    fieldZzv3 = (Field) obj2;
                } else {
                    fieldZzv3 = zzv(cls2, (String) obj2);
                    objArrZze[i79] = fieldZzv3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv3);
                iObjectFieldOffset = iObjectFieldOffset3;
                i22 = 0;
                i20 = i78;
            } else {
                i19 = length;
                i20 = i8;
                int i80 = i3 + 1;
                Field fieldZzv4 = zzv(cls2, (String) objArrZze[i3]);
                if (i71 == 9 || i71 == 17) {
                    i20 = i20;
                    objArr[k.a(i61, 3, 1)] = fieldZzv4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i20 = i20;
                        i3 += 2;
                        objArr[k.a(i61, 3, 1)] = objArrZze[i80];
                    } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                        i20 = i20;
                        if (zzghVar2.zzc() == 1 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                            i3 += 2;
                            objArr[k.a(i61, 3, 1)] = objArrZze[i80];
                        }
                    } else {
                        if (i71 == 50) {
                            int i81 = i59 + 1;
                            iArr[i59] = i61;
                            int i82 = i61 / 3;
                            int i83 = i3 + 2;
                            int i84 = i82 + i82;
                            objArr[i84] = objArrZze[i80];
                            i59 = i81;
                            if ((iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                objArr[i84 + 1] = objArrZze[i83];
                                i3 += 3;
                            } else {
                                i3 = i83;
                            }
                        } else {
                            i20 = i20;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i71 > 17) {
                            strZzd = strZzd;
                            i21 = i18;
                            i22 = 0;
                        } else {
                            int i85 = i18 + 1;
                            String str = strZzd;
                            int iCharAt13 = str.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                                int i87 = 13;
                                while (true) {
                                    i21 = i85 + 1;
                                    cCharAt9 = str.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i21;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i21 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + i20 + i20;
                            Object obj3 = objArrZze[i88];
                            if (obj3 instanceof Field) {
                                fieldZzv = (Field) obj3;
                            } else {
                                fieldZzv = zzv(cls2, (String) obj3);
                                objArrZze[i88] = fieldZzv;
                            }
                            i22 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv);
                            strZzd = str;
                        }
                        if (i71 >= 18 && i71 <= 49) {
                            iArr[i60] = iObjectFieldOffset;
                            i60++;
                        }
                    }
                    strZzd = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        strZzd = strZzd;
                        i21 = i18;
                        i22 = 0;
                    } else {
                        strZzd = strZzd;
                        i21 = i18;
                        i22 = 0;
                    }
                    if (i71 >= 18) {
                        iArr[i60] = iObjectFieldOffset;
                        i60++;
                    }
                }
                strZzd = strZzd;
                i3 = i80;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    strZzd = strZzd;
                    i21 = i18;
                    i22 = 0;
                } else {
                    strZzd = strZzd;
                    i21 = i18;
                    i22 = 0;
                }
                if (i71 >= 18) {
                    iArr[i60] = iObjectFieldOffset;
                    i60++;
                }
            }
            int i89 = i61 + 1;
            iArr3[i61] = iCharAt10;
            int i90 = i61 + 2;
            iArr3[i89] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & Barcode.FORMAT_PDF417) != 0 ? Integer.MIN_VALUE : 0) | (i71 << 20) | iObjectFieldOffset;
            i61 += 3;
            iArr3[i90] = (i22 << 20) | iObjectFieldOffset2;
            zzghVar = zzghVar2;
            i29 = i21;
            i8 = i20;
            length = i19;
            c2 = 55296;
        }
        zzgh zzghVar3 = zzghVar;
        return new zzga(iArr3, objArr, i4, i6, zzghVar3.zza(), zzghVar3.zzc(), false, iArr, i7, i57, zzgcVar, zzflVar, zzgzVar, zzemVar, zzfsVar);
    }

    private static int zzk(Object obj, long j2) {
        return ((Integer) zzhj.zzf(obj, j2)).intValue();
    }

    private final int zzl(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzm(int i2, int i3) {
        int length = (this.zzc.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.zzc[i5];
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
        return ((Long) zzhj.zzf(obj, j2)).longValue();
    }

    private final zzey zzq(int i2) {
        int i3 = i2 / 3;
        return (zzey) this.zzd[i3 + i3 + 1];
    }

    private final zzgi zzr(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzgi zzgiVar = (zzgi) this.zzd[i4];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzgiVarZzb = zzgf.zza().zzb((Class) this.zzd[i4 + 1]);
        this.zzd[i4] = zzgiVarZzb;
        return zzgiVarZzb;
    }

    private final Object zzs(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private final Object zzt(Object obj, int i2) {
        zzgi zzgiVarZzr = zzr(i2);
        int iZzo = zzo(i2) & 1048575;
        if (!zzE(obj, i2)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i2, int i3) {
        zzgi zzgiVarZzr = zzr(i3);
        if (!zzI(obj, i2, i3)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i3) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(sbW.toString());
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
            zzgi zzgiVarZzr = zzr(i2);
            if (!zzE(obj, i2)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j2, objZzd);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzz(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j2, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i2) {
        int i3 = this.zzc[i2];
        if (zzI(obj2, i3, i2)) {
            int iZzo = zzo(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzo;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(androidx.activity.a.i(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzgi zzgiVarZzr = zzr(i2);
            if (!zzI(obj, i3, i2)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j2, objZzd);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzA(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j2, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i2) {
        int iZzl = zzl(i2);
        long j2 = 1048575 & iZzl;
        if (j2 == 1048575) {
            return;
        }
        zzhj.zzn(obj, j2, (1 << (iZzl >>> 20)) | zzhj.zzc(obj, j2));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzc;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzo = zzo(i5);
            int i6 = this.zzc[i5];
            long j2 = 1048575 & iZzo;
            int iHashCode = 37;
            switch (zzn(iZzo)) {
                case 0:
                    i2 = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j2));
                    byte[] bArr = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j2));
                    i4 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i4 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j2);
                    byte[] bArr2 = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 3:
                    i2 = i4 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j2);
                    byte[] bArr3 = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 4:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 5:
                    i2 = i4 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j2);
                    byte[] bArr4 = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 6:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iFloatToIntBits = zzfa.zza(zzhj.zzt(obj, j2));
                    i4 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iFloatToIntBits = ((String) zzhj.zzf(obj, j2)).hashCode();
                    i4 = iFloatToIntBits + i3;
                    break;
                case 9:
                    Object objZzf = zzhj.zzf(obj, j2);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                    i4 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 14:
                    i2 = i4 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j2);
                    byte[] bArr5 = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 15:
                    i2 = i4 * 53;
                    iZzc = zzhj.zzc(obj, j2);
                    i4 = i2 + iZzc;
                    break;
                case 16:
                    i2 = i4 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j2);
                    byte[] bArr6 = zzfa.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i2 + iZzc;
                    break;
                case 17:
                    Object objZzf2 = zzhj.zzf(obj, j2);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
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
                    i3 = i4 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                    i4 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                    i4 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j2)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 52:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j2)).floatValue());
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr8 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 54:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr9 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 55:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case 56:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr10 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 57:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case 58:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j2)).booleanValue());
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = ((String) zzhj.zzf(obj, j2)).hashCode();
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case 64:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case 65:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr11 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 66:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzk(obj, j2);
                        i4 = i2 + iZzc;
                    }
                    break;
                case 67:
                    if (zzI(obj, i6, i5)) {
                        i2 = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j2);
                        byte[] bArr12 = zzfa.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i2 + iZzc;
                    }
                    break;
                case 68:
                    if (zzI(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j2).hashCode();
                        i4 = iFloatToIntBits + i3;
                    }
                    break;
            }
        }
        return this.zzl.zzb(obj).hashCode() + (i4 * 53);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzb(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.auth.zzdt r43) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.zzdt):int");
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(Integer.MAX_VALUE);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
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
                                this.zzk.zza(obj, j2);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (zzI(obj, this.zzc[i2], i2)) {
                        zzr(i2).zze(zzb.getObject(obj, j2));
                    }
                } else if (zzE(obj, i2)) {
                    zzr(i2).zze(zzb.getObject(obj, j2));
                }
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzo = zzo(i2);
            int i3 = this.zzc[i2];
            long j2 = 1048575 & iZzo;
            switch (zzn(iZzo)) {
                case 0:
                    if (zzE(obj2, i2)) {
                        zzhj.zzl(obj, j2, zzhj.zza(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 1:
                    if (zzE(obj2, i2)) {
                        zzhj.zzm(obj, j2, zzhj.zzb(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 2:
                    if (zzE(obj2, i2)) {
                        zzhj.zzo(obj, j2, zzhj.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 3:
                    if (zzE(obj2, i2)) {
                        zzhj.zzo(obj, j2, zzhj.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 4:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 5:
                    if (zzE(obj2, i2)) {
                        zzhj.zzo(obj, j2, zzhj.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 6:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 7:
                    if (zzE(obj2, i2)) {
                        zzhj.zzk(obj, j2, zzhj.zzt(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 8:
                    if (zzE(obj2, i2)) {
                        zzhj.zzp(obj, j2, zzhj.zzf(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 9:
                    zzx(obj, obj2, i2);
                    break;
                case 10:
                    if (zzE(obj2, i2)) {
                        zzhj.zzp(obj, j2, zzhj.zzf(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 11:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 12:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 13:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 14:
                    if (zzE(obj2, i2)) {
                        zzhj.zzo(obj, j2, zzhj.zzd(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 15:
                    if (zzE(obj2, i2)) {
                        zzhj.zzn(obj, j2, zzhj.zzc(obj2, j2));
                        zzz(obj, i2);
                    }
                    break;
                case 16:
                    if (zzE(obj2, i2)) {
                        zzhj.zzo(obj, j2, zzhj.zzd(obj2, j2));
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
                    this.zzk.zzb(obj, obj2, j2);
                    break;
                case 50:
                    int i4 = zzgk.zza;
                    zzhj.zzp(obj, j2, zzfs.zza(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2)));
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
                    if (zzI(obj2, i3, i2)) {
                        zzhj.zzp(obj, j2, zzhj.zzf(obj2, j2));
                        zzA(obj, i3, i2);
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
                    if (zzI(obj2, i3, i2)) {
                        zzhj.zzp(obj, j2, zzhj.zzf(obj2, j2));
                        zzA(obj, i3, i2);
                    }
                    break;
                case 68:
                    zzy(obj, obj2, i2);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i2, int i3, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i2, i3, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzf;
        int length = this.zzc.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iZzo = zzo(i2);
            long j2 = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i2) || Double.doubleToLongBits(zzhj.zza(obj, j2)) != Double.doubleToLongBits(zzhj.zza(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i2) || Float.floatToIntBits(zzhj.zzb(obj, j2)) != Float.floatToIntBits(zzhj.zzb(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i2) || zzhj.zzd(obj, j2) != zzhj.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i2) || zzhj.zzd(obj, j2) != zzhj.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i2) || zzhj.zzd(obj, j2) != zzhj.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i2) || zzhj.zzt(obj, j2) != zzhj.zzt(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i2) || !zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i2) || !zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i2) || !zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i2) || zzhj.zzd(obj, j2) != zzhj.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i2) || zzhj.zzc(obj, j2) != zzhj.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i2) || zzhj.zzd(obj, j2) != zzhj.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i2) || !zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2))) {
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
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2));
                    break;
                case 50:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2));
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
                    if (zzhj.zzc(obj, jZzl) != zzhj.zzc(obj2, jZzl) || !zzgk.zzf(zzhj.zzf(obj, j2), zzhj.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i2;
        int i3;
        List list;
        zzgi zzgiVarZzr;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i5 < this.zzi) {
            int i8 = this.zzh[i5];
            int i9 = this.zzc[i8];
            int iZzo = this.zzo(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i6 = zzb.getInt(obj, i11);
                }
                i3 = i6;
                i2 = i11;
            } else {
                i2 = i7;
                i3 = i6;
            }
            zzga<T> zzgaVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzo) != 0 && !zzgaVar.zzF(obj2, i8, i2, i3, i12)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzgaVar.zzF(obj2, i8, i2, i3, i12) && !zzG(obj2, iZzo, zzgaVar.zzr(i8))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzhj.zzf(obj2, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgiVarZzr = zzgaVar.zzr(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzgiVarZzr.zzi(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzgaVar.zzI(obj2, i9, i8) && !zzG(obj2, iZzo, zzgaVar.zzr(i8))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzhj.zzf(obj2, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzgiVarZzr = zzgaVar.zzr(i8);
                    while (i4 < list.size()) {
                        if (!zzgiVarZzr.zzi(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn == 50 && !((zzfr) zzhj.zzf(obj2, iZzo & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            this = zzgaVar;
            obj = obj2;
            i7 = i2;
            i6 = i3;
        }
        return true;
    }
}
