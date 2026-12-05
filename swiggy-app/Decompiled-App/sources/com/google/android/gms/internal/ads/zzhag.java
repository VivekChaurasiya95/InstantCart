package com.google.android.gms.internal.ads;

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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzhag<T> implements zzhaw<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhbp.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhad zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhbi zzm;
    private final zzgyd zzn;

    private zzhag(int[] iArr, Object[] objArr, int i2, int i3, zzhad zzhadVar, boolean z, int[] iArr2, int i4, int i5, zzhaj zzhajVar, zzgzq zzgzqVar, zzhbi zzhbiVar, zzgyd zzgydVar, zzgzy zzgzyVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzhadVar instanceof zzgys;
        boolean z2 = false;
        if (zzgydVar != null && (zzhadVar instanceof zzgyo)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzm = zzhbiVar;
        this.zzn = zzgydVar;
        this.zzg = zzhadVar;
    }

    private final Object zzA(Object obj, int i2) {
        zzhaw zzhawVarZzx = zzx(i2);
        int iZzu = zzu(i2) & 1048575;
        if (!zzN(obj, i2)) {
            return zzhawVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhawVarZzx.zze();
        if (object != null) {
            zzhawVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i2, int i3) {
        zzhaw zzhawVarZzx = zzx(i3);
        if (!zzR(obj, i2, i3)) {
            return zzhawVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i3) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhawVarZzx.zze();
        if (object != null) {
            zzhawVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (zzQ(obj)) {
            return;
        }
        c.t("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzE(Object obj, Object obj2, int i2) {
        if (zzN(obj2, i2)) {
            int iZzu = zzu(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzu;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(androidx.activity.a.i(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzhaw zzhawVarZzx = zzx(i2);
            if (!zzN(obj, i2)) {
                if (zzQ(object)) {
                    Object objZze = zzhawVarZzx.zze();
                    zzhawVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzH(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object objZze2 = zzhawVarZzx.zze();
                zzhawVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzhawVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i2) {
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        if (zzR(obj2, i3, i2)) {
            int iZzu = zzu(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzu;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(androidx.activity.a.i(iArr[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzhaw zzhawVarZzx = zzx(i2);
            if (!zzR(obj, i3, i2)) {
                if (zzQ(object)) {
                    Object objZze = zzhawVarZzx.zze();
                    zzhawVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzI(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object objZze2 = zzhawVarZzx.zze();
                zzhawVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzhawVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i2, zzhaq zzhaqVar) throws IOException {
        long j2 = i2 & 1048575;
        if (zzM(i2)) {
            zzhbp.zzv(obj, j2, zzhaqVar.zzs());
        } else if (this.zzi) {
            zzhbp.zzv(obj, j2, zzhaqVar.zzr());
        } else {
            zzhbp.zzv(obj, j2, zzhaqVar.zzp());
        }
    }

    private final void zzH(Object obj, int i2) {
        int iZzr = zzr(i2);
        long j2 = 1048575 & iZzr;
        if (j2 == 1048575) {
            return;
        }
        zzhbp.zzt(obj, j2, (1 << (iZzr >>> 20)) | zzhbp.zzd(obj, j2));
    }

    private final void zzI(Object obj, int i2, int i3) {
        zzhbp.zzt(obj, zzr(i3) & 1048575, i2);
    }

    private final void zzJ(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzH(obj, i2);
    }

    private final void zzK(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzu(i3) & 1048575, obj2);
        zzI(obj, i2, i3);
    }

    private final boolean zzL(Object obj, Object obj2, int i2) {
        return zzN(obj, i2) == zzN(obj2, i2);
    }

    private static boolean zzM(int i2) {
        return (i2 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i2) {
        int iZzr = zzr(i2);
        long j2 = iZzr & 1048575;
        if (j2 != 1048575) {
            return ((1 << (iZzr >>> 20)) & zzhbp.zzd(obj, j2)) != 0;
        }
        int iZzu = zzu(i2);
        long j3 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzhbp.zzb(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhbp.zzc(obj, j3)) != 0;
            case 2:
                return zzhbp.zzf(obj, j3) != 0;
            case 3:
                return zzhbp.zzf(obj, j3) != 0;
            case 4:
                return zzhbp.zzd(obj, j3) != 0;
            case 5:
                return zzhbp.zzf(obj, j3) != 0;
            case 6:
                return zzhbp.zzd(obj, j3) != 0;
            case 7:
                return zzhbp.zzz(obj, j3);
            case 8:
                Object objZzh = zzhbp.zzh(obj, j3);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzgxk) {
                    return !zzgxk.zzb.equals(objZzh);
                }
                kotlinx.io.a.w();
                return false;
            case 9:
                return zzhbp.zzh(obj, j3) != null;
            case 10:
                return !zzgxk.zzb.equals(zzhbp.zzh(obj, j3));
            case 11:
                return zzhbp.zzd(obj, j3) != 0;
            case 12:
                return zzhbp.zzd(obj, j3) != 0;
            case 13:
                return zzhbp.zzd(obj, j3) != 0;
            case 14:
                return zzhbp.zzf(obj, j3) != 0;
            case 15:
                return zzhbp.zzd(obj, j3) != 0;
            case 16:
                return zzhbp.zzf(obj, j3) != 0;
            case 17:
                return zzhbp.zzh(obj, j3) != null;
            default:
                kotlinx.io.a.w();
                return false;
        }
    }

    private final boolean zzO(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzN(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean zzP(Object obj, int i2, zzhaw zzhawVar) {
        return zzhawVar.zzl(zzhbp.zzh(obj, i2 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgys) {
            return ((zzgys) obj).zzcd();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i2, int i3) {
        return zzhbp.zzd(obj, (long) (zzr(i3) & 1048575)) == i2;
    }

    private static boolean zzS(Object obj, long j2) {
        return ((Boolean) zzhbp.zzh(obj, j2)).booleanValue();
    }

    private static final void zzT(int i2, Object obj, zzhbx zzhbxVar) throws IOException {
        if (obj instanceof String) {
            zzhbxVar.zzG(i2, (String) obj);
        } else {
            zzhbxVar.zzd(i2, (zzgxk) obj);
        }
    }

    public static zzhbj zzd(Object obj) {
        zzgys zzgysVar = (zzgys) obj;
        zzhbj zzhbjVar = zzgysVar.zzt;
        if (zzhbjVar != zzhbj.zzc()) {
            return zzhbjVar;
        }
        zzhbj zzhbjVarZzf = zzhbj.zzf();
        zzgysVar.zzt = zzhbjVarZzf;
        return zzhbjVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzhag zzm(Class cls, zzhaa zzhaaVar, zzhaj zzhajVar, zzgzq zzgzqVar, zzhbi zzhbiVar, zzgyd zzgydVar, zzgzy zzgzyVar) {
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
        zzhap zzhapVar;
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
        Field fieldZzC;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldZzC2;
        Field fieldZzC3;
        int i31;
        char cCharAt10;
        int i32;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzhaaVar instanceof zzhap)) {
            throw null;
        }
        zzhap zzhapVar2 = (zzhap) zzhaaVar;
        String strZzd = zzhapVar2.zzd();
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
        Object[] objArrZze = zzhapVar2.zze();
        Class<?> cls2 = zzhapVar2.zza().getClass();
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
                    zzhapVar = zzhapVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i33;
                    zzhapVar2 = zzhapVar;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i18 = i33;
            } else {
                zzhapVar = zzhapVar2;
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
                } else if (zzhapVar.zzc() == 1 || i82 != 0) {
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
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i90] = fieldZzC2;
                }
                Object[] objArr3 = objArr2;
                int i92 = i7;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                int i93 = i90 + 1;
                Object obj2 = objArrZze[i93];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i93] = fieldZzC3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC3);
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
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i7]);
                i19 = iCharAt10;
                if (i80 == 9 || i80 == 17) {
                    i8 = i8;
                    objArr[k.a(i70, 3, 1)] = fieldZzC4.getType();
                } else {
                    if (i80 != 27) {
                        if (i80 == 49) {
                            i28 = i7 + 2;
                            i26 = 3;
                            i27 = 1;
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            i8 = i8;
                            if (zzhapVar.zzc() == 1 || i82 != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzC;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
            zzhapVar2 = zzhapVar;
            i8 = i8;
            objArr2 = objArr;
        }
        return new zzhag(iArr3, objArr2, i3, i5, zzhapVar2.zza(), false, iArr, i6, i66, zzhajVar, zzgzqVar, zzhbiVar, zzgydVar, zzgzyVar);
    }

    private static double zzn(Object obj, long j2) {
        return ((Double) zzhbp.zzh(obj, j2)).doubleValue();
    }

    private static float zzo(Object obj, long j2) {
        return ((Float) zzhbp.zzh(obj, j2)).floatValue();
    }

    private static int zzp(Object obj, long j2) {
        return ((Integer) zzhbp.zzh(obj, j2)).intValue();
    }

    private final int zzq(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzs(i2, 0);
    }

    private final int zzr(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzs(int i2, int i3) {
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

    private static int zzt(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzu(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzv(Object obj, long j2) {
        return ((Long) zzhbp.zzh(obj, j2)).longValue();
    }

    private final zzgyy zzw(int i2) {
        int i3 = i2 / 3;
        return (zzgyy) this.zzd[i3 + i3 + 1];
    }

    private final zzhaw zzx(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzhaw zzhawVar = (zzhaw) objArr[i4];
        if (zzhawVar != null) {
            return zzhawVar;
        }
        zzhaw zzhawVarZzb = zzhan.zza().zzb((Class) objArr[i4 + 1]);
        objArr[i4] = zzhawVarZzb;
        return zzhawVarZzb;
    }

    private final Object zzy(Object obj, int i2, Object obj2, zzhbi zzhbiVar, Object obj3) {
        int i3 = this.zzc[i2];
        Object objZzh = zzhbp.zzh(obj, zzu(i2) & 1048575);
        if (objZzh == null || zzw(i2) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    /* JADX WARN: Code duplicated, block: B:139:0x038c  */
    /* JADX WARN: Code duplicated, block: B:196:0x04de  */
    @Override // com.google.android.gms.internal.ads.zzhaw
    public final int zza(Object obj) {
        int i2;
        int iZzD;
        int iZzE;
        int iZzD2;
        int iZzd;
        int iZzD3;
        int iZzh;
        int iZzy;
        int iZzD4;
        int size;
        int iZzl;
        int iZzD5;
        int iZzD6;
        int iZzD7;
        int iZze;
        int iZzD8;
        int iZzD9;
        int iZzy2;
        int iZzD10;
        int iZzE2;
        zzhag<T> zzhagVar = this;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iA = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzhagVar.zzc;
            if (i4 >= iArr.length) {
                int iZza = ((zzgys) obj).zzt.zza() + iA;
                if (!zzhagVar.zzh) {
                    return iZza;
                }
                zzhbe zzhbeVar = ((zzgyo) obj).zza.zza;
                int iZzc = zzhbeVar.zzc();
                int iZzc2 = 0;
                for (int i7 = 0; i7 < iZzc; i7++) {
                    Map.Entry entryZzg = zzhbeVar.zzg(i7);
                    iZzc2 += zzgyh.zzc((zzgyg) ((zzhba) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzhbeVar.zzd()) {
                    iZzc2 += zzgyh.zzc((zzgyg) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzu = zzhagVar.zzu(i4);
            int iZzt = zzt(iZzu);
            int i8 = iArr[i4];
            int i9 = iArr[i4 + 2];
            int i10 = i9 & i3;
            if (iZzt <= 17) {
                if (i10 != i6) {
                    i5 = i10 == i3 ? 0 : unsafe.getInt(obj, i10);
                    i6 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i2 = 0;
            }
            int i11 = iZzu & i3;
            if (iZzt >= zzgyi.zzJ.zza()) {
                zzgyi.zzW.zza();
            }
            long j2 = i11;
            switch (iZzt) {
                case 0:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        long j3 = unsafe.getLong(obj, j2);
                        iZzD = zzgxx.zzD(i8 << 3);
                        iZzE = zzgxx.zzE(j3);
                        iA += iZzE + iZzD;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        long j4 = unsafe.getLong(obj, j2);
                        iZzD = zzgxx.zzD(i8 << 3);
                        iZzE = zzgxx.zzE(j4);
                        iA += iZzE + iZzD;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        long j5 = unsafe.getInt(obj, j2);
                        iZzD = zzgxx.zzD(i8 << 3);
                        iZzE = zzgxx.zzE(j5);
                        iA += iZzE + iZzD;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 1, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof zzgxk) {
                            iZzD2 = zzgxx.zzD(i12);
                            iZzd = ((zzgxk) object).zzd();
                            iZzD3 = zzgxx.zzD(iZzd);
                            iA += iZzD3 + iZzd + iZzD2;
                        } else {
                            iZzD = zzgxx.zzD(i12);
                            iZzE = zzgxx.zzC((String) object);
                            iA += iZzE + iZzD;
                        }
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iZzh = zzhay.zzh(i8, unsafe.getObject(obj, j2), zzhagVar.zzx(i4));
                        iA += iZzh;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        zzgxk zzgxkVar = (zzgxk) unsafe.getObject(obj, j2);
                        iZzD2 = zzgxx.zzD(i8 << 3);
                        iZzd = zzgxkVar.zzd();
                        iZzD3 = zzgxx.zzD(iZzd);
                        iA += iZzD3 + iZzd + iZzD2;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(unsafe.getInt(obj, j2), zzgxx.zzD(i8 << 3), iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        long j6 = unsafe.getInt(obj, j2);
                        iZzD = zzgxx.zzD(i8 << 3);
                        iZzE = zzgxx.zzE(j6);
                        iA += iZzE + iZzD;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j2);
                        iA = a.a((i13 >> 31) ^ (i13 + i13), zzgxx.zzD(i8 << 3), iA);
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        long j7 = unsafe.getLong(obj, j2);
                        iZzD = zzgxx.zzD(i8 << 3);
                        iZzE = zzgxx.zzE((j7 >> 63) ^ (j7 + j7));
                        iA += iZzE + iZzD;
                    }
                    zzhagVar = this;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (zzhagVar.zzO(obj, i4, i6, i5, i2)) {
                        iZzy = zzgxx.zzy(i8, (zzhad) unsafe.getObject(obj, j2), zzhagVar.zzx(i4));
                        iA += iZzy;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    iZzh = zzhay.zzd(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    iZzh = zzhay.zzb(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j2);
                    int i14 = zzhay.zza;
                    if (list.size() == 0) {
                        iZzD4 = 0;
                    } else {
                        iZzD4 = (zzgxx.zzD(i8 << 3) * list.size()) + zzhay.zzg(list);
                    }
                    iA += iZzD4;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j2);
                    int i15 = zzhay.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zzl(list2);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j2);
                    int i16 = zzhay.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zzf(list3);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    iZzh = zzhay.zzd(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    iZzh = zzhay.zzb(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j2);
                    int i17 = zzhay.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzD4 = 0;
                    } else {
                        iZzD4 = (zzgxx.zzD(i8 << 3) + 1) * size2;
                    }
                    iA += iZzD4;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j2);
                    int i18 = zzhay.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzD6 = zzgxx.zzD(i8 << 3) * size3;
                        if (list5 instanceof zzgzp) {
                            zzgzp zzgzpVar = (zzgzp) list5;
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object objZzc = zzgzpVar.zzc();
                                if (objZzc instanceof zzgxk) {
                                    int iZzd2 = ((zzgxk) objZzc).zzd();
                                    iZzD6 = a.a(iZzd2, iZzd2, iZzD6);
                                } else {
                                    iZzD6 = zzgxx.zzC((String) objZzc) + iZzD6;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size3; i20++) {
                                Object obj2 = list5.get(i20);
                                if (obj2 instanceof zzgxk) {
                                    int iZzd3 = ((zzgxk) obj2).zzd();
                                    iZzD6 = a.a(iZzd3, iZzd3, iZzD6);
                                } else {
                                    iZzD6 = zzgxx.zzC((String) obj2) + iZzD6;
                                }
                            }
                        }
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    List list6 = (List) unsafe.getObject(obj, j2);
                    zzhaw zzhawVarZzx = zzhagVar.zzx(i4);
                    int i21 = zzhay.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzD7 = 0;
                    } else {
                        iZzD7 = zzgxx.zzD(i8 << 3) * size4;
                        for (int i22 = 0; i22 < size4; i22++) {
                            Object obj3 = list6.get(i22);
                            if (obj3 instanceof zzgzo) {
                                int iZza2 = ((zzgzo) obj3).zza();
                                iZzD7 = a.a(iZza2, iZza2, iZzD7);
                            } else {
                                iZzD7 = zzgxx.zzA((zzhad) obj3, zzhawVarZzx) + iZzD7;
                            }
                        }
                    }
                    iA += iZzD7;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j2);
                    int i23 = zzhay.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzD6 = zzgxx.zzD(i8 << 3) * size5;
                        for (int i24 = 0; i24 < list7.size(); i24++) {
                            int iZzd4 = ((zzgxk) list7.get(i24)).zzd();
                            iZzD6 = a.a(iZzd4, iZzd4, iZzD6);
                        }
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j2);
                    int i25 = zzhay.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zzk(list8);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    int i26 = zzhay.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zza(list9);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    iZzh = zzhay.zzb(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    iZzh = zzhay.zzd(i8, (List) unsafe.getObject(obj, j2), false);
                    iA += iZzh;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    int i27 = zzhay.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zzi(list10);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    int i28 = zzhay.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzD6 = 0;
                    } else {
                        iZzl = zzhay.zzj(list11);
                        iZzD5 = zzgxx.zzD(i8 << 3);
                        iZzD6 = (iZzD5 * size) + iZzl;
                    }
                    iA += iZzD6;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iZze = zzhay.zze((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    iZze = zzhay.zzc((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    iZze = zzhay.zzg((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    iZze = zzhay.zzl((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    iZze = zzhay.zzf((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    iZze = zzhay.zze((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iZze = zzhay.zzc((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    int i29 = zzhay.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    iZze = zzhay.zzk((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    iZze = zzhay.zza((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    iZze = zzhay.zzc((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    iZze = zzhay.zze((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    iZze = zzhay.zzi((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    iZze = zzhay.zzj((List) unsafe.getObject(obj, j2));
                    if (iZze > 0) {
                        iZzD8 = zzgxx.zzD(i8 << 3);
                        iZzD9 = zzgxx.zzD(iZze);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    zzhaw zzhawVarZzx2 = zzhagVar.zzx(i4);
                    int i30 = zzhay.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzy2 = 0;
                    } else {
                        iZzy2 = 0;
                        for (int i31 = 0; i31 < size6; i31++) {
                            iZzy2 += zzgxx.zzy(i8, (zzhad) list13.get(i31), zzhawVarZzx2);
                        }
                    }
                    iA += iZzy2;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 50:
                    zzgzx zzgzxVar = (zzgzx) unsafe.getObject(obj, j2);
                    if (zzgzxVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzgzxVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 51:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        long jZzv = zzv(obj, j2);
                        iZzD10 = zzgxx.zzD(i8 << 3);
                        iZzE2 = zzgxx.zzE(jZzv);
                        iA += iZzE2 + iZzD10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        long jZzv2 = zzv(obj, j2);
                        iZzD10 = zzgxx.zzD(i8 << 3);
                        iZzE2 = zzgxx.zzE(jZzv2);
                        iA += iZzE2 + iZzD10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        long jZzp = zzp(obj, j2);
                        iZzD10 = zzgxx.zzD(i8 << 3);
                        iZzE2 = zzgxx.zzE(jZzp);
                        iA += iZzE2 + iZzD10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 1, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        int i32 = i8 << 3;
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof zzgxk) {
                            iZze = zzgxx.zzD(i32);
                            iZzD8 = ((zzgxk) object2).zzd();
                            iZzD9 = zzgxx.zzD(iZzD8);
                            iA += iZzD9 + iZzD8 + iZze;
                        } else {
                            iZzD10 = zzgxx.zzD(i32);
                            iZzE2 = zzgxx.zzC((String) object2);
                            iA += iZzE2 + iZzD10;
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iZzh = zzhay.zzh(i8, unsafe.getObject(obj, j2), zzhagVar.zzx(i4));
                        iA += iZzh;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        zzgxk zzgxkVar2 = (zzgxk) unsafe.getObject(obj, j2);
                        iZze = zzgxx.zzD(i8 << 3);
                        iZzD8 = zzgxkVar2.zzd();
                        iZzD9 = zzgxx.zzD(iZzD8);
                        iA += iZzD9 + iZzD8 + iZze;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(zzp(obj, j2), zzgxx.zzD(i8 << 3), iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        long jZzp2 = zzp(obj, j2);
                        iZzD10 = zzgxx.zzD(i8 << 3);
                        iZzE2 = zzgxx.zzE(jZzp2);
                        iA += iZzE2 + iZzD10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 4, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iA = a.a(i8 << 3, 8, iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        int iZzp = zzp(obj, j2);
                        iA = a.a((iZzp >> 31) ^ (iZzp + iZzp), zzgxx.zzD(i8 << 3), iA);
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        long jZzv3 = zzv(obj, j2);
                        iZzD10 = zzgxx.zzD(i8 << 3);
                        iZzE2 = zzgxx.zzE((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iA += iZzE2 + iZzD10;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (zzhagVar.zzR(obj, i8, i4)) {
                        iZzy = zzgxx.zzy(i8, (zzhad) unsafe.getObject(obj, j2), zzhagVar.zzx(i4));
                        iA += iZzy;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                default:
                    i4 += 3;
                    i3 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final int zzb(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzd;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i5 >= iArr.length) {
                int iHashCode = ((zzgys) obj).zzt.hashCode() + (i6 * 53);
                return this.zzh ? (iHashCode * 53) + ((zzgyo) obj).zza.zza.hashCode() : iHashCode;
            }
            int iZzu = zzu(i5);
            int i7 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i8 = iArr[i5];
            long j2 = i7;
            int iHashCode2 = 37;
            switch (iZzt) {
                case 0:
                    i2 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhbp.zzb(obj, j2));
                    byte[] bArr = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 1:
                    i3 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhbp.zzc(obj, j2));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzhbp.zzf(obj, j2);
                    byte[] bArr2 = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 3:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzhbp.zzf(obj, j2);
                    byte[] bArr3 = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 4:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 5:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzhbp.zzf(obj, j2);
                    byte[] bArr4 = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 6:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 7:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzgzf.zza(zzhbp.zzz(obj, j2));
                    i6 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i6 * 53;
                    iFloatToIntBits = ((String) zzhbp.zzh(obj, j2)).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objZzh = zzhbp.zzh(obj, j2);
                    if (objZzh != null) {
                        iHashCode2 = objZzh.hashCode();
                    }
                    i6 = i4 + iHashCode2;
                    break;
                case 10:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 14:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzhbp.zzf(obj, j2);
                    byte[] bArr5 = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 15:
                    i2 = i6 * 53;
                    iZzd = zzhbp.zzd(obj, j2);
                    i6 = i2 + iZzd;
                    break;
                case 16:
                    i2 = i6 * 53;
                    jDoubleToLongBits = zzhbp.zzf(obj, j2);
                    byte[] bArr6 = zzgzf.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i2 + iZzd;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objZzh2 = zzhbp.zzh(obj, j2);
                    if (objZzh2 != null) {
                        iHashCode2 = objZzh2.hashCode();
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
                    iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i6 * 53;
                    iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                    i6 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j2));
                        byte[] bArr7 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 52:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j2));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr8 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 54:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr9 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 55:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 56:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr10 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 57:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 58:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzgzf.zza(zzS(obj, j2));
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = ((String) zzhbp.zzh(obj, j2)).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 64:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 65:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr11 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 66:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        iZzd = zzp(obj, j2);
                        i6 = i2 + iZzd;
                    }
                    break;
                case 67:
                    if (zzR(obj, i8, i5)) {
                        i2 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr12 = zzgzf.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i2 + iZzd;
                    }
                    break;
                case 68:
                    if (zzR(obj, i8, i5)) {
                        i3 = i6 * 53;
                        iFloatToIntBits = zzhbp.zzh(obj, j2).hashCode();
                        i6 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.ads.zzgwy r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhag.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzgwy):int");
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final Object zze() {
        return ((zzgys) this.zzg).zzbj();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzgys) {
                zzgys zzgysVar = (zzgys) obj;
                zzgysVar.zzbT();
                zzgysVar.zzbS();
                zzgysVar.zzbV();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iZzu = zzu(i2);
                int i3 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j2 = i3;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i2)) {
                                    zzx(i2).zzf(zzb.getObject(obj, j2));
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
                                ((zzgze) zzhbp.zzh(obj, j2)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzgzx) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, iArr[i2], i2)) {
                        zzx(i2).zzf(zzb.getObject(obj, j2));
                    }
                } else if (zzN(obj, i2)) {
                    zzx(i2).zzf(zzb.getObject(obj, j2));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i2 >= iArr.length) {
                zzhay.zzq(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzhay.zzp(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzu = zzu(i2);
            int i3 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzr(obj, j2, zzhbp.zzb(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzs(obj, j2, zzhbp.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzu(obj, j2, zzhbp.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzu(obj, j2, zzhbp.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzu(obj, j2, zzhbp.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzp(obj, j2, zzhbp.zzz(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzv(obj, j2, zzhbp.zzh(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i2);
                    break;
                case 10:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzv(obj, j2, zzhbp.zzh(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzu(obj, j2, zzhbp.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzt(obj, j2, zzhbp.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i2)) {
                        zzhbp.zzu(obj, j2, zzhbp.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i2);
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
                    zzgze zzgzeVarZzf = (zzgze) zzhbp.zzh(obj, j2);
                    zzgze zzgzeVar = (zzgze) zzhbp.zzh(obj2, j2);
                    int size = zzgzeVarZzf.size();
                    int size2 = zzgzeVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzgzeVarZzf.zzc()) {
                            zzgzeVarZzf = zzgzeVarZzf.zzf(size2 + size);
                        }
                        zzgzeVarZzf.addAll(zzgzeVar);
                    }
                    if (size > 0) {
                        zzgzeVar = zzgzeVarZzf;
                    }
                    zzhbp.zzv(obj, j2, zzgzeVar);
                    break;
                case 50:
                    int i5 = zzhay.zza;
                    zzhbp.zzv(obj, j2, zzgzy.zzb(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2)));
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
                    if (zzR(obj2, i4, i2)) {
                        zzhbp.zzv(obj, j2, zzhbp.zzh(obj2, j2));
                        zzI(obj, i4, i2);
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    zzF(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i4, i2)) {
                        zzhbp.zzv(obj, j2, zzhbp.zzh(obj2, j2));
                        zzI(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x05a7 A[LOOP:3: B:195:0x05a3->B:197:0x05a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:211:0x05cd A[LOOP:2: B:209:0x05c9->B:211:0x05cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x05da  */
    /* JADX WARN: Code duplicated, block: B:228:0x0592 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x05a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzh(Object obj, zzhaq zzhaqVar, zzgyc zzgycVar) throws Throwable {
        Object obj2;
        Throwable th;
        int i2;
        zzhbi zzhbiVar;
        Object obj3;
        Object obj4;
        int i3;
        zzgycVar.getClass();
        zzD(obj);
        zzhbi zzhbiVar2 = this.zzm;
        Object objZza = null;
        while (true) {
            try {
                int iZzc = zzhaqVar.zzc();
                int iZzq = this.zzq(iZzc);
                if (iZzq < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        int i4 = this.zzk;
                        while (i4 < this.zzl) {
                            zzhag<T> zzhagVar = this;
                            Object obj5 = obj;
                            zzhagVar.zzy(obj5, this.zzj[i4], objZza, zzhbiVar2, obj);
                            i4++;
                            obj = obj5;
                            this = zzhagVar;
                            zzhbiVar2 = zzhbiVar2;
                        }
                        zzhbiVar = zzhbiVar2;
                        obj2 = obj;
                    } else {
                        this = this;
                        Object obj6 = obj;
                        zzhbiVar = zzhbiVar2;
                        obj3 = objZza;
                        try {
                            if ((!this.zzh ? null : zzgycVar.zzc(this.zzg, iZzc)) != null) {
                                throw null;
                            }
                            if (obj3 == null) {
                                try {
                                    objZza = zzhbiVar.zza(obj6);
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj6;
                                    objZza = obj3;
                                    zzhbiVar2 = zzhbiVar;
                                    for (i2 = this.zzk; i2 < this.zzl; i2++) {
                                        this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                    }
                                    if (objZza != null) {
                                        throw th;
                                    }
                                    zzhbiVar2.zzj(obj2, objZza);
                                    throw th;
                                }
                            } else {
                                objZza = obj3;
                            }
                            try {
                                if (zzhbiVar.zzk(objZza, zzhaqVar, 0)) {
                                    obj4 = obj6;
                                    this = this;
                                    obj = obj4;
                                    zzhbiVar2 = zzhbiVar;
                                } else {
                                    int i5 = this.zzk;
                                    while (i5 < this.zzl) {
                                        zzhbi zzhbiVar3 = zzhbiVar;
                                        Object obj7 = obj6;
                                        this.zzy(obj7, this.zzj[i5], objZza, zzhbiVar3, obj6);
                                        zzhbiVar = zzhbiVar3;
                                        i5++;
                                        obj6 = obj7;
                                    }
                                    obj2 = obj6;
                                }
                            } catch (Throwable th3) {
                                obj4 = obj6;
                                th = th3;
                                obj2 = obj4;
                                zzhbiVar2 = zzhbiVar;
                                while (i2 < this.zzl) {
                                    this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                }
                                if (objZza != null) {
                                    throw th;
                                }
                                zzhbiVar2.zzj(obj2, objZza);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            obj4 = obj6;
                            th = th4;
                            obj2 = obj4;
                            objZza = obj3;
                            zzhbiVar2 = zzhbiVar;
                            while (i2 < this.zzl) {
                                this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                            }
                            if (objZza != null) {
                                throw th;
                            }
                            zzhbiVar2.zzj(obj2, objZza);
                            throw th;
                        }
                    }
                    zzhbiVar2 = zzhbiVar;
                } else {
                    obj4 = obj;
                    zzhbiVar = zzhbiVar2;
                    obj3 = objZza;
                    try {
                        int iZzu = this.zzu(iZzq);
                        try {
                            try {
                                switch (zzt(iZzu)) {
                                    case 0:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzr(obj2, iZzu & 1048575, zzhaqVar.zza());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 1:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzs(obj2, iZzu & 1048575, zzhaqVar.zzb());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 2:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzu(obj2, iZzu & 1048575, zzhaqVar.zzl());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 3:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzu(obj2, iZzu & 1048575, zzhaqVar.zzo());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 4:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzt(obj2, iZzu & 1048575, zzhaqVar.zzg());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 5:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzu(obj2, iZzu & 1048575, zzhaqVar.zzk());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 6:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzt(obj2, iZzu & 1048575, zzhaqVar.zzf());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 7:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzp(obj2, iZzu & 1048575, zzhaqVar.zzN());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 8:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        this.zzG(obj2, iZzu, zzhaqVar);
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 9:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhad zzhadVar = (zzhad) this.zzA(obj2, iZzq);
                                        zzhaqVar.zzu(zzhadVar, this.zzx(iZzq), zzgycVar);
                                        this.zzJ(obj2, iZzq, zzhadVar);
                                        obj = obj2;
                                        break;
                                    case 10:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzv(obj2, iZzu & 1048575, zzhaqVar.zzp());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 11:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzt(obj2, iZzu & 1048575, zzhaqVar.zzj());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 12:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        int iZze = zzhaqVar.zze();
                                        zzgyy zzgyyVarZzw = this.zzw(iZzq);
                                        if (zzgyyVarZzw == null || zzgyyVarZzw.zza(iZze)) {
                                            zzhbp.zzt(obj2, iZzu & 1048575, iZze);
                                            this.zzH(obj2, iZzq);
                                        } else {
                                            objZza = zzhay.zzo(obj2, iZzc, iZze, objZza, zzhbiVar2);
                                        }
                                        obj = obj2;
                                        break;
                                    case 13:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzt(obj2, iZzu & 1048575, zzhaqVar.zzh());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 14:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzu(obj2, iZzu & 1048575, zzhaqVar.zzm());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 15:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzt(obj2, iZzu & 1048575, zzhaqVar.zzi());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 16:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhbp.zzu(obj2, iZzu & 1048575, zzhaqVar.zzn());
                                        this.zzH(obj2, iZzq);
                                        obj = obj2;
                                        break;
                                    case 17:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhad zzhadVar2 = (zzhad) this.zzA(obj2, iZzq);
                                        zzhaqVar.zzt(zzhadVar2, this.zzx(iZzq), zzgycVar);
                                        this.zzJ(obj2, iZzq, zzhadVar2);
                                        obj = obj2;
                                        break;
                                    case 18:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzx(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzB(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 20:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzE(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 21:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzM(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 22:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzD(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 23:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzA(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 24:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzz(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 25:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzv(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 26:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        if (zzM(iZzu)) {
                                            ((zzgxr) zzhaqVar).zzK(zzgzq.zza(obj2, iZzu & 1048575), true);
                                        } else {
                                            ((zzgxr) zzhaqVar).zzK(zzgzq.zza(obj2, iZzu & 1048575), false);
                                        }
                                        obj = obj2;
                                        break;
                                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzF(zzgzq.zza(obj2, iZzu & 1048575), this.zzx(iZzq), zzgycVar);
                                        obj = obj2;
                                        break;
                                    case 28:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzw(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 29:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzL(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 30:
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        try {
                                            List listZza = zzgzq.zza(obj4, iZzu & 1048575);
                                            zzhaqVar.zzy(listZza);
                                            objZza = zzhay.zzn(obj4, iZzc, listZza, this.zzw(iZzq), objZza, zzhbiVar2);
                                            obj2 = obj4;
                                            zzhbiVar2 = zzhbiVar2;
                                        } catch (zzgzg unused) {
                                            obj2 = obj4;
                                            if (objZza == null) {
                                                try {
                                                    objZza = zzhbiVar2.zza(obj2);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    th = th;
                                                    this = this;
                                                    while (i2 < this.zzl) {
                                                        this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                                    }
                                                    if (objZza != null) {
                                                        throw th;
                                                    }
                                                    zzhbiVar2.zzj(obj2, objZza);
                                                    throw th;
                                                }
                                            }
                                            try {
                                                if (!zzhbiVar2.zzk(objZza, zzhaqVar, 0)) {
                                                    for (i3 = this.zzk; i3 < this.zzl; i3++) {
                                                        this.zzy(obj2, this.zzj[i3], objZza, zzhbiVar2, obj2);
                                                    }
                                                    if (objZza != null) {
                                                        zzhbiVar2.zzj(obj2, objZza);
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th = th;
                                                while (i2 < this.zzl) {
                                                    this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                                }
                                                if (objZza != null) {
                                                    throw th;
                                                }
                                                zzhbiVar2.zzj(obj2, objZza);
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            th = th;
                                            this = this;
                                            while (i2 < this.zzl) {
                                                this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                throw th;
                                            }
                                            zzhbiVar2.zzj(obj2, objZza);
                                            throw th;
                                        }
                                        obj = obj2;
                                        break;
                                    case 31:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzG(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 32:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzH(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 33:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzI(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 34:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzJ(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzx(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 36:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzB(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 37:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzE(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 38:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzM(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 39:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzD(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 40:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzA(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzz(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 42:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        zzhaqVar.zzv(zzgzq.zza(obj2, iZzu & 1048575));
                                        obj = obj2;
                                        break;
                                    case 43:
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        try {
                                            zzhaqVar.zzL(zzgzq.zza(obj2, iZzu & 1048575));
                                        } catch (zzgzg unused2) {
                                            if (objZza == null) {
                                                objZza = zzhbiVar2.zza(obj2);
                                            }
                                            if (!zzhbiVar2.zzk(objZza, zzhaqVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzy(obj2, this.zzj[i3], objZza, zzhbiVar2, obj2);
                                                }
                                                if (objZza != null) {
                                                    zzhbiVar2.zzj(obj2, objZza);
                                                }
                                            }
                                        }
                                        obj = obj2;
                                        break;
                                    case 44:
                                        List listZza2 = zzgzq.zza(obj4, iZzu & 1048575);
                                        zzhaqVar.zzy(listZza2);
                                        try {
                                            objZza = zzhay.zzn(obj4, iZzc, listZza2, this.zzw(iZzq), obj3, zzhbiVar);
                                            obj2 = obj4;
                                            zzhbiVar2 = zzhbiVar;
                                        } catch (zzgzg unused3) {
                                            obj2 = obj4;
                                            objZza = obj3;
                                            zzhbiVar2 = zzhbiVar;
                                            if (objZza == null) {
                                                objZza = zzhbiVar2.zza(obj2);
                                            }
                                            if (!zzhbiVar2.zzk(objZza, zzhaqVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzy(obj2, this.zzj[i3], objZza, zzhbiVar2, obj2);
                                                }
                                                if (objZza != null) {
                                                    zzhbiVar2.zzj(obj2, objZza);
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            objZza = obj3;
                                            zzhbiVar2 = zzhbiVar;
                                            th = th;
                                            this = this;
                                            while (i2 < this.zzl) {
                                                this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                throw th;
                                            }
                                            zzhbiVar2.zzj(obj2, objZza);
                                            throw th;
                                        }
                                        obj = obj2;
                                        break;
                                    case 45:
                                        zzhaqVar.zzG(zzgzq.zza(obj4, iZzu & 1048575));
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 46:
                                        zzhaqVar.zzH(zzgzq.zza(obj4, iZzu & 1048575));
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 47:
                                        zzhaqVar.zzI(zzgzq.zza(obj4, iZzu & 1048575));
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                                        zzhaqVar.zzJ(zzgzq.zza(obj4, iZzu & 1048575));
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 49:
                                        zzhaqVar.zzC(zzgzq.zza(obj4, iZzu & 1048575), this.zzx(iZzq), zzgycVar);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 50:
                                        Object objZzz = this.zzz(iZzq);
                                        long jZzu = this.zzu(iZzq) & 1048575;
                                        Object objZzh = zzhbp.zzh(obj4, jZzu);
                                        if (objZzh == null) {
                                            objZzh = zzgzx.zza().zzb();
                                            zzhbp.zzv(obj4, jZzu, objZzh);
                                        } else if (zzgzy.zza(objZzh)) {
                                            Object objZzb = zzgzx.zza().zzb();
                                            zzgzy.zzb(objZzb, objZzh);
                                            zzhbp.zzv(obj4, jZzu, objZzb);
                                            objZzh = objZzb;
                                        }
                                        throw null;
                                    case 51:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Double.valueOf(zzhaqVar.zza()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 52:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Float.valueOf(zzhaqVar.zzb()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 53:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhaqVar.zzl()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 54:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhaqVar.zzo()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 55:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhaqVar.zzg()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 56:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhaqVar.zzk()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 57:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhaqVar.zzf()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 58:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Boolean.valueOf(zzhaqVar.zzN()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 59:
                                        this.zzG(obj4, iZzu, zzhaqVar);
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                        zzhad zzhadVar3 = (zzhad) this.zzB(obj4, iZzc, iZzq);
                                        zzhaqVar.zzu(zzhadVar3, this.zzx(iZzq), zzgycVar);
                                        this.zzK(obj4, iZzc, iZzq, zzhadVar3);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 61:
                                        zzhbp.zzv(obj4, iZzu & 1048575, zzhaqVar.zzp());
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 62:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhaqVar.zzj()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                                        int iZze2 = zzhaqVar.zze();
                                        zzgyy zzgyyVarZzw2 = this.zzw(iZzq);
                                        if (zzgyyVarZzw2 != null && !zzgyyVarZzw2.zza(iZze2)) {
                                            objZza = zzhay.zzo(obj4, iZzc, iZze2, obj3, zzhbiVar);
                                            obj = obj4;
                                            zzhbiVar2 = zzhbiVar;
                                        }
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(iZze2));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 64:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhaqVar.zzh()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 65:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhaqVar.zzm()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 66:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Integer.valueOf(zzhaqVar.zzi()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 67:
                                        zzhbp.zzv(obj4, iZzu & 1048575, Long.valueOf(zzhaqVar.zzn()));
                                        this.zzI(obj4, iZzc, iZzq);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    case 68:
                                        zzhad zzhadVar4 = (zzhad) this.zzB(obj4, iZzc, iZzq);
                                        zzhaqVar.zzt(zzhadVar4, this.zzx(iZzq), zzgycVar);
                                        this.zzK(obj4, iZzc, iZzq, zzhadVar4);
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzhbiVar2 = zzhbiVar;
                                        obj = obj2;
                                        break;
                                    default:
                                        if (obj3 == null) {
                                            try {
                                                objZza = zzhbiVar.zza(obj4);
                                            } catch (Throwable th9) {
                                                th = th9;
                                                this = this;
                                                obj2 = obj4;
                                                objZza = obj3;
                                                zzhbiVar2 = zzhbiVar;
                                                while (i2 < this.zzl) {
                                                    this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                                }
                                                if (objZza != null) {
                                                    throw th;
                                                }
                                                zzhbiVar2.zzj(obj2, objZza);
                                                throw th;
                                            }
                                        } else {
                                            objZza = obj3;
                                        }
                                        try {
                                            if (!zzhbiVar.zzk(objZza, zzhaqVar, 0)) {
                                                for (int i6 = this.zzk; i6 < this.zzl; i6++) {
                                                    zzhbi zzhbiVar4 = zzhbiVar;
                                                    Object obj8 = obj4;
                                                    this.zzy(obj8, this.zzj[i6], objZza, zzhbiVar4, obj4);
                                                    obj4 = obj8;
                                                    zzhbiVar = zzhbiVar4;
                                                }
                                                obj2 = obj4;
                                                zzhbiVar2 = zzhbiVar;
                                            }
                                            obj = obj4;
                                            zzhbiVar2 = zzhbiVar;
                                        } catch (zzgzg unused4) {
                                            obj2 = obj4;
                                            zzhbiVar2 = zzhbiVar;
                                            if (objZza == null) {
                                                objZza = zzhbiVar2.zza(obj2);
                                            }
                                            if (!zzhbiVar2.zzk(objZza, zzhaqVar, 0)) {
                                                while (i3 < this.zzl) {
                                                    this.zzy(obj2, this.zzj[i3], objZza, zzhbiVar2, obj2);
                                                }
                                            }
                                            obj = obj2;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            this = this;
                                            obj2 = obj4;
                                            zzhbiVar2 = zzhbiVar;
                                            while (i2 < this.zzl) {
                                                this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                throw th;
                                            }
                                            zzhbiVar2.zzj(obj2, objZza);
                                            throw th;
                                        }
                                        break;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                obj2 = obj4;
                            }
                        } catch (zzgzg unused5) {
                            obj2 = obj4;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        obj2 = obj4;
                        objZza = obj3;
                        zzhbiVar2 = zzhbiVar;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                obj2 = obj;
            }
            while (i2 < this.zzl) {
                this.zzy(obj2, this.zzj[i2], objZza, zzhbiVar2, obj2);
            }
            if (objZza != null) {
                throw th;
            }
            zzhbiVar2.zzj(obj2, objZza);
            throw th;
        }
        if (objZza != null) {
            zzhbiVar2.zzj(obj2, objZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzi(Object obj, byte[] bArr, int i2, int i3, zzgwy zzgwyVar) throws IOException {
        zzc(obj, bArr, i2, i3, 0, zzgwyVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzj(Object obj, zzhbx zzhbxVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        zzhag<T> zzhagVar = this;
        if (zzhagVar.zzh) {
            zzgyh zzgyhVar = ((zzgyo) obj).zza;
            if (zzgyhVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzgyhVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zzhagVar.zzc;
        Unsafe unsafe = zzb;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i8 < iArr.length) {
            int iZzu = zzhagVar.zzu(i8);
            int iZzt = zzt(iZzu);
            int i10 = iArr[i8];
            if (iZzt <= 17) {
                int i11 = iArr[i8 + 2];
                z = true;
                int i12 = i11 & i6;
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                i2 = i7;
                i3 = i9;
                i4 = 1 << (i11 >>> 20);
            } else {
                z = true;
                i2 = i7;
                i3 = i9;
                i4 = 0;
            }
            while (true) {
                if (entry != null) {
                    zzgyd zzgydVar = zzhagVar.zzn;
                    i5 = i6;
                    if (((zzgyp) entry.getKey()).zza <= i10) {
                        zzgydVar.zzb(zzhbxVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                        i6 = i5;
                    }
                } else {
                    i5 = i6;
                }
            }
            long j2 = iZzu & i5;
            switch (iZzt) {
                case 0:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzf(i10, zzhbp.zzb(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 1:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzo(i10, zzhbp.zzc(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 2:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzt(i10, unsafe.getLong(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 3:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzK(i10, unsafe.getLong(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 4:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzr(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 5:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzm(i10, unsafe.getLong(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 6:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzk(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 7:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzb(i10, zzhbp.zzz(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 8:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzT(i10, unsafe.getObject(obj, j2), zzhbxVar);
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 9:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzv(i10, unsafe.getObject(obj, j2), zzhagVar.zzx(i8));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 10:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzd(i10, (zzgxk) unsafe.getObject(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 11:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzI(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 12:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzi(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 13:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzx(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 14:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzz(i10, unsafe.getLong(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 15:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzB(i10, unsafe.getInt(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 16:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzD(i10, unsafe.getLong(obj, j2));
                    }
                    zzhagVar = this;
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 17:
                    if (zzhagVar.zzO(obj, i8, i2, i3, i4)) {
                        zzhbxVar.zzq(i10, unsafe.getObject(obj, j2), zzhagVar.zzx(i8));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 18:
                    zzhay.zzt(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    zzhay.zzx(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 20:
                    zzhay.zzA(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 21:
                    zzhay.zzI(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 22:
                    zzhay.zzz(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 23:
                    zzhay.zzw(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 24:
                    zzhay.zzv(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 25:
                    zzhay.zzr(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 26:
                    zzhay.zzG(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    zzhay.zzB(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, zzhagVar.zzx(i8));
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 28:
                    zzhay.zzs(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 29:
                    zzhay.zzH(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 30:
                    zzhay.zzu(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 31:
                    zzhay.zzC(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 32:
                    zzhay.zzD(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 33:
                    zzhay.zzE(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 34:
                    zzhay.zzF(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, false);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    zzhay.zzt(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 36:
                    zzhay.zzx(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 37:
                    zzhay.zzA(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 38:
                    zzhay.zzI(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 39:
                    zzhay.zzz(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 40:
                    zzhay.zzw(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    zzhay.zzv(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 42:
                    zzhay.zzr(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 43:
                    zzhay.zzH(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 44:
                    zzhay.zzu(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 45:
                    zzhay.zzC(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 46:
                    zzhay.zzD(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 47:
                    zzhay.zzE(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    zzhay.zzF(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, z);
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 49:
                    zzhay.zzy(iArr[i8], (List) unsafe.getObject(obj, j2), zzhbxVar, zzhagVar.zzx(i8));
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        throw null;
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 51:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzf(i10, zzn(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 52:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzo(i10, zzo(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 53:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzt(i10, zzv(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 54:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzK(i10, zzv(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 55:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzr(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 56:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzm(i10, zzv(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 57:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzk(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 58:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzb(i10, zzS(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 59:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzT(i10, unsafe.getObject(obj, j2), zzhbxVar);
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzv(i10, unsafe.getObject(obj, j2), zzhagVar.zzx(i8));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 61:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzd(i10, (zzgxk) unsafe.getObject(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 62:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzI(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzi(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 64:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzx(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 65:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzz(i10, zzv(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 66:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzB(i10, zzp(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 67:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzD(i10, zzv(obj, j2));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                case 68:
                    if (zzhagVar.zzR(obj, i10, i8)) {
                        zzhbxVar.zzq(i10, unsafe.getObject(obj, j2), zzhagVar.zzx(i8));
                    }
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
                default:
                    i8 += 3;
                    i9 = i3;
                    i6 = i5;
                    i7 = i2;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            zzhagVar.zzn.zzb(zzhbxVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zzgys) obj).zzt.zzl(zzhbxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzJ;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzu = zzu(i2);
            long j2 = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i2) || Double.doubleToLongBits(zzhbp.zzb(obj, j2)) != Double.doubleToLongBits(zzhbp.zzb(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i2) || Float.floatToIntBits(zzhbp.zzc(obj, j2)) != Float.floatToIntBits(zzhbp.zzc(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzf(obj, j2) != zzhbp.zzf(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzf(obj, j2) != zzhbp.zzf(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzf(obj, j2) != zzhbp.zzf(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzz(obj, j2) != zzhbp.zzz(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i2) || !zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i2) || !zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i2) || !zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzf(obj, j2) != zzhbp.zzf(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzd(obj, j2) != zzhbp.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i2) || zzhbp.zzf(obj, j2) != zzhbp.zzf(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i2) || !zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2))) {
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
                    zZzJ = zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2));
                    break;
                case 50:
                    zZzJ = zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2));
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
                    long jZzr = zzr(i2) & 1048575;
                    if (zzhbp.zzd(obj, jZzr) != zzhbp.zzd(obj2, jZzr) || !zzhay.zzJ(zzhbp.zzh(obj, j2), zzhbp.zzh(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzJ) {
                return false;
            }
        }
        if (!((zzgys) obj).zzt.equals(((zzgys) obj2).zzt)) {
            return false;
        }
        if (this.zzh) {
            return ((zzgyo) obj).zza.equals(((zzgyo) obj2).zza);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhaw
    public final boolean zzl(Object obj) {
        int i2;
        int i3;
        List list;
        zzhaw zzhawVarZzx;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iZzu = zzu(i8);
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
            if ((268435456 & iZzu) != 0 && !zzO(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i8, i2, i3, i12) && !zzP(obj, iZzu, zzx(i8))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzhbp.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhawVarZzx = zzx(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzhawVarZzx.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i9, i8) && !zzP(obj, iZzu, zzx(i8))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzhbp.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzhawVarZzx = zzx(i8);
                    while (i4 < list.size()) {
                        if (!zzhawVarZzx.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzgzx) zzhbp.zzh(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i7 = i2;
            i5 = i3;
        }
        return !this.zzh || ((zzgyo) obj).zza.zzi();
    }
}
