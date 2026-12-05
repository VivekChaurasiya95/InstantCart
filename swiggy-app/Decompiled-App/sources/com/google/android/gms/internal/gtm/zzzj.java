package com.google.android.gms.internal.gtm;

import androidx.activity.a;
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
final class zzzj<T> implements zzzt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzaau.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzzg zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzyu zzm;
    private final zzaak zzn;
    private final zzxg zzo;
    private final zzzm zzp;
    private final zzzb zzq;

    private zzzj(int[] iArr, Object[] objArr, int i2, int i3, zzzg zzzgVar, int i4, boolean z, int[] iArr2, int i5, int i6, zzzm zzzmVar, zzyu zzyuVar, zzaak zzaakVar, zzxg zzxgVar, zzzb zzzbVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzzgVar instanceof zzxv;
        boolean z2 = false;
        if (zzxgVar != null && zzxgVar.zzi(zzzgVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i5;
        this.zzl = i6;
        this.zzp = zzzmVar;
        this.zzm = zzyuVar;
        this.zzn = zzaakVar;
        this.zzo = zzxgVar;
        this.zzg = zzzgVar;
        this.zzq = zzzbVar;
    }

    private final Object zzA(Object obj, int i2) {
        zzzt zzztVarZzx = zzx(i2);
        int iZzu = zzu(i2) & 1048575;
        if (!zzN(obj, i2)) {
            return zzztVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzztVarZzx.zze();
        if (object != null) {
            zzztVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i2, int i3) {
        zzzt zzztVarZzx = zzx(i3);
        if (!zzR(obj, i2, i3)) {
            return zzztVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i3) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzztVarZzx.zze();
        if (object != null) {
            zzztVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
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
                e.f(a.i(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzzt zzztVarZzx = zzx(i2);
            if (!zzN(obj, i2)) {
                if (zzQ(object)) {
                    Object objZze = zzztVarZzx.zze();
                    zzztVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzH(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object objZze2 = zzztVarZzx.zze();
                zzztVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzztVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i2) {
        int i3 = this.zzc[i2];
        if (zzR(obj2, i3, i2)) {
            int iZzu = zzu(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzu;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                e.f(a.i(this.zzc[i2], "Source subfield ", " is present but null: ", obj2.toString()));
                return;
            }
            zzzt zzztVarZzx = zzx(i2);
            if (!zzR(obj, i3, i2)) {
                if (zzQ(object)) {
                    Object objZze = zzztVarZzx.zze();
                    zzztVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzI(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object objZze2 = zzztVarZzx.zze();
                zzztVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzztVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i2, zzzs zzzsVar) throws IOException {
        long j2 = i2 & 1048575;
        if (zzM(i2)) {
            zzaau.zzs(obj, j2, zzzsVar.zzu());
        } else if (this.zzi) {
            zzaau.zzs(obj, j2, zzzsVar.zzt());
        } else {
            zzaau.zzs(obj, j2, zzzsVar.zzp());
        }
    }

    private final void zzH(Object obj, int i2) {
        int iZzr = zzr(i2);
        long j2 = 1048575 & iZzr;
        if (j2 == 1048575) {
            return;
        }
        zzaau.zzq(obj, j2, (1 << (iZzr >>> 20)) | zzaau.zzc(obj, j2));
    }

    private final void zzI(Object obj, int i2, int i3) {
        zzaau.zzq(obj, zzr(i3) & 1048575, i2);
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
            return ((1 << (iZzr >>> 20)) & zzaau.zzc(obj, j2)) != 0;
        }
        int iZzu = zzu(i2);
        long j3 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzaau.zza(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzaau.zzb(obj, j3)) != 0;
            case 2:
                return zzaau.zzd(obj, j3) != 0;
            case 3:
                return zzaau.zzd(obj, j3) != 0;
            case 4:
                return zzaau.zzc(obj, j3) != 0;
            case 5:
                return zzaau.zzd(obj, j3) != 0;
            case 6:
                return zzaau.zzc(obj, j3) != 0;
            case 7:
                return zzaau.zzw(obj, j3);
            case 8:
                Object objZzf = zzaau.zzf(obj, j3);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzud) {
                    return !zzud.zzb.equals(objZzf);
                }
                kotlinx.io.a.w();
                return false;
            case 9:
                return zzaau.zzf(obj, j3) != null;
            case 10:
                return !zzud.zzb.equals(zzaau.zzf(obj, j3));
            case 11:
                return zzaau.zzc(obj, j3) != 0;
            case 12:
                return zzaau.zzc(obj, j3) != 0;
            case 13:
                return zzaau.zzc(obj, j3) != 0;
            case 14:
                return zzaau.zzd(obj, j3) != 0;
            case 15:
                return zzaau.zzc(obj, j3) != 0;
            case 16:
                return zzaau.zzd(obj, j3) != 0;
            case 17:
                return zzaau.zzf(obj, j3) != null;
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

    private static boolean zzP(Object obj, int i2, zzzt zzztVar) {
        return zzztVar.zzk(zzaau.zzf(obj, i2 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzxv) {
            return ((zzxv) obj).zzaq();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i2, int i3) {
        return zzaau.zzc(obj, (long) (zzr(i3) & 1048575)) == i2;
    }

    private static boolean zzS(Object obj, long j2) {
        return ((Boolean) zzaau.zzf(obj, j2)).booleanValue();
    }

    private static final void zzT(int i2, Object obj, zzur zzurVar) throws IOException {
        if (obj instanceof String) {
            zzurVar.zzG(i2, (String) obj);
        } else {
            zzurVar.zzd(i2, (zzud) obj);
        }
    }

    public static zzaal zzd(Object obj) {
        zzxv zzxvVar = (zzxv) obj;
        zzaal zzaalVar = zzxvVar.zzc;
        if (zzaalVar != zzaal.zzc()) {
            return zzaalVar;
        }
        zzaal zzaalVarZzf = zzaal.zzf();
        zzxvVar.zzc = zzaalVarZzf;
        return zzaalVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:186:0x03af  */
    public static zzzj zzl(Class cls, zzzd zzzdVar, zzzm zzzmVar, zzyu zzyuVar, zzaak zzaakVar, zzxg zzxgVar, zzzb zzzbVar) {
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
        int i21;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c2;
        int i22;
        int i23;
        Field fieldZzC;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Field fieldZzC2;
        Field fieldZzC3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzzdVar instanceof zzzr)) {
            throw null;
        }
        zzzr zzzrVar = (zzzr) zzzdVar;
        String strZzd = zzzrVar.zzd();
        int length = strZzd.length();
        char c3 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i2 = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i2;
            }
        } else {
            i2 = 1;
        }
        int i34 = i2 + 1;
        int iCharAt2 = strZzd.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i32;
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
            int i37 = i34 + 1;
            int iCharAt3 = strZzd.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i39 = 13;
                while (true) {
                    i16 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i16;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i16;
            }
            int i40 = i37 + 1;
            int iCharAt4 = strZzd.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i42 = 13;
                while (true) {
                    i15 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i15;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i15;
            }
            int i43 = i40 + 1;
            int iCharAt5 = strZzd.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i45 = 13;
                while (true) {
                    i14 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i14;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i14;
            }
            int i46 = i43 + 1;
            int iCharAt6 = strZzd.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i48 = 13;
                while (true) {
                    i13 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i13;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i13;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i51 = 13;
                while (true) {
                    i12 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i12;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i12;
            }
            int i52 = i49 + 1;
            int iCharAt7 = strZzd.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i54 = 13;
                while (true) {
                    i11 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i11;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i11;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i57 = 13;
                while (true) {
                    i10 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i10;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i10;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i60 = 13;
                while (true) {
                    i9 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i9;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i9;
            }
            i3 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = iCharAt7;
            i4 = iCharAt5;
            i5 = i61;
            iArr = iArr2;
            i6 = iCharAt6;
            i7 = iCharAt9;
            i8 = iCharAt3;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzzrVar.zze();
        Class<?> cls2 = zzzrVar.zza().getClass();
        int i62 = i7 + i5;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i7;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c3) {
                int i69 = iCharAt10 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i31;
            } else {
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c3) {
                int i73 = iCharAt11 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = strZzd.charAt(i74);
                    if (cCharAt11 < c3) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i18 = i30;
            } else {
                i18 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i66;
                i67++;
            }
            int i76 = iCharAt11 & 255;
            zzzr zzzrVar2 = zzzrVar;
            int i77 = iCharAt11 & Barcode.FORMAT_PDF417;
            if (i76 >= 51) {
                int i78 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i29 = i80 + 1;
                        cCharAt10 = strZzd.charAt(i80);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i80 = i29;
                        c4 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i81);
                    i27 = i29;
                } else {
                    i27 = i78;
                }
                int i82 = i27;
                int i83 = i76 - 51;
                i19 = length;
                if (i83 == 9 || i83 == 17) {
                    objArr[k.a(i66, 3, 1)] = objArrZze[i3];
                    i28 = i77;
                    i3++;
                } else if (i83 != 12) {
                    i28 = i77;
                } else if (zzzrVar2.zzc() == 1 || i77 != 0) {
                    objArr[k.a(i66, 3, 1)] = objArrZze[i3];
                    i3++;
                    i28 = i77;
                } else {
                    i28 = 0;
                }
                int i84 = iCharAt12 + iCharAt12;
                Object obj = objArrZze[i84];
                i77 = i28;
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i84] = fieldZzC2;
                }
                int i85 = i8;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC2);
                int i86 = i84 + 1;
                Object obj2 = objArrZze[i86];
                i20 = i85;
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i86] = fieldZzC3;
                }
                i21 = i3;
                i22 = i82;
                i23 = 0;
                c2 = 55296;
                i66 = i66;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                objArr = objArr;
            } else {
                i19 = length;
                i20 = i8;
                int i87 = i3 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i3]);
                if (i76 == 9 || i76 == 17) {
                    i21 = i87;
                    objArr[k.a(i66, 3, 1)] = fieldZzC4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i26 = i3 + 2;
                            i24 = 1;
                            i25 = 3;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            i21 = i87;
                            if (zzzrVar2.zzc() == 1 || i77 != 0) {
                                i26 = i3 + 2;
                                objArr[k.a(i66, 3, 1)] = objArrZze[i21];
                                i21 = i26;
                            } else {
                                i77 = 0;
                            }
                        } else if (i76 == 50) {
                            int i88 = i3 + 2;
                            int i89 = i64 + 1;
                            iArr[i64] = i66;
                            int i90 = i66 / 3;
                            int i91 = i90 + i90;
                            objArr[i91] = objArrZze[i87];
                            if (i77 != 0) {
                                objArr[i91 + 1] = objArrZze[i88];
                                i64 = i89;
                                i21 = i3 + 3;
                            } else {
                                i64 = i89;
                                i77 = 0;
                                i21 = i88;
                            }
                        } else {
                            i21 = i87;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            c2 = 55296;
                            i22 = i18;
                            i23 = 0;
                        } else {
                            int i92 = i18 + 1;
                            int iCharAt13 = strZzd.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i93 = iCharAt13 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                                int i94 = 13;
                                while (true) {
                                    i22 = i92 + 1;
                                    cCharAt9 = strZzd.charAt(i92);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i93 |= (cCharAt9 & 8191) << i94;
                                    i94 += 13;
                                    i92 = i22;
                                }
                                iCharAt13 = i93 | (cCharAt9 << i94);
                            } else {
                                i22 = i92;
                            }
                            int i95 = (iCharAt13 / 32) + i20 + i20;
                            Object obj3 = objArrZze[i95];
                            if (obj3 instanceof Field) {
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i95] = fieldZzC;
                            }
                            i23 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
                            c2 = 55296;
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                    } else {
                        i24 = 1;
                        i25 = 3;
                        i26 = i3 + 2;
                    }
                    objArr[k.a(i66, i25, i24)] = objArrZze[i87];
                    i21 = i26;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    c2 = 55296;
                    i22 = i18;
                    i23 = 0;
                } else {
                    c2 = 55296;
                    i22 = i18;
                    i23 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
            }
            int i96 = i66 + 1;
            iArr3[i66] = iCharAt10;
            int i97 = i66 + 2;
            iArr3[i96] = iObjectFieldOffset | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i77 != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20);
            iArr3[i97] = (i23 << 20) | iObjectFieldOffset2;
            objArr = objArr;
            i66 += 3;
            c3 = c2;
            i34 = i22;
            zzzrVar = zzzrVar2;
            i3 = i21;
            length = i19;
            i8 = i20;
        }
        zzzr zzzrVar3 = zzzrVar;
        return new zzzj(iArr3, objArr, i4, i6, zzzrVar3.zza(), zzzrVar3.zzc(), false, iArr, i7, i62, zzzmVar, zzyuVar, zzaakVar, zzxgVar, zzzbVar);
    }

    private static double zzn(Object obj, long j2) {
        return ((Double) zzaau.zzf(obj, j2)).doubleValue();
    }

    private static float zzo(Object obj, long j2) {
        return ((Float) zzaau.zzf(obj, j2)).floatValue();
    }

    private static int zzp(Object obj, long j2) {
        return ((Integer) zzaau.zzf(obj, j2)).intValue();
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

    private static int zzt(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzu(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzv(Object obj, long j2) {
        return ((Long) zzaau.zzf(obj, j2)).longValue();
    }

    private final zzxz zzw(int i2) {
        int i3 = i2 / 3;
        return (zzxz) this.zzd[i3 + i3 + 1];
    }

    private final zzzt zzx(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzzt zzztVar = (zzzt) objArr[i4];
        if (zzztVar != null) {
            return zzztVar;
        }
        zzzt zzztVarZzb = zzzp.zza().zzb((Class) objArr[i4 + 1]);
        this.zzd[i4] = zzztVarZzb;
        return zzztVarZzb;
    }

    private final Object zzy(Object obj, int i2, Object obj2, zzaak zzaakVar, Object obj3) {
        int i3 = this.zzc[i2];
        Object objZzf = zzaau.zzf(obj, zzu(i2) & 1048575);
        if (objZzf == null || zzw(i2) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:206:0x0520  */
    /* JADX WARN: Code duplicated, block: B:89:0x0213  */
    @Override // com.google.android.gms.internal.gtm.zzzt
    public final int zza(Object obj) {
        int i2;
        int iZzh;
        int iZzD;
        int size;
        int iZzl;
        int iZzD2;
        int iZzd;
        boolean z;
        int iZzb;
        int iZzC;
        int iZzD3;
        int iZzD4;
        int size2;
        int iZzk;
        int iZzD5;
        int size3;
        int iZzi;
        int iZzD6;
        int i3;
        int iZze;
        int iZzD7;
        int iZzD8;
        int iZzE;
        zzzj<T> zzzjVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iZ = 0;
        while (i6 < zzzjVar.zzc.length) {
            int iZzu = zzzjVar.zzu(i6);
            int iZzt = zzt(iZzu);
            int[] iArr = zzzjVar.zzc;
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & i4;
            if (iZzt <= 17) {
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj2, i10);
                    i5 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i2 = 0;
            }
            int i11 = iZzu & i4;
            if (iZzt >= zzxl.zzJ.zza()) {
                zzxl.zzW.zza();
            }
            long j2 = i11;
            switch (iZzt) {
                case 0:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 2:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzE(unsafe.getLong(obj2, j2)), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 3:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzE(unsafe.getLong(obj2, j2)), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 4:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzz(unsafe.getInt(obj2, j2)), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 5:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 6:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 7:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 1, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 8:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(obj2, j2);
                        if (object instanceof zzud) {
                            int i13 = zzuq.zzf;
                            int iZzd2 = ((zzud) object).zzd();
                            iZ = com.google.android.gms.internal.ads.a.z(i12, zzuq.zzD(iZzd2) + iZzd2, iZ);
                        } else {
                            iZ = com.google.android.gms.internal.ads.a.z(i12, zzuq.zzC((String) object), iZ);
                        }
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 9:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZzh = zzzv.zzh(i8, unsafe.getObject(obj2, j2), zzzjVar.zzx(i6));
                        iZ += iZzh;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        zzud zzudVar = (zzud) unsafe.getObject(obj2, j2);
                        int i14 = zzuq.zzf;
                        int iZzd3 = zzudVar.zzd();
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzD(iZzd3) + iZzd3, iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 11:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzD(unsafe.getInt(obj2, j2)), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 12:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzz(unsafe.getInt(obj2, j2)), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 13:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 14:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    zzzjVar = this;
                    obj2 = obj;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 15:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        int i15 = unsafe.getInt(obj2, j2);
                        iZ = com.google.android.gms.internal.ads.a.z((i15 >> 31) ^ (i15 + i15), zzuq.zzD(i8 << 3), iZ);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 16:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        long j3 = unsafe.getLong(obj2, j2);
                        iZ += zzuq.zzE((j3 >> 63) ^ (j3 + j3)) + zzuq.zzD(i8 << 3);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 17:
                    if (zzzjVar.zzO(obj2, i6, i5, i7, i2)) {
                        iZ += zzuq.zzy(i8, (zzzg) unsafe.getObject(obj2, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    iZzh = zzzv.zzd(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzh;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    iZzh = zzzv.zzb(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzh;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j2);
                    int i16 = zzzv.zza;
                    if (list.size() == 0) {
                        iZzD = 0;
                    } else {
                        iZzD = (zzuq.zzD(i8 << 3) * list.size()) + zzzv.zzg(list);
                    }
                    iZ += iZzD;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j2);
                    int i17 = zzzv.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzD = 0;
                    } else {
                        iZzl = zzzv.zzl(list2);
                        iZzD2 = zzuq.zzD(i8 << 3);
                        iZzD = (iZzD2 * size) + iZzl;
                    }
                    iZ += iZzD;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j2);
                    int i18 = zzzv.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzD = 0;
                    } else {
                        iZzl = zzzv.zzf(list3);
                        iZzD2 = zzuq.zzD(i8 << 3);
                        iZzD = (iZzD2 * size) + iZzl;
                    }
                    iZ += iZzD;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    iZzd = zzzv.zzd(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzd;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    z = false;
                    iZzb = zzzv.zzb(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzb;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j2);
                    int i19 = zzzv.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iZzd = 0;
                    } else {
                        iZzd = size4 * (zzuq.zzD(i8 << 3) + 1);
                    }
                    iZ += iZzd;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j2);
                    int i20 = zzzv.zza;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iZzC = 0;
                    } else {
                        boolean z2 = list5 instanceof zzyo;
                        int iZzD9 = zzuq.zzD(i8 << 3) * size5;
                        if (z2) {
                            zzyo zzyoVar = (zzyo) list5;
                            iZzC = iZzD9;
                            for (int i21 = 0; i21 < size5; i21++) {
                                Object objZzf = zzyoVar.zzf(i21);
                                if (objZzf instanceof zzud) {
                                    int iZzd4 = ((zzud) objZzf).zzd();
                                    iZzC = com.google.android.gms.internal.ads.a.z(iZzd4, iZzd4, iZzC);
                                } else {
                                    iZzC = zzuq.zzC((String) objZzf) + iZzC;
                                }
                            }
                        } else {
                            iZzC = iZzD9;
                            for (int i22 = 0; i22 < size5; i22++) {
                                Object obj3 = list5.get(i22);
                                if (obj3 instanceof zzud) {
                                    int iZzd5 = ((zzud) obj3).zzd();
                                    iZzC = com.google.android.gms.internal.ads.a.z(iZzd5, iZzd5, iZzC);
                                } else {
                                    iZzC = zzuq.zzC((String) obj3) + iZzC;
                                }
                            }
                        }
                    }
                    iZ += iZzC;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    List list6 = (List) unsafe.getObject(obj2, j2);
                    zzzt zzztVarZzx = zzzjVar.zzx(i6);
                    int i23 = zzzv.zza;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iZzD3 = 0;
                    } else {
                        iZzD3 = zzuq.zzD(i8 << 3) * size6;
                        for (int i24 = 0; i24 < size6; i24++) {
                            Object obj4 = list6.get(i24);
                            if (obj4 instanceof zzym) {
                                int iZza = ((zzym) obj4).zza();
                                iZzD3 = com.google.android.gms.internal.ads.a.z(iZza, iZza, iZzD3);
                            } else {
                                iZzD3 = zzuq.zzB((zzzg) obj4, zzztVarZzx) + iZzD3;
                            }
                        }
                    }
                    iZ += iZzD3;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j2);
                    int i25 = zzzv.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iZzD4 = 0;
                    } else {
                        iZzD4 = zzuq.zzD(i8 << 3) * size7;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int iZzd6 = ((zzud) list7.get(i26)).zzd();
                            iZzD4 = com.google.android.gms.internal.ads.a.z(iZzd6, iZzd6, iZzD4);
                        }
                    }
                    iZ += iZzD4;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j2);
                    int i27 = zzzv.zza;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iZzd = 0;
                    } else {
                        iZzk = zzzv.zzk(list8);
                        iZzD5 = zzuq.zzD(i8 << 3);
                        iZzd = iZzk + (iZzD5 * size2);
                    }
                    iZ += iZzd;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j2);
                    int i28 = zzzv.zza;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iZzd = 0;
                    } else {
                        iZzk = zzzv.zza(list9);
                        iZzD5 = zzuq.zzD(i8 << 3);
                        iZzd = iZzk + (iZzD5 * size2);
                    }
                    iZ += iZzd;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 31:
                    iZzd = zzzv.zzb(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzd;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    z = false;
                    iZzb = zzzv.zzd(i8, (List) unsafe.getObject(obj2, j2), false);
                    iZ += iZzb;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j2);
                    int i29 = zzzv.zza;
                    size3 = list10.size();
                    if (size3 == 0) {
                        i3 = 0;
                    } else {
                        iZzi = zzzv.zzi(list10);
                        iZzD6 = zzuq.zzD(i8 << 3);
                        i3 = (iZzD6 * size3) + iZzi;
                    }
                    iZ += i3;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j2);
                    int i30 = zzzv.zza;
                    size3 = list11.size();
                    if (size3 == 0) {
                        i3 = 0;
                    } else {
                        iZzi = zzzv.zzj(list11);
                        iZzD6 = zzuq.zzD(i8 << 3);
                        i3 = (iZzD6 * size3) + iZzi;
                    }
                    iZ += i3;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iZze = zzzv.zze((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 36:
                    iZze = zzzv.zzc((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 37:
                    iZze = zzzv.zzg((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 38:
                    iZze = zzzv.zzl((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 39:
                    iZze = zzzv.zzf((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    iZze = zzzv.zze((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iZze = zzzv.zzc((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j2);
                    int i31 = zzzv.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 43:
                    iZze = zzzv.zzk((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    iZze = zzzv.zza((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    iZze = zzzv.zzc((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    iZze = zzzv.zze((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    iZze = zzzv.zzi((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    iZze = zzzv.zzj((List) unsafe.getObject(obj2, j2));
                    if (iZze > 0) {
                        iZzD7 = zzuq.zzD(iZze);
                        iZzD8 = zzuq.zzD(i8 << 3);
                        iZzE = iZzD8 + iZzD7;
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j2);
                    zzzt zzztVarZzx2 = zzzjVar.zzx(i6);
                    int i32 = zzzv.zza;
                    int size8 = list13.size();
                    if (size8 == 0) {
                        i3 = 0;
                    } else {
                        int iZzy = 0;
                        for (int i33 = 0; i33 < size8; i33++) {
                            iZzy += zzuq.zzy(i8, (zzzg) list13.get(i33), zzztVarZzx2);
                        }
                        i3 = iZzy;
                    }
                    iZ += i3;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    zzza zzzaVar = (zzza) unsafe.getObject(obj2, j2);
                    if (!zzzaVar.isEmpty()) {
                        Iterator it = zzzaVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 51:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzE(zzv(obj2, j2)), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzE(zzv(obj2, j2)), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzz(zzp(obj2, j2)), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 56:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 1, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        int i34 = i8 << 3;
                        Object object2 = unsafe.getObject(obj2, j2);
                        if (object2 instanceof zzud) {
                            int i35 = zzuq.zzf;
                            int iZzd7 = ((zzud) object2).zzd();
                            iZ = com.google.android.gms.internal.ads.a.z(i34, zzuq.zzD(iZzd7) + iZzd7, iZ);
                        } else {
                            iZ = com.google.android.gms.internal.ads.a.z(i34, zzuq.zzC((String) object2), iZ);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZzd = zzzv.zzh(i8, unsafe.getObject(obj2, j2), zzzjVar.zzx(i6));
                        iZ += iZzd;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        zzud zzudVar2 = (zzud) unsafe.getObject(obj2, j2);
                        int i36 = zzuq.zzf;
                        int iZzd8 = zzudVar2.zzd();
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzD(iZzd8) + iZzd8, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzD(zzp(obj2, j2)), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, zzuq.zzz(zzp(obj2, j2)), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 4, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ = com.google.android.gms.internal.ads.a.z(i8 << 3, 8, iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        int iZzp = zzp(obj2, j2);
                        iZ = com.google.android.gms.internal.ads.a.z((iZzp >> 31) ^ (iZzp + iZzp), zzuq.zzD(i8 << 3), iZ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        long jZzv = zzv(obj2, j2);
                        iZze = zzuq.zzD(i8 << 3);
                        iZzE = zzuq.zzE((jZzv >> 63) ^ (jZzv + jZzv));
                        iZ += iZzE + iZze;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (zzzjVar.zzR(obj2, i8, i6)) {
                        iZ += zzuq.zzy(i8, (zzzg) unsafe.getObject(obj2, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                default:
                    i6 += 3;
                    i4 = 1048575;
                    break;
            }
        }
        int iZzb2 = 0;
        zzaak zzaakVar = zzzjVar.zzn;
        int iZza2 = iZ + zzaakVar.zza(zzaakVar.zzd(obj2));
        if (!zzzjVar.zzh) {
            return iZza2;
        }
        zzxk zzxkVarZzb = zzzjVar.zzo.zzb(obj2);
        int i37 = 0;
        while (true) {
            int iZzb3 = zzxkVarZzb.zza.zzb();
            zzaag zzaagVar = zzxkVarZzb.zza;
            if (i37 >= iZzb3) {
                for (Map.Entry entry2 : zzaagVar.zzc()) {
                    iZzb2 += zzxk.zzb((zzxj) entry2.getKey(), entry2.getValue());
                }
                return iZza2 + iZzb2;
            }
            Map.Entry entryZzg = zzaagVar.zzg(i37);
            iZzb2 += zzxk.zzb((zzxj) entryZzg.getKey(), entryZzg.getValue());
            i37++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzt
    public final int zzb(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int iZzc;
        int i4;
        int i5 = 0;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int iZzu = zzu(i6);
            int[] iArr = this.zzc;
            int i7 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i8 = iArr[i6];
            long j2 = i7;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i2 = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzaau.zza(obj, j2));
                    byte[] bArr = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 1:
                    i3 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzaau.zzb(obj, j2));
                    i5 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzaau.zzd(obj, j2);
                    byte[] bArr2 = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 3:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzaau.zzd(obj, j2);
                    byte[] bArr3 = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 4:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 5:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzaau.zzd(obj, j2);
                    byte[] bArr4 = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 6:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 7:
                    i3 = i5 * 53;
                    iFloatToIntBits = zzye.zza(zzaau.zzw(obj, j2));
                    i5 = iFloatToIntBits + i3;
                    break;
                case 8:
                    i3 = i5 * 53;
                    iFloatToIntBits = ((String) zzaau.zzf(obj, j2)).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i4 = i5 * 53;
                    Object objZzf = zzaau.zzf(obj, j2);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i5 = i4 + iHashCode;
                    break;
                case 10:
                    i3 = i5 * 53;
                    iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 12:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 13:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 14:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzaau.zzd(obj, j2);
                    byte[] bArr5 = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 15:
                    i2 = i5 * 53;
                    iZzc = zzaau.zzc(obj, j2);
                    i5 = i2 + iZzc;
                    break;
                case 16:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzaau.zzd(obj, j2);
                    byte[] bArr6 = zzye.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iZzc;
                    break;
                case 17:
                    i4 = i5 * 53;
                    Object objZzf2 = zzaau.zzf(obj, j2);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i5 = i4 + iHashCode;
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
                    i3 = i5 * 53;
                    iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i5 * 53;
                    iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j2));
                        byte[] bArr7 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 52:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j2));
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr8 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 54:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr9 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 55:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case 56:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr10 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 57:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case 58:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = zzye.zza(zzS(obj, j2));
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 59:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = ((String) zzaau.zzf(obj, j2)).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case 64:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case 65:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr11 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 66:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        iZzc = zzp(obj, j2);
                        i5 = i2 + iZzc;
                    }
                    break;
                case 67:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = zzv(obj, j2);
                        byte[] bArr12 = zzye.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iZzc;
                    }
                    break;
                case 68:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = zzaau.zzf(obj, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzn.zzd(obj).hashCode() + (i5 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzo.zzb(obj).zza.hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38341. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.android.gms.internal.gtm.zztp r36) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzzj.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.gtm.zztp):int");
    }

    @Override // com.google.android.gms.internal.gtm.zzzt
    public final Object zze() {
        return ((zzxv) this.zzg).zzad();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzzt
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzxv) {
                zzxv zzxvVar = (zzxv) obj;
                zzxvVar.zzao(Integer.MAX_VALUE);
                zzxvVar.zzb = 0;
                zzxvVar.zzam();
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
                                this.zzm.zzb(obj, j2);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzza) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i2], i2)) {
                        zzx(i2).zzf(zzb.getObject(obj, j2));
                    }
                } else if (zzN(obj, i2)) {
                    zzx(i2).zzf(zzb.getObject(obj, j2));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzt
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzu = zzu(i2);
            int i3 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i2)) {
                        zzaau.zzo(obj, j2, zzaau.zza(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i2)) {
                        zzaau.zzp(obj, j2, zzaau.zzb(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i2)) {
                        zzaau.zzr(obj, j2, zzaau.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i2)) {
                        zzaau.zzr(obj, j2, zzaau.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i2)) {
                        zzaau.zzr(obj, j2, zzaau.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i2)) {
                        zzaau.zzm(obj, j2, zzaau.zzw(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i2)) {
                        zzaau.zzs(obj, j2, zzaau.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i2);
                    break;
                case 10:
                    if (zzN(obj2, i2)) {
                        zzaau.zzs(obj, j2, zzaau.zzf(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i2)) {
                        zzaau.zzr(obj, j2, zzaau.zzd(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i2)) {
                        zzaau.zzq(obj, j2, zzaau.zzc(obj2, j2));
                        zzH(obj, i2);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i2)) {
                        zzaau.zzr(obj, j2, zzaau.zzd(obj2, j2));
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
                    this.zzm.zzc(obj, obj2, j2);
                    break;
                case 50:
                    int i5 = zzzv.zza;
                    zzaau.zzs(obj, j2, zzzb.zzb(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2)));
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
                        zzaau.zzs(obj, j2, zzaau.zzf(obj2, j2));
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
                        zzaau.zzs(obj, j2, zzaau.zzf(obj2, j2));
                        zzI(obj, i4, i2);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i2);
                    break;
            }
        }
        zzzv.zzr(this.zzn, obj, obj2);
        if (this.zzh) {
            zzzv.zzq(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:195:0x0651 A[Catch: all -> 0x0679, TryCatch #7 {all -> 0x0679, blocks: (B:86:0x0115, B:193:0x064c, B:195:0x0651, B:196:0x0655, B:87:0x0127, B:88:0x013c, B:89:0x0151, B:90:0x0166, B:91:0x017b, B:93:0x0187, B:96:0x018e, B:97:0x0194, B:98:0x01a2, B:99:0x01b7, B:100:0x01c8, B:101:0x01dc, B:102:0x01e6, B:103:0x01fb, B:104:0x0210, B:105:0x0225, B:106:0x023a, B:107:0x024f, B:108:0x0264, B:109:0x0279, B:110:0x028e, B:112:0x02a0, B:114:0x02a6, B:116:0x02c1, B:117:0x02c5, B:115:0x02b6, B:118:0x02c6, B:119:0x02da, B:120:0x02ea, B:121:0x02fa, B:122:0x030a, B:123:0x031a, B:132:0x0340, B:133:0x034e, B:134:0x035e, B:135:0x036e, B:136:0x037e, B:137:0x038e, B:138:0x039e, B:139:0x03ae, B:140:0x03be, B:141:0x03ce, B:142:0x03de, B:143:0x03ee, B:144:0x03fe, B:145:0x040e, B:150:0x042c, B:151:0x043a, B:152:0x044a, B:153:0x045e, B:157:0x046b, B:158:0x0478, B:159:0x0488, B:160:0x0498, B:161:0x04a8, B:162:0x04b8, B:163:0x04c8, B:164:0x04d8, B:165:0x04e8, B:166:0x04f8, B:167:0x0508, B:168:0x051c, B:169:0x052d, B:170:0x053e, B:171:0x054f, B:172:0x0560, B:174:0x056c, B:177:0x0573, B:179:0x057d, B:180:0x0588, B:181:0x0599, B:182:0x05aa, B:183:0x05be, B:184:0x05c8, B:185:0x05d9, B:186:0x05ea, B:187:0x05fa, B:188:0x060a, B:189:0x061a, B:190:0x062a, B:191:0x063a), top: B:222:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0661 A[LOOP:2: B:199:0x065d->B:201:0x0661, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0673  */
    /* JADX WARN: Code duplicated, block: B:206:0x0677  */
    /* JADX WARN: Code duplicated, block: B:214:0x0688 A[LOOP:3: B:212:0x0684->B:214:0x0688, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0699  */
    /* JADX WARN: Code duplicated, block: B:323:0x065b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzzt
    public final void zzh(Object obj, zzzs zzzsVar, zzxf zzxfVar) throws Throwable {
        Object obj2;
        Object objZzc;
        int i2;
        Object obj3;
        zzaak zzaakVar;
        Object obj4;
        zzxg zzxgVar;
        zzxf zzxfVar2;
        Object obj5;
        int i3;
        Object obj6;
        Object objZzo;
        zzxf zzxfVar3 = zzxfVar;
        zzxfVar3.getClass();
        zzD(obj);
        zzaak zzaakVar2 = this.zzn;
        zzxg zzxgVar2 = this.zzo;
        Throwable th = null;
        Object objZze = null;
        zzxk zzxkVarZzc = null;
        while (true) {
            try {
                int iZzc = zzzsVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    zzxgVar = zzxgVar2;
                    zzxfVar2 = zzxfVar3;
                    objZzc = objZze;
                    zzaakVar = zzaakVar2;
                    obj4 = obj;
                    try {
                        int iZzu = zzu(iZzq);
                        try {
                            try {
                                switch (zzt(iZzu)) {
                                    case 0:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzo(obj4, iZzu & 1048575, zzzsVar.zza());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 1:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzp(obj4, iZzu & 1048575, zzzsVar.zzb());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 2:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzr(obj4, iZzu & 1048575, zzzsVar.zzl());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 3:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzr(obj4, iZzu & 1048575, zzzsVar.zzo());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 4:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzq(obj4, iZzu & 1048575, zzzsVar.zzg());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 5:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzr(obj4, iZzu & 1048575, zzzsVar.zzk());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 6:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzq(obj4, iZzu & 1048575, zzzsVar.zzf());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 7:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzm(obj4, iZzu & 1048575, zzzsVar.zzP());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 8:
                                        zzaakVar2 = zzaakVar;
                                        zzG(obj4, iZzu, zzzsVar);
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 9:
                                        zzaakVar2 = zzaakVar;
                                        zzzg zzzgVar = (zzzg) zzA(obj4, iZzq);
                                        zzzsVar.zzw(zzzgVar, zzx(iZzq), zzxfVar2);
                                        zzJ(obj4, iZzq, zzzgVar);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 10:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, zzzsVar.zzp());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 11:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzq(obj4, iZzu & 1048575, zzzsVar.zzj());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 12:
                                        zzaakVar2 = zzaakVar;
                                        int iZze = zzzsVar.zze();
                                        zzxz zzxzVarZzw = zzw(iZzq);
                                        if (zzxzVarZzw == null || zzxzVarZzw.zza(iZze)) {
                                            zzaau.zzq(obj4, iZzu & 1048575, iZze);
                                            zzH(obj4, iZzq);
                                            objZze = objZzc;
                                        } else {
                                            objZze = zzzv.zzp(obj4, iZzc, iZze, objZzc, zzaakVar2);
                                        }
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 13:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzq(obj4, iZzu & 1048575, zzzsVar.zzh());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 14:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzr(obj4, iZzu & 1048575, zzzsVar.zzm());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 15:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzq(obj4, iZzu & 1048575, zzzsVar.zzi());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 16:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzr(obj4, iZzu & 1048575, zzzsVar.zzn());
                                        zzH(obj4, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 17:
                                        zzaakVar2 = zzaakVar;
                                        zzzg zzzgVar2 = (zzzg) zzA(obj4, iZzq);
                                        zzzsVar.zzv(zzzgVar2, zzx(iZzq), zzxfVar2);
                                        zzJ(obj4, iZzq, zzzgVar2);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 18:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzz(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzD(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 20:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzG(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 21:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzO(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 22:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzF(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 23:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzC(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 24:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzB(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 25:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzx(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 26:
                                        zzaakVar2 = zzaakVar;
                                        boolean zZzM = zzM(iZzu);
                                        zzyu zzyuVar = this.zzm;
                                        if (zZzM) {
                                            ((zzuk) zzzsVar).zzM(zzyuVar.zza(obj4, iZzu & 1048575), true);
                                        } else {
                                            ((zzuk) zzzsVar).zzM(zzyuVar.zza(obj4, iZzu & 1048575), false);
                                        }
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzH(this.zzm.zza(obj4, iZzu & 1048575), zzx(iZzq), zzxfVar2);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 28:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzy(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 29:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzN(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 30:
                                        List listZza = this.zzm.zza(obj4, iZzu & 1048575);
                                        zzzsVar.zzA(listZza);
                                        objZzo = zzzv.zzo(obj4, iZzc, listZza, zzw(iZzq), objZzc, zzaakVar);
                                        zzaakVar2 = zzaakVar;
                                        objZze = objZzo;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        break;
                                    case 31:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzI(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 32:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzJ(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 33:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzK(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 34:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzL(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzz(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 36:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzD(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 37:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzG(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 38:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzO(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 39:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzF(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 40:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzC(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzB(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 42:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzx(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 43:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzN(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 44:
                                        obj5 = obj4;
                                        List listZza2 = this.zzm.zza(obj5, iZzu & 1048575);
                                        zzzsVar.zzA(listZza2);
                                        zzaakVar = zzaakVar;
                                        try {
                                            objZzo = zzzv.zzo(obj5, iZzc, listZza2, zzw(iZzq), objZzc, zzaakVar);
                                            zzaakVar2 = zzaakVar;
                                            objZze = objZzo;
                                            zzxfVar3 = zzxfVar2;
                                            zzxgVar2 = zzxgVar;
                                        } catch (zzyf unused) {
                                            objZzc = objZzc;
                                            zzaakVar2 = zzaakVar;
                                            zzaakVar2.zzq(zzzsVar);
                                            if (objZzc == null) {
                                                objZzc = zzaakVar2.zzc(obj5);
                                            }
                                            if (!zzaakVar2.zzp(objZzc, zzzsVar)) {
                                                i3 = this.zzk;
                                                while (i3 < this.zzl) {
                                                    Object obj7 = obj5;
                                                    zzy(obj7, this.zzj[i3], objZzc, zzaakVar2, obj);
                                                    i3++;
                                                    obj5 = obj7;
                                                }
                                                obj6 = obj5;
                                                if (objZzc != null) {
                                                    zzaakVar2.zzn(obj6, objZzc);
                                                    return;
                                                }
                                                return;
                                            }
                                            objZze = objZzc;
                                            zzxfVar3 = zzxfVar2;
                                            zzxgVar2 = zzxgVar;
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objZzc = objZzc;
                                            zzaakVar2 = zzaakVar;
                                            obj2 = obj5;
                                            for (i2 = this.zzk; i2 < this.zzl; i2++) {
                                                zzy(obj2, this.zzj[i2], objZzc, zzaakVar2, obj);
                                            }
                                            obj3 = obj2;
                                            if (objZzc != null) {
                                                zzaakVar2.zzn(obj3, objZzc);
                                            }
                                            throw th;
                                        }
                                        break;
                                    case 45:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzI(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 46:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzJ(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 47:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzK(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzL(this.zzm.zza(obj4, iZzu & 1048575));
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 49:
                                        zzaakVar2 = zzaakVar;
                                        zzzsVar.zzE(this.zzm.zza(obj4, iZzu & 1048575), zzx(iZzq), zzxfVar2);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 50:
                                        obj5 = obj4;
                                        zzaakVar2 = zzaakVar;
                                        Object objZzz = zzz(iZzq);
                                        long jZzu = zzu(iZzq) & 1048575;
                                        Object objZzf = zzaau.zzf(obj5, jZzu);
                                        if (objZzf == null) {
                                            objZzf = zzza.zza().zzb();
                                            zzaau.zzs(obj5, jZzu, objZzf);
                                        } else if (zzzb.zza(objZzf)) {
                                            Object objZzb = zzza.zza().zzb();
                                            zzzb.zzb(objZzb, objZzf);
                                            zzaau.zzs(obj5, jZzu, objZzb);
                                            objZzf = objZzb;
                                        }
                                        throw th;
                                    case 51:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Double.valueOf(zzzsVar.zza()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 52:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Float.valueOf(zzzsVar.zzb()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 53:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Long.valueOf(zzzsVar.zzl()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 54:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Long.valueOf(zzzsVar.zzo()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 55:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzzsVar.zzg()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 56:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Long.valueOf(zzzsVar.zzk()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 57:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzzsVar.zzf()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 58:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Boolean.valueOf(zzzsVar.zzP()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 59:
                                        zzaakVar2 = zzaakVar;
                                        zzG(obj4, iZzu, zzzsVar);
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                        zzaakVar2 = zzaakVar;
                                        zzzg zzzgVar3 = (zzzg) zzB(obj4, iZzc, iZzq);
                                        zzzsVar.zzw(zzzgVar3, zzx(iZzq), zzxfVar2);
                                        zzK(obj4, iZzc, iZzq, zzzgVar3);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 61:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, zzzsVar.zzp());
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 62:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzzsVar.zzj()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                                        zzaakVar2 = zzaakVar;
                                        int iZze2 = zzzsVar.zze();
                                        zzxz zzxzVarZzw2 = zzw(iZzq);
                                        if (zzxzVarZzw2 != null && !zzxzVarZzw2.zza(iZze2)) {
                                            objZze = zzzv.zzp(obj4, iZzc, iZze2, objZzc, zzaakVar2);
                                            zzxfVar3 = zzxfVar2;
                                            zzxgVar2 = zzxgVar;
                                        }
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(iZze2));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 64:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzzsVar.zzh()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 65:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Long.valueOf(zzzsVar.zzm()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 66:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzzsVar.zzi()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 67:
                                        zzaakVar2 = zzaakVar;
                                        zzaau.zzs(obj4, iZzu & 1048575, Long.valueOf(zzzsVar.zzn()));
                                        zzI(obj4, iZzc, iZzq);
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        zzxgVar2 = zzxgVar;
                                        th = null;
                                        break;
                                    case 68:
                                        obj5 = obj4;
                                        zzaakVar2 = zzaakVar;
                                        try {
                                            try {
                                                zzzg zzzgVar4 = (zzzg) zzB(obj5, iZzc, iZzq);
                                                zzzsVar.zzv(zzzgVar4, zzx(iZzq), zzxfVar2);
                                                zzK(obj5, iZzc, iZzq, zzzgVar4);
                                            } catch (zzyf unused2) {
                                                zzaakVar2.zzq(zzzsVar);
                                                if (objZzc == null) {
                                                    objZzc = zzaakVar2.zzc(obj5);
                                                }
                                                if (!zzaakVar2.zzp(objZzc, zzzsVar)) {
                                                    i3 = this.zzk;
                                                    while (i3 < this.zzl) {
                                                        Object obj8 = obj5;
                                                        zzy(obj8, this.zzj[i3], objZzc, zzaakVar2, obj);
                                                        i3++;
                                                        obj5 = obj8;
                                                    }
                                                    obj6 = obj5;
                                                    if (objZzc != null) {
                                                        zzaakVar2.zzn(obj6, objZzc);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            objZze = objZzc;
                                            zzxfVar3 = zzxfVar2;
                                            zzxgVar2 = zzxgVar;
                                            th = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj2 = obj5;
                                            while (i2 < this.zzl) {
                                                zzy(obj2, this.zzj[i2], objZzc, zzaakVar2, obj);
                                            }
                                            obj3 = obj2;
                                            if (objZzc != null) {
                                                zzaakVar2.zzn(obj3, objZzc);
                                            }
                                            throw th;
                                        }
                                        break;
                                    default:
                                        if (objZzc == null) {
                                            objZzc = zzaakVar.zzc(obj4);
                                        }
                                        if (!zzaakVar.zzp(objZzc, zzzsVar)) {
                                            int i4 = this.zzk;
                                            while (i4 < this.zzl) {
                                                zzaak zzaakVar3 = zzaakVar;
                                                Object obj9 = obj4;
                                                zzy(obj9, this.zzj[i4], objZzc, zzaakVar3, obj);
                                                i4++;
                                                zzaakVar = zzaakVar3;
                                                obj4 = obj9;
                                            }
                                            Object obj10 = obj4;
                                            zzaak zzaakVar4 = zzaakVar;
                                            if (objZzc != null) {
                                                zzaakVar4.zzn(obj10, objZzc);
                                                return;
                                            }
                                            return;
                                        }
                                        zzaakVar2 = zzaakVar;
                                        zzxgVar2 = zzxgVar;
                                        objZze = objZzc;
                                        zzxfVar3 = zzxfVar2;
                                        break;
                                        break;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj5 = obj4;
                            }
                        } catch (zzyf unused3) {
                            obj5 = obj4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = obj4;
                        zzaakVar2 = zzaakVar;
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                            Object obj11 = objZze;
                            zzy(obj, this.zzj[i5], obj11, zzaakVar2, obj);
                            objZze = obj11;
                        }
                        if (objZze != null) {
                            zzaakVar2.zzn(obj, objZze);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZzd = !this.zzh ? th : zzxgVar2.zzd(zzxfVar3, this.zzg, iZzc);
                        if (objZzd != null) {
                            if (zzxkVarZzc == null) {
                                try {
                                    zzxkVarZzc = zzxgVar2.zzc(obj);
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj2 = obj;
                                    objZzc = objZze;
                                }
                            }
                            zzxk zzxkVar = zzxkVarZzc;
                            zzaak zzaakVar5 = zzaakVar2;
                            try {
                                objZze = zzxgVar2.zze(obj, zzzsVar, objZzd, zzxfVar3, zzxkVar, objZze, zzaakVar5);
                                zzxkVarZzc = zzxkVar;
                                zzaakVar2 = zzaakVar5;
                                zzxgVar = zzxgVar2;
                                zzxfVar2 = zzxfVar3;
                                zzxfVar3 = zzxfVar2;
                                zzxgVar2 = zzxgVar;
                            } catch (Throwable th7) {
                                th = th7;
                                obj2 = obj;
                                objZzc = objZze;
                                zzaakVar2 = zzaakVar5;
                            }
                        } else {
                            zzxgVar = zzxgVar2;
                            obj2 = obj;
                            zzxfVar2 = zzxfVar3;
                            objZzc = objZze;
                            try {
                                zzaakVar2.zzq(zzzsVar);
                                if (objZzc == null) {
                                    try {
                                        objZzc = zzaakVar2.zzc(obj2);
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                }
                                if (!zzaakVar2.zzp(objZzc, zzzsVar)) {
                                    int i6 = this.zzk;
                                    while (i6 < this.zzl) {
                                        zzy(obj2, this.zzj[i6], objZzc, zzaakVar2, obj);
                                        i6++;
                                        zzaakVar2 = zzaakVar2;
                                    }
                                    zzaak zzaakVar6 = zzaakVar2;
                                    if (objZzc != null) {
                                        zzaakVar6.zzn(obj2, objZzc);
                                        return;
                                    }
                                    return;
                                }
                                zzaakVar = zzaakVar2;
                                zzaakVar2 = zzaakVar;
                                zzxgVar2 = zzxgVar;
                                objZze = objZzc;
                                zzxfVar3 = zzxfVar2;
                            } catch (Throwable th9) {
                                th = th9;
                                zzaakVar = zzaakVar2;
                                zzaakVar2 = zzaakVar;
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        objZzc = objZze;
                        zzaakVar = zzaakVar2;
                        obj4 = obj;
                        obj2 = obj4;
                        zzaakVar2 = zzaakVar;
                        while (i2 < this.zzl) {
                            zzy(obj2, this.zzj[i2], objZzc, zzaakVar2, obj);
                        }
                        obj3 = obj2;
                        if (objZzc != null) {
                            zzaakVar2.zzn(obj3, objZzc);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th11) {
                th = th11;
                obj2 = obj;
            }
            while (i2 < this.zzl) {
                zzy(obj2, this.zzj[i2], objZzc, zzaakVar2, obj);
            }
            obj3 = obj2;
            if (objZzc != null) {
                zzaakVar2.zzn(obj3, objZzc);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzt
    public final void zzi(Object obj, byte[] bArr, int i2, int i3, zztp zztpVar) throws IOException {
        zzc(obj, bArr, i2, i3, 0, zztpVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzzt
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzt;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzu = zzu(i2);
            long j2 = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i2) || Double.doubleToLongBits(zzaau.zza(obj, j2)) != Double.doubleToLongBits(zzaau.zza(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i2) || Float.floatToIntBits(zzaau.zzb(obj, j2)) != Float.floatToIntBits(zzaau.zzb(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i2) || zzaau.zzd(obj, j2) != zzaau.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i2) || zzaau.zzd(obj, j2) != zzaau.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i2) || zzaau.zzd(obj, j2) != zzaau.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i2) || zzaau.zzw(obj, j2) != zzaau.zzw(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i2) || !zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i2) || !zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i2) || !zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i2) || zzaau.zzd(obj, j2) != zzaau.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i2) || zzaau.zzc(obj, j2) != zzaau.zzc(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i2) || zzaau.zzd(obj, j2) != zzaau.zzd(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i2) || !zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2))) {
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
                    zZzt = zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2));
                    break;
                case 50:
                    zZzt = zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2));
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
                    if (zzaau.zzc(obj, jZzr) != zzaau.zzc(obj2, jZzr) || !zzzv.zzt(zzaau.zzf(obj, j2), zzaau.zzf(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzt) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzzt
    public final boolean zzk(Object obj) {
        int i2;
        int i3;
        List list;
        zzzt zzztVarZzx;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i5 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i5];
            int i9 = iArr2[i8];
            int iZzu = this.zzu(i8);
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
            zzzj<T> zzzjVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzu) != 0 && !zzzjVar.zzO(obj2, i8, i2, i3, i12)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzzjVar.zzO(obj2, i8, i2, i3, i12) && !zzP(obj2, iZzu, zzzjVar.zzx(i8))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzaau.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzztVarZzx = zzzjVar.zzx(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzztVarZzx.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzzjVar.zzR(obj2, i9, i8) && !zzP(obj2, iZzu, zzzjVar.zzx(i8))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzaau.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzztVarZzx = zzzjVar.zzx(i8);
                    while (i4 < list.size()) {
                        if (!zzztVarZzx.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzza) zzaau.zzf(obj2, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            this = zzzjVar;
            obj = obj2;
            i7 = i2;
            i6 = i3;
        }
        zzzj<T> zzzjVar2 = this;
        return !zzzjVar2.zzh || zzzjVar2.zzo.zzb(obj).zzm();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzzt
    public final void zzm(Object obj, zzur zzurVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i2;
        int i3;
        int i4;
        int i5;
        zzzj<T> zzzjVar = this;
        if (zzzjVar.zzh) {
            zzxk zzxkVarZzb = zzzjVar.zzo.zzb(obj);
            if (zzxkVarZzb.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzg = zzxkVarZzb.zzg();
                entry = (Map.Entry) itZzg.next();
                it = itZzg;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zzzjVar.zzc;
        Unsafe unsafe = zzb;
        int i6 = 0;
        int i7 = 1048575;
        int i8 = 0;
        while (i6 < iArr.length) {
            int iZzu = zzzjVar.zzu(i6);
            int[] iArr2 = zzzjVar.zzc;
            int iZzt = zzt(iZzu);
            int i9 = iArr2[i6];
            if (iZzt <= 17) {
                int i10 = iArr2[i6 + 2];
                int i11 = i10 & 1048575;
                if (i11 != i7) {
                    i2 = 1;
                    i8 = i11 == 1048575 ? 0 : unsafe.getInt(obj, i11);
                    i7 = i11;
                } else {
                    i2 = 1;
                }
                i3 = i7;
                i4 = i8;
                i5 = i2 << (i10 >>> 20);
            } else {
                i2 = 1;
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            while (entry != null && zzzjVar.zzo.zza(entry) <= i9) {
                zzzjVar.zzo.zzj(zzurVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j2 = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzf(i9, zzaau.zza(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 1:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzo(i9, zzaau.zzb(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 2:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzt(i9, unsafe.getLong(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 3:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzK(i9, unsafe.getLong(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 4:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzr(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 5:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzm(i9, unsafe.getLong(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 6:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzk(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 7:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzb(i9, zzaau.zzw(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 8:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzT(i9, unsafe.getObject(obj, j2), zzurVar);
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 9:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzv(i9, unsafe.getObject(obj, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 10:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzd(i9, (zzud) unsafe.getObject(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 11:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzI(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 12:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzi(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 13:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzx(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 14:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzz(i9, unsafe.getLong(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 15:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzB(i9, unsafe.getInt(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 16:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzD(i9, unsafe.getLong(obj, j2));
                    }
                    zzzjVar = this;
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 17:
                    if (zzzjVar.zzO(obj, i6, i3, i4, i5)) {
                        zzurVar.zzq(i9, unsafe.getObject(obj, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 18:
                    zzzv.zzw(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    zzzv.zzA(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 20:
                    zzzv.zzD(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 21:
                    zzzv.zzL(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 22:
                    zzzv.zzC(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 23:
                    zzzv.zzz(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 24:
                    zzzv.zzy(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 25:
                    zzzv.zzu(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 26:
                    zzzv.zzJ(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    zzzv.zzE(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, zzzjVar.zzx(i6));
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 28:
                    zzzv.zzv(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 29:
                    zzzv.zzK(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 30:
                    zzzv.zzx(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 31:
                    zzzv.zzF(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 32:
                    zzzv.zzG(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 33:
                    zzzv.zzH(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 34:
                    zzzv.zzI(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, false);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    zzzv.zzw(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 36:
                    zzzv.zzA(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 37:
                    zzzv.zzD(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 38:
                    zzzv.zzL(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 39:
                    zzzv.zzC(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 40:
                    zzzv.zzz(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    zzzv.zzy(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 42:
                    zzzv.zzu(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 43:
                    zzzv.zzK(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 44:
                    zzzv.zzx(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 45:
                    zzzv.zzF(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 46:
                    zzzv.zzG(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 47:
                    zzzv.zzH(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    zzzv.zzI(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, i2);
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 49:
                    zzzv.zzB(zzzjVar.zzc[i6], (List) unsafe.getObject(obj, j2), zzurVar, zzzjVar.zzx(i6));
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        throw null;
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 51:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzf(i9, zzn(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 52:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzo(i9, zzo(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 53:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzt(i9, zzv(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 54:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzK(i9, zzv(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 55:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzr(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 56:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzm(i9, zzv(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 57:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzk(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 58:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzb(i9, zzS(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 59:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzT(i9, unsafe.getObject(obj, j2), zzurVar);
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzv(i9, unsafe.getObject(obj, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 61:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzd(i9, (zzud) unsafe.getObject(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 62:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzI(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzi(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 64:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzx(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 65:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzz(i9, zzv(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 66:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzB(i9, zzp(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 67:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzD(i9, zzv(obj, j2));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                case 68:
                    if (zzzjVar.zzR(obj, i9, i6)) {
                        zzurVar.zzq(i9, unsafe.getObject(obj, j2), zzzjVar.zzx(i6));
                    }
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
                default:
                    i6 += 3;
                    i8 = i4;
                    i7 = i3;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            zzzjVar.zzo.zzj(zzurVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zzaak zzaakVar = zzzjVar.zzn;
        zzaakVar.zzs(zzaakVar.zzd(obj), zzurVar);
    }
}
