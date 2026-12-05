package com.google.android.gms.internal.measurement;

import com.appsflyer.attribution.RequestError;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.internal.c;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import defpackage.e;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.io.a;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzmp<T> implements zznd<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzny.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzml zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzmt zzn;
    private final zzlv zzo;
    private final zznx<?, ?> zzp;
    private final zzkr<?> zzq;
    private final zzme zzr;

    private zzmp(int[] iArr, Object[] objArr, int i2, int i3, zzml zzmlVar, boolean z, int[] iArr2, int i4, int i5, zzmt zzmtVar, zzlv zzlvVar, zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzme zzmeVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzmlVar instanceof zzlc;
        this.zzh = zzkrVar != null && zzkrVar.zza(zzmlVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i4;
        this.zzm = i5;
        this.zzn = zzmtVar;
        this.zzo = zzlvVar;
        this.zzp = zznxVar;
        this.zzq = zzkrVar;
        this.zzg = zzmlVar;
        this.zzr = zzmeVar;
    }

    private final boolean zzc(T t, int i2) {
        int iZzb = zzb(i2);
        long j2 = iZzb & 1048575;
        if (j2 != 1048575) {
            return ((1 << (iZzb >>> 20)) & zzny.zzc(t, j2)) != 0;
        }
        int iZzc = zzc(i2);
        long j3 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzny.zza(t, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzny.zzb(t, j3)) != 0;
            case 2:
                return zzny.zzd(t, j3) != 0;
            case 3:
                return zzny.zzd(t, j3) != 0;
            case 4:
                return zzny.zzc(t, j3) != 0;
            case 5:
                return zzny.zzd(t, j3) != 0;
            case 6:
                return zzny.zzc(t, j3) != 0;
            case 7:
                return zzny.zzh(t, j3);
            case 8:
                Object objZze = zzny.zze(t, j3);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzjs) {
                    return !zzjs.zza.equals(objZze);
                }
                a.w();
                return false;
            case 9:
                return zzny.zze(t, j3) != null;
            case 10:
                return !zzjs.zza.equals(zzny.zze(t, j3));
            case 11:
                return zzny.zzc(t, j3) != 0;
            case 12:
                return zzny.zzc(t, j3) != 0;
            case 13:
                return zzny.zzc(t, j3) != 0;
            case 14:
                return zzny.zzd(t, j3) != 0;
            case 15:
                return zzny.zzc(t, j3) != 0;
            case 16:
                return zzny.zzd(t, j3) != 0;
            case 17:
                return zzny.zze(t, j3) != null;
            default:
                a.w();
                return false;
        }
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        c.t("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzlc) {
            return ((zzlc) obj).zzco();
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.measurement.zzjn r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmp.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzjn):int");
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zzb(T t) {
        int i2;
        int iZza;
        int i3;
        int iZzc;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzc2 = zzc(i5);
            int i6 = this.zzc[i5];
            long j2 = 1048575 & iZzc2;
            int iHashCode = 37;
            switch ((iZzc2 & 267386880) >>> 20) {
                case 0:
                    i2 = i4 * 53;
                    iZza = zzle.zza(Double.doubleToLongBits(zzny.zza(t, j2)));
                    i4 = iZza + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iZza = Float.floatToIntBits(zzny.zzb(t, j2));
                    i4 = iZza + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzd(t, j2));
                    i4 = iZza + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzd(t, j2));
                    i4 = iZza + i2;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzd(t, j2));
                    i4 = iZza + i2;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzh(t, j2));
                    i4 = iZza + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iZza = ((String) zzny.zze(t, j2)).hashCode();
                    i4 = iZza + i2;
                    break;
                case 9:
                    Object objZze = zzny.zze(t, j2);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iZza = zzny.zze(t, j2).hashCode();
                    i4 = iZza + i2;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzd(t, j2));
                    i4 = iZza + i2;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZzc = zzny.zzc(t, j2);
                    i4 = i3 + iZzc;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iZza = zzle.zza(zzny.zzd(t, j2));
                    i4 = iZza + i2;
                    break;
                case 17:
                    Object objZze2 = zzny.zze(t, j2);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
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
                    iZza = zzny.zze(t, j2).hashCode();
                    i4 = iZza + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iZza = zzny.zze(t, j2).hashCode();
                    i4 = iZza + i2;
                    break;
                case 51:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(Double.doubleToLongBits(zza(t, j2)));
                        i4 = iZza + i2;
                    }
                    break;
                case 52:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 53:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zzd(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 54:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zzd(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 55:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 56:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zzd(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 57:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 58:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zze(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 59:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = ((String) zzny.zze(t, j2)).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzny.zze(t, j2).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case 61:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzny.zze(t, j2).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
                case 62:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 64:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 65:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zzd(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 66:
                    if (zzc(t, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzc(t, j2);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 67:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzle.zza(zzd(t, j2));
                        i4 = iZza + i2;
                    }
                    break;
                case 68:
                    if (zzc(t, i6, i5)) {
                        i2 = i4 * 53;
                        iZza = zzny.zze(t, j2).hashCode();
                        i4 = iZza + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzp.zzd(t).hashCode() + (i4 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zzd(T t) {
        if (zzg(t)) {
            if (t instanceof zzlc) {
                zzlc zzlcVar = (zzlc) t;
                zzlcVar.zzc(Integer.MAX_VALUE);
                zzlcVar.zza = 0;
                zzlcVar.zzcm();
            }
            int length = this.zzc.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iZzc = zzc(i2);
                long j2 = 1048575 & iZzc;
                int i3 = (iZzc & 267386880) >>> 20;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 17:
                                if (zzc((Object) t, i2)) {
                                    zze(i2).zzd(zzb.getObject(t, j2));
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
                                this.zzo.zzb(t, j2);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j2);
                                if (object != null) {
                                    unsafe.putObject(t, j2, this.zzr.zzc(object));
                                }
                                break;
                        }
                    } else if (zzc(t, this.zzc[i2], i2)) {
                        zze(i2).zzd(zzb.getObject(t, j2));
                    }
                } else if (zzc((Object) t, i2)) {
                    zze(i2).zzd(zzb.getObject(t, j2));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[LOOP:2: B:53:0x00db->B:58:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.measurement.zznd] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.measurement.zznd] */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zze(T t) {
        int i2;
        int i3;
        zzmp<T> zzmpVar;
        T t2;
        List list;
        ?? Zze;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < this.zzl) {
            int i8 = this.zzk[i6];
            int i9 = this.zzc[i8];
            int iZzc = this.zzc(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i7 = zzb.getInt(t, i11);
                }
                i3 = i7;
                i2 = i11;
            } else {
                i2 = i5;
                i3 = i7;
            }
            if ((268435456 & iZzc) != 0) {
                zzmpVar = this;
                t2 = t;
                if (!zzmpVar.zza(t2, i8, i2, i3, i12)) {
                    return false;
                }
            } else {
                zzmpVar = this;
                t2 = t;
            }
            int i13 = (267386880 & iZzc) >>> 20;
            if (i13 == 9 || i13 == 17) {
                if (zzmpVar.zza(t2, i8, i2, i3, i12) && !zza((Object) t2, iZzc, zzmpVar.zze(i8))) {
                    return false;
                }
            } else if (i13 == 27) {
                list = (List) zzny.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zzmpVar.zze(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!Zze.zze(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (i13 == 60 || i13 == 68) {
                if (zzmpVar.zzc(t2, i9, i8) && !zza((Object) t2, iZzc, zzmpVar.zze(i8))) {
                    return false;
                }
            } else if (i13 == 49) {
                list = (List) zzny.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zzmpVar.zze(i8);
                    while (i4 < list.size()) {
                        if (!Zze.zze(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i13 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = zzmpVar.zzr.zzd(zzny.zze(t2, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (zzmpVar.zzr.zza(zzmpVar.zzf(i8)).zzc.zzb() == zzop.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        Zza = Zza;
                        if (Zza == 0) {
                            Zza = zzmz.zza().zza((Class) obj.getClass());
                        }
                        if (!Zza.zze(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i6++;
            this = zzmpVar;
            t = t2;
            i5 = i2;
            i7 = i3;
        }
        zzmp<T> zzmpVar2 = this;
        return !zzmpVar2.zzh || zzmpVar2.zzq.zza(t).zzg();
    }

    private static boolean zzg(int i2) {
        return (i2 & 536870912) != 0;
    }

    private final Object zzf(int i2) {
        return this.zzd[(i2 / 3) << 1];
    }

    private final zzlg zzd(int i2) {
        return (zzlg) this.zzd[((i2 / 3) << 1) + 1];
    }

    private static <T> long zzd(T t, long j2) {
        return ((Long) zzny.zze(t, j2)).longValue();
    }

    private final int zzc(int i2) {
        return this.zzc[i2 + 1];
    }

    public static zznw zzc(Object obj) {
        zzlc zzlcVar = (zzlc) obj;
        zznw zznwVar = zzlcVar.zzb;
        if (zznwVar != zznw.zzc()) {
            return zznwVar;
        }
        zznw zznwVarZzd = zznw.zzd();
        zzlcVar.zzb = zznwVarZzd;
        return zznwVarZzd;
    }

    private final boolean zzc(T t, T t2, int i2) {
        return zzc((Object) t, i2) == zzc((Object) t2, i2);
    }

    private static <T> int zzc(T t, long j2) {
        return ((Integer) zzny.zze(t, j2)).intValue();
    }

    private final boolean zzc(T t, int i2, int i3) {
        return zzny.zzc(t, (long) (zzb(i3) & 1048575)) == i2;
    }

    private final zznd zze(int i2) {
        int i3 = (i2 / 3) << 1;
        zznd zzndVar = (zznd) this.zzd[i3];
        if (zzndVar != null) {
            return zzndVar;
        }
        zznd<T> zzndVarZza = zzmz.zza().zza((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzndVarZza;
        return zzndVarZza;
    }

    private static <T> boolean zze(T t, long j2) {
        return ((Boolean) zzny.zze(t, j2)).booleanValue();
    }

    private static <T> float zzb(T t, long j2) {
        return ((Float) zzny.zze(t, j2)).floatValue();
    }

    private final int zzb(int i2) {
        return this.zzc[i2 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i2) {
        int i3 = this.zzc[i2];
        if (zzc(t2, i3, i2)) {
            long jZzc = zzc(i2) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zznd zzndVarZze = zze(i2);
                if (!zzc(t, i3, i2)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzndVarZze.zza();
                        zzndVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb(t, i3, i2);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzndVarZze.zza();
                    zzndVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzndVarZze.zza(object2, object);
                return;
            }
            e.f(androidx.activity.a.i(this.zzc[i2], "Source subfield ", " is present but null: ", String.valueOf(t2)));
        }
    }

    private final void zzb(T t, int i2) {
        int iZzb = zzb(i2);
        long j2 = 1048575 & iZzb;
        if (j2 == 1048575) {
            return;
        }
        zzny.zza((Object) t, j2, (1 << (iZzb >>> 20)) | zzny.zzc(t, j2));
    }

    private final void zzb(T t, int i2, int i3) {
        zzny.zza((Object) t, zzb(i3) & 1048575, i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i2 = 0;
        while (true) {
            boolean zZza = true;
            if (i2 < length) {
                int iZzc = zzc(i2);
                long j2 = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i2) || Double.doubleToLongBits(zzny.zza(t, j2)) != Double.doubleToLongBits(zzny.zza(t2, j2))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i2) || Float.floatToIntBits(zzny.zzb(t, j2)) != Float.floatToIntBits(zzny.zzb(t2, j2))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i2) || zzny.zzd(t, j2) != zzny.zzd(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i2) || zzny.zzd(t, j2) != zzny.zzd(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i2) || zzny.zzd(t, j2) != zzny.zzd(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i2) || zzny.zzh(t, j2) != zzny.zzh(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i2) || !zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i2) || !zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i2) || !zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i2) || zzny.zzd(t, j2) != zzny.zzd(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i2) || zzny.zzc(t, j2) != zzny.zzc(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i2) || zzny.zzd(t, j2) != zzny.zzd(t2, j2)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i2) || !zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2))) {
                            zZza = false;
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
                        zZza = zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2));
                        break;
                    case 50:
                        zZza = zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2));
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
                        long jZzb = zzb(i2) & 1048575;
                        if (zzny.zzc(t, jZzb) != zzny.zzc(t2, jZzb) || !zznf.zza(zzny.zze(t, j2), zzny.zze(t2, j2))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i2 += 3;
            } else {
                if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t).equals(this.zzq.zza(t2));
                }
                return true;
            }
        }
    }

    private static int zza(byte[] bArr, int i2, int i3, zzof zzofVar, Class<?> cls, zzjn zzjnVar) throws IOException {
        switch (zzmo.zza[zzofVar.ordinal()]) {
            case 1:
                int iZzd = zzjo.zzd(bArr, i2, zzjnVar);
                zzjnVar.zzc = Boolean.valueOf(zzjnVar.zzb != 0);
                return iZzd;
            case 2:
                return zzjo.zza(bArr, i2, zzjnVar);
            case 3:
                zzjnVar.zzc = Double.valueOf(zzjo.zza(bArr, i2));
                return i2 + 8;
            case 4:
            case 5:
                zzjnVar.zzc = Integer.valueOf(zzjo.zzc(bArr, i2));
                return i2 + 4;
            case 6:
            case 7:
                zzjnVar.zzc = Long.valueOf(zzjo.zzd(bArr, i2));
                return i2 + 8;
            case 8:
                zzjnVar.zzc = Float.valueOf(zzjo.zzb(bArr, i2));
                return i2 + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzjo.zzc(bArr, i2, zzjnVar);
                zzjnVar.zzc = Integer.valueOf(zzjnVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzjo.zzd(bArr, i2, zzjnVar);
                zzjnVar.zzc = Long.valueOf(zzjnVar.zzb);
                return iZzd2;
            case 14:
                return zzjo.zza(zzmz.zza().zza((Class) cls), bArr, i2, i3, zzjnVar);
            case 15:
                int iZzc2 = zzjo.zzc(bArr, i2, zzjnVar);
                zzjnVar.zzc = Integer.valueOf(zzkg.zze(zzjnVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzjo.zzd(bArr, i2, zzjnVar);
                zzjnVar.zzc = Long.valueOf(zzkg.zza(zzjnVar.zzb));
                return iZzd3;
            case 17:
                return zzjo.zzb(bArr, i2, zzjnVar);
            default:
                a.s("unsupported field type.");
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:202:0x04da A[PHI: r0 r1
  0x04da: PHI (r0v6 com.google.android.gms.internal.measurement.zzmp<T>) = 
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v28 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v34 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
  (r0v1 com.google.android.gms.internal.measurement.zzmp<T>)
 binds: [B:18:0x0053, B:200:0x04d0, B:170:0x0434, B:156:0x03eb, B:148:0x03c4, B:142:0x039d, B:122:0x02bc, B:119:0x02a6, B:116:0x0290, B:113:0x027a, B:110:0x0264, B:107:0x024e, B:104:0x0238, B:101:0x0222, B:98:0x020d, B:95:0x01f8, B:92:0x01e3, B:89:0x01ce, B:86:0x01b9, B:82:0x019f, B:77:0x016b, B:74:0x015f, B:71:0x014f, B:68:0x013f, B:65:0x012f, B:62:0x0123, B:59:0x0117, B:56:0x010b, B:50:0x00ed, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x04da: PHI (r1v9 T) = 
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v10 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
 binds: [B:18:0x0053, B:200:0x04d0, B:170:0x0434, B:156:0x03eb, B:148:0x03c4, B:142:0x039d, B:122:0x02bc, B:119:0x02a6, B:116:0x0290, B:113:0x027a, B:110:0x0264, B:107:0x024e, B:104:0x0238, B:101:0x0222, B:98:0x020d, B:95:0x01f8, B:92:0x01e3, B:89:0x01ce, B:86:0x01b9, B:82:0x019f, B:77:0x016b, B:74:0x015f, B:71:0x014f, B:68:0x013f, B:65:0x012f, B:62:0x0123, B:59:0x0117, B:56:0x010b, B:50:0x00ed, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zza(T t) {
        int i2;
        int iZza;
        int iZza2;
        int iZzd;
        int iZza3;
        int iZzd2;
        int iZzi;
        int iZzj;
        zzmp<T> zzmpVar = this;
        T t2 = t;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i5 < zzmpVar.zzc.length) {
            int iZzc = zzmpVar.zzc(i5);
            int i9 = (267386880 & iZzc) >>> 20;
            int[] iArr = zzmpVar.zzc;
            int i10 = iArr[i5];
            int i11 = iArr[i5 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i8) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t2, i12);
                    i8 = i12;
                }
                i2 = 1 << (i11 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iZzc & i4;
            if (i9 >= zzkw.zza.zza()) {
                zzkw.zzb.zza();
            }
            int i13 = i7;
            switch (i9) {
                case 0:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza = zzkl.zza(i10, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 1:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zza(i10, b.DEFAULT_ASPECT_RATIO);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 2:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzd(i10, unsafe.getLong(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 3:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzg(i10, unsafe.getLong(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 4:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzg(i10, unsafe.getInt(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 5:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zzc(i10, 0L);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 6:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zzf(i10, 0);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 7:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zzb(i10, true);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 8:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        Object object = unsafe.getObject(t2, j2);
                        if (object instanceof zzjs) {
                            iZzd = zzkl.zzc(i10, (zzjs) object);
                        } else {
                            iZzd = zzkl.zzb(i10, (String) object);
                        }
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 9:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza3 = zznf.zza(i10, unsafe.getObject(t2, j2), (zznd<?>) zzmpVar.zze(i5));
                        i7 = i13 + iZza3;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 10:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzc(i10, (zzjs) unsafe.getObject(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 11:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzj(i10, unsafe.getInt(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 12:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zze(i10, unsafe.getInt(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 13:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zzh(i10, 0);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 14:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza2 = zzkl.zze(i10, 0L);
                        i7 = iZza2 + i13;
                        zzmpVar = this;
                        t2 = t;
                    }
                    zzmpVar = this;
                    t2 = t;
                    i7 = i13;
                    break;
                case 15:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzi(i10, unsafe.getInt(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 16:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZzd = zzkl.zzf(i10, unsafe.getLong(t2, j2));
                        i7 = iZzd + i13;
                        zzmpVar = this;
                    }
                    zzmpVar = this;
                    i7 = i13;
                    break;
                case 17:
                    if (zzmpVar.zza(t2, i5, i8, i6, i2)) {
                        iZza = zzkl.zzb(i10, (zzml) unsafe.getObject(t2, j2), zzmpVar.zze(i5));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 18:
                    iZza3 = zznf.zzd(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    iZza3 = zznf.zzc(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 20:
                    iZza3 = zznf.zzf(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 21:
                    iZza3 = zznf.zzj(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 22:
                    iZza3 = zznf.zze(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 23:
                    iZza3 = zznf.zzd(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 24:
                    iZza3 = zznf.zzc(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 25:
                    iZza3 = zznf.zza(i10, (List<?>) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 26:
                    iZza3 = zznf.zzb(i10, (List) unsafe.getObject(t2, j2));
                    i7 = i13 + iZza3;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    iZza3 = zznf.zzb(i10, (List<?>) unsafe.getObject(t2, j2), (zznd<?>) zzmpVar.zze(i5));
                    i7 = i13 + iZza3;
                    break;
                case 28:
                    iZza3 = zznf.zza(i10, (List<zzjs>) unsafe.getObject(t2, j2));
                    i7 = i13 + iZza3;
                    break;
                case 29:
                    iZza3 = zznf.zzi(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 30:
                    iZza3 = zznf.zzb(i10, (List<Integer>) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 31:
                    iZza3 = zznf.zzc(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 32:
                    iZza3 = zznf.zzd(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 33:
                    iZza3 = zznf.zzg(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case 34:
                    iZza3 = zznf.zzh(i10, (List) unsafe.getObject(t2, j2), false);
                    i7 = i13 + iZza3;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iZzd2 = zznf.zzd((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 36:
                    iZzd2 = zznf.zzc((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 37:
                    iZzd2 = zznf.zzf((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 38:
                    iZzd2 = zznf.zzj((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 39:
                    iZzd2 = zznf.zze((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 40:
                    iZzd2 = zznf.zzd((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iZzd2 = zznf.zzc((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 42:
                    iZzd2 = zznf.zza((List<?>) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 43:
                    iZzd2 = zznf.zzi((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 44:
                    iZzd2 = zznf.zzb((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 45:
                    iZzd2 = zznf.zzc((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 46:
                    iZzd2 = zznf.zzd((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 47:
                    iZzd2 = zznf.zzg((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    iZzd2 = zznf.zzh((List) unsafe.getObject(t2, j2));
                    if (iZzd2 > 0) {
                        iZzi = zzkl.zzi(i10);
                        iZzj = zzkl.zzj(iZzd2);
                        i7 = iZzj + iZzi + iZzd2 + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 49:
                    iZza3 = zznf.zza(i10, (List<zzml>) unsafe.getObject(t2, j2), (zznd<?>) zzmpVar.zze(i5));
                    i7 = i13 + iZza3;
                    break;
                case 50:
                    iZza3 = zzmpVar.zzr.zza(i10, unsafe.getObject(t2, j2), zzmpVar.zzf(i5));
                    i7 = i13 + iZza3;
                    break;
                case 51:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zza(i10, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 52:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zza(i10, b.DEFAULT_ASPECT_RATIO);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 53:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzd(i10, zzd(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 54:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzg(i10, zzd(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 55:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzg(i10, zzc(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 56:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzc(i10, 0L);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 57:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzf(i10, 0);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 58:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzb(i10, true);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 59:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        Object object2 = unsafe.getObject(t2, j2);
                        if (object2 instanceof zzjs) {
                            iZza = zzkl.zzc(i10, (zzjs) object2);
                        } else {
                            iZza = zzkl.zzb(i10, (String) object2);
                        }
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza3 = zznf.zza(i10, unsafe.getObject(t2, j2), (zznd<?>) zzmpVar.zze(i5));
                        i7 = i13 + iZza3;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 61:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzc(i10, (zzjs) unsafe.getObject(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 62:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzj(i10, zzc(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zze(i10, zzc(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 64:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzh(i10, 0);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 65:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zze(i10, 0L);
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 66:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzi(i10, zzc(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 67:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzf(i10, zzd(t2, j2));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                case 68:
                    if (zzmpVar.zzc(t2, i10, i5)) {
                        iZza = zzkl.zzb(i10, (zzml) unsafe.getObject(t2, j2), zzmpVar.zze(i5));
                        i7 = iZza + i13;
                    } else {
                        i7 = i13;
                    }
                    break;
                default:
                    i7 = i13;
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        zznx<?, ?> zznxVar = zzmpVar.zzp;
        int iZza4 = i7 + zznxVar.zza(zznxVar.zzd(t2));
        if (!zzmpVar.zzh) {
            return iZza4;
        }
        zzkv<T> zzkvVarZza = zzmpVar.zzq.zza(t2);
        int iZza5 = zzkvVarZza.zza.zza();
        int iZza6 = 0;
        while (true) {
            zzne<T, Object> zzneVar = zzkvVarZza.zza;
            if (i3 < iZza5) {
                Map.Entry entryZza = zzneVar.zza(i3);
                iZza6 += zzkv.zza((zzkx<?>) entryZza.getKey(), entryZza.getValue());
                i3++;
            } else {
                for (Map.Entry entry : zzneVar.zzb()) {
                    iZza6 += zzkv.zza((zzkx<?>) entry.getKey(), entry.getValue());
                }
                return iZza4 + iZza6;
            }
        }
    }

    private static <T> double zza(T t, long j2) {
        return ((Double) zzny.zze(t, j2)).doubleValue();
    }

    private final int zza(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zza(i2, 0);
    }

    private final int zza(int i2, int i3) {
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

    /* JADX WARN: Code duplicated, block: B:123:0x026a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0287  */
    /* JADX WARN: Code duplicated, block: B:129:0x028a  */
    public static <T> zzmp<T> zza(Class<T> cls, zzmj zzmjVar, zzmt zzmtVar, zzlv zzlvVar, zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzme zzmeVar) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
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
        zznb zznbVar;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        Field fieldZza;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZza2;
        int i26;
        Object obj2;
        Field fieldZza3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        if (zzmjVar instanceof zznb) {
            zznb zznbVar2 = (zznb) zzmjVar;
            String strZzd = zznbVar2.zzd();
            int length = strZzd.length();
            char c2 = 55296;
            if (strZzd.charAt(0) >= 55296) {
                int i31 = 1;
                while (true) {
                    i2 = i31 + 1;
                    if (strZzd.charAt(i31) < 55296) {
                        break;
                    }
                    i31 = i2;
                }
            } else {
                i2 = 1;
            }
            int i32 = i2 + 1;
            int iCharAt2 = strZzd.charAt(i2);
            if (iCharAt2 >= 55296) {
                int i33 = iCharAt2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                int i34 = 13;
                while (true) {
                    i30 = i32 + 1;
                    cCharAt13 = strZzd.charAt(i32);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt13 & 8191) << i34;
                    i34 += 13;
                    i32 = i30;
                }
                iCharAt2 = i33 | (cCharAt13 << i34);
                i32 = i30;
            }
            if (iCharAt2 == 0) {
                i4 = 0;
                i6 = 0;
                iCharAt = 0;
                i3 = 0;
                i5 = 0;
                i8 = 0;
                iArr = zza;
                i7 = 0;
            } else {
                int i35 = i32 + 1;
                int iCharAt3 = strZzd.charAt(i32);
                if (iCharAt3 >= 55296) {
                    int i36 = iCharAt3 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i37 = 13;
                    while (true) {
                        i16 = i35 + 1;
                        cCharAt8 = strZzd.charAt(i35);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i36 |= (cCharAt8 & 8191) << i37;
                        i37 += 13;
                        i35 = i16;
                    }
                    iCharAt3 = i36 | (cCharAt8 << i37);
                    i35 = i16;
                }
                int i38 = i35 + 1;
                int iCharAt4 = strZzd.charAt(i35);
                if (iCharAt4 >= 55296) {
                    int i39 = iCharAt4 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i40 = 13;
                    while (true) {
                        i15 = i38 + 1;
                        cCharAt7 = strZzd.charAt(i38);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i39 |= (cCharAt7 & 8191) << i40;
                        i40 += 13;
                        i38 = i15;
                    }
                    iCharAt4 = i39 | (cCharAt7 << i40);
                    i38 = i15;
                }
                int i41 = i38 + 1;
                int iCharAt5 = strZzd.charAt(i38);
                if (iCharAt5 >= 55296) {
                    int i42 = iCharAt5 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i43 = 13;
                    while (true) {
                        i14 = i41 + 1;
                        cCharAt6 = strZzd.charAt(i41);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i42 |= (cCharAt6 & 8191) << i43;
                        i43 += 13;
                        i41 = i14;
                    }
                    iCharAt5 = i42 | (cCharAt6 << i43);
                    i41 = i14;
                }
                int i44 = i41 + 1;
                int iCharAt6 = strZzd.charAt(i41);
                if (iCharAt6 >= 55296) {
                    int i45 = iCharAt6 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i46 = 13;
                    while (true) {
                        i13 = i44 + 1;
                        cCharAt5 = strZzd.charAt(i44);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i45 |= (cCharAt5 & 8191) << i46;
                        i46 += 13;
                        i44 = i13;
                    }
                    iCharAt6 = i45 | (cCharAt5 << i46);
                    i44 = i13;
                }
                int i47 = i44 + 1;
                iCharAt = strZzd.charAt(i44);
                if (iCharAt >= 55296) {
                    int i48 = iCharAt & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i49 = 13;
                    while (true) {
                        i12 = i47 + 1;
                        cCharAt4 = strZzd.charAt(i47);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i48 |= (cCharAt4 & 8191) << i49;
                        i49 += 13;
                        i47 = i12;
                    }
                    iCharAt = i48 | (cCharAt4 << i49);
                    i47 = i12;
                }
                int i50 = i47 + 1;
                int iCharAt7 = strZzd.charAt(i47);
                if (iCharAt7 >= 55296) {
                    int i51 = iCharAt7 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i52 = 13;
                    while (true) {
                        i11 = i50 + 1;
                        cCharAt3 = strZzd.charAt(i50);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i51 |= (cCharAt3 & 8191) << i52;
                        i52 += 13;
                        i50 = i11;
                    }
                    iCharAt7 = i51 | (cCharAt3 << i52);
                    i50 = i11;
                }
                int i53 = i50 + 1;
                int iCharAt8 = strZzd.charAt(i50);
                if (iCharAt8 >= 55296) {
                    int i54 = iCharAt8 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i55 = 13;
                    while (true) {
                        i10 = i53 + 1;
                        cCharAt2 = strZzd.charAt(i53);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i54 |= (cCharAt2 & 8191) << i55;
                        i55 += 13;
                        i53 = i10;
                    }
                    iCharAt8 = i54 | (cCharAt2 << i55);
                    i53 = i10;
                }
                int i56 = i53 + 1;
                int iCharAt9 = strZzd.charAt(i53);
                if (iCharAt9 >= 55296) {
                    int i57 = iCharAt9 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i58 = 13;
                    while (true) {
                        i9 = i56 + 1;
                        cCharAt = strZzd.charAt(i56);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i57 |= (cCharAt & 8191) << i58;
                        i58 += 13;
                        i56 = i9;
                    }
                    iCharAt9 = i57 | (cCharAt << i58);
                    i56 = i9;
                }
                int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
                int i59 = (iCharAt3 << 1) + iCharAt4;
                int i60 = iCharAt7;
                i3 = iCharAt5;
                i4 = i60;
                i5 = iCharAt6;
                i6 = i59;
                iArr = iArr2;
                i7 = iCharAt3;
                i8 = iCharAt9;
                i32 = i56;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zznbVar2.zze();
            Class<?> cls2 = zznbVar2.zza().getClass();
            int[] iArr3 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i61 = i8 + i4;
            int i62 = i8;
            int i63 = i61;
            int i64 = 0;
            int i65 = 0;
            while (i32 < length) {
                int i66 = i32 + 1;
                int iCharAt10 = strZzd.charAt(i32);
                if (iCharAt10 >= c2) {
                    int i67 = iCharAt10 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i29 = i68 + 1;
                        cCharAt12 = strZzd.charAt(i68);
                        if (cCharAt12 < c2) {
                            break;
                        }
                        i67 |= (cCharAt12 & 8191) << i69;
                        i69 += 13;
                        i68 = i29;
                    }
                    iCharAt10 = i67 | (cCharAt12 << i69);
                    i17 = i29;
                } else {
                    i17 = i66;
                }
                int i70 = i17 + 1;
                int iCharAt11 = strZzd.charAt(i17);
                if (iCharAt11 >= c2) {
                    int i71 = iCharAt11 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i28 = i72 + 1;
                        cCharAt11 = strZzd.charAt(i72);
                        zznbVar = zznbVar2;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i71 |= (cCharAt11 & 8191) << i73;
                        i73 += 13;
                        i72 = i28;
                        zznbVar2 = zznbVar;
                    }
                    iCharAt11 = i71 | (cCharAt11 << i73);
                    i18 = i28;
                } else {
                    zznbVar = zznbVar2;
                    i18 = i70;
                }
                int i74 = iCharAt11 & 255;
                int i75 = length;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i65] = i64;
                    i65++;
                }
                int i76 = iCharAt10;
                if (i74 >= 51) {
                    i21 = i18 + 1;
                    int iCharAt12 = strZzd.charAt(i18);
                    char c3 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i77 = iCharAt12 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                        int i78 = 13;
                        while (true) {
                            i27 = i21 + 1;
                            cCharAt10 = strZzd.charAt(i21);
                            if (cCharAt10 < c3) {
                                break;
                            }
                            i77 |= (cCharAt10 & 8191) << i78;
                            i78 += 13;
                            i21 = i27;
                            c3 = 55296;
                        }
                        iCharAt12 = i77 | (cCharAt10 << i78);
                        i21 = i27;
                    }
                    int i79 = i74 - 51;
                    int i80 = iCharAt12;
                    if (i79 != 9 && i79 != 17) {
                        if (i79 == 12 && (zznbVar.zzb().equals(zzmw.PROTO2) || (iCharAt11 & Barcode.FORMAT_PDF417) != 0)) {
                            i24 = i6 + 1;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                        }
                        i25 = i80 << 1;
                        obj = objArrZze[i25];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i25] = fieldZza2;
                        }
                        i19 = i7;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i26 = i25 + 1;
                        obj2 = objArrZze[i26];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i26] = fieldZza3;
                        }
                        iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza3);
                        strZzd = strZzd;
                        i20 = 0;
                    } else {
                        i24 = i6 + 1;
                        objArr[((i64 / 3) << 1) + 1] = objArrZze[i6];
                    }
                    i6 = i24;
                    i25 = i80 << 1;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i25] = fieldZza2;
                    }
                    i19 = i7;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i26] = fieldZza3;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza3);
                    strZzd = strZzd;
                    i20 = 0;
                } else {
                    i19 = i7;
                    int i81 = i6 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i6]);
                    if (i74 == 9 || i74 == 17) {
                        objArr[((i64 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            i23 = i6 + 2;
                            objArr[((i64 / 3) << 1) + 1] = objArrZze[i81];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            if (zznbVar.zzb() == zzmw.PROTO2 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                i23 = i6 + 2;
                                objArr[((i64 / 3) << 1) + 1] = objArrZze[i81];
                            }
                        } else if (i74 == 50) {
                            int i82 = i62 + 1;
                            iArr[i62] = i64;
                            int i83 = (i64 / 3) << 1;
                            int i84 = i6 + 2;
                            objArr[i83] = objArrZze[i81];
                            if ((iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                i81 = i6 + 3;
                                objArr[i83 + 1] = objArrZze[i84];
                                i62 = i82;
                            } else {
                                i62 = i82;
                                i81 = i84;
                            }
                        }
                        i81 = i23;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 0 || i74 > 17) {
                        iObjectFieldOffset = 1048575;
                        i20 = 0;
                    } else {
                        int i85 = i18 + 1;
                        int iCharAt13 = strZzd.charAt(i18);
                        if (iCharAt13 >= 55296) {
                            int i86 = iCharAt13 & DeobfuscatorHelper.MAX_CHUNK_LENGTH;
                            int i87 = 13;
                            while (true) {
                                i22 = i85 + 1;
                                cCharAt9 = strZzd.charAt(i85);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i86 |= (cCharAt9 & 8191) << i87;
                                i87 += 13;
                                i85 = i22;
                            }
                            iCharAt13 = i86 | (cCharAt9 << i87);
                            i85 = i22;
                        }
                        int i88 = (iCharAt13 / 32) + (i19 << 1);
                        Object obj3 = objArrZze[i88];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZze[i88] = fieldZza;
                        }
                        i20 = iCharAt13 % 32;
                        int i89 = i85;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza);
                        i18 = i89;
                    }
                    if (i74 >= 18 && i74 <= 49) {
                        iArr[i63] = iObjectFieldOffset4;
                        i63++;
                    }
                    i6 = i81;
                    i21 = i18;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                }
                int i90 = i64 + 1;
                iArr3[i64] = i76;
                int i91 = i64 + 2;
                iArr3[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & Barcode.FORMAT_PDF417) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset2;
                i64 += 3;
                iArr3[i91] = (i20 << 20) | iObjectFieldOffset3;
                i32 = i21;
                strZzd = strZzd;
                length = i75;
                zznbVar2 = zznbVar;
                i7 = i19;
                iArr3 = iArr3;
                c2 = 55296;
            }
            return new zzmp<>(iArr3, objArr, i3, i5, zznbVar2.zza(), false, iArr, i8, i61, zzmtVar, zzlvVar, zznxVar, zzkrVar, zzmeVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i2, UB ub, zznx<UT, UB> zznxVar, Object obj2) {
        zzlg zzlgVarZzd;
        int i3 = this.zzc[i2];
        Object objZze = zzny.zze(obj, zzc(i2) & 1048575);
        return (objZze == null || (zzlgVarZzd = zzd(i2)) == null) ? ub : (UB) zza(i2, i3, this.zzr.zze(objZze), zzlgVarZzd, ub, zznxVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i2, int i3, Map<K, V> map, zzlg zzlgVar, UB ub, zznx<UT, UB> zznxVar, Object obj) {
        zzmc<?, ?> zzmcVarZza = this.zzr.zza(zzf(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzlgVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zznxVar.zzc(obj);
                }
                zzjx zzjxVarZzc = zzjs.zzc(zzmd.zza(zzmcVarZza, next.getKey(), next.getValue()));
                try {
                    zzmd.zza(zzjxVarZzc.zzb(), zzmcVarZza, next.getKey(), next.getValue());
                    zznxVar.zza(ub, i3, zzjxVarZzc.zza());
                    it.remove();
                } catch (IOException e2) {
                    a.n(e2);
                    return null;
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i2) {
        zznd zzndVarZze = zze(i2);
        long jZzc = zzc(i2) & 1048575;
        if (!zzc((Object) t, i2)) {
            return zzndVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzndVarZze.zza();
        if (object != null) {
            zzndVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i2, int i3) {
        zznd zzndVarZze = zze(i3);
        if (!zzc(t, i2, i3)) {
            return zzndVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i3) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzndVarZze.zza();
        if (object != null) {
            zzndVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzc = zzc(i2);
            long j2 = 1048575 & iZzc;
            int i3 = this.zzc[i2];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza(t, j2, zzny.zza(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzb(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzd(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzd(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzd(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i2)) {
                        zzny.zzc(t, j2, zzny.zzh(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza(t, j2, zzny.zze(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 9:
                    zza(t, t2, i2);
                    break;
                case 10:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza(t, j2, zzny.zze(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzd(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzc(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i2)) {
                        zzny.zza((Object) t, j2, zzny.zzd(t2, j2));
                        zzb((Object) t, i2);
                    }
                    break;
                case 17:
                    zza(t, t2, i2);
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
                    this.zzo.zza(t, t2, j2);
                    break;
                case 50:
                    zznf.zza(this.zzr, t, t2, j2);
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
                    if (zzc(t2, i3, i2)) {
                        zzny.zza(t, j2, zzny.zze(t2, j2));
                        zzb(t, i3, i2);
                    }
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    zzb(t, t2, i2);
                    break;
                case 61:
                case 62:
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(t2, i3, i2)) {
                        zzny.zza(t, j2, zzny.zze(t2, j2));
                        zzb(t, i3, i2);
                    }
                    break;
                case 68:
                    zzb(t, t2, i2);
                    break;
            }
        }
        zznf.zza(this.zzp, t, t2);
        if (this.zzh) {
            zznf.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x076a A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:23:0x0056, B:188:0x0765, B:190:0x076a, B:191:0x076f, B:82:0x0133, B:83:0x0145, B:84:0x015d, B:85:0x0175, B:86:0x018d, B:87:0x01a5, B:89:0x01b5, B:92:0x01bc, B:93:0x01c2, B:94:0x01d0, B:95:0x01e8, B:96:0x01fc, B:97:0x0214, B:98:0x0222, B:99:0x023a, B:100:0x0252, B:101:0x026a, B:102:0x0282, B:103:0x029a, B:104:0x02b2, B:105:0x02ca, B:106:0x02e2, B:109:0x02fa, B:113:0x0317, B:110:0x0302, B:112:0x0308, B:114:0x0328, B:115:0x0340, B:116:0x0354, B:117:0x0368, B:118:0x037c, B:119:0x0390, B:128:0x03c3, B:129:0x03d1, B:130:0x03e5, B:131:0x03f9, B:132:0x040d, B:133:0x0421, B:134:0x0435, B:135:0x0449, B:136:0x045d, B:137:0x0471, B:138:0x0485, B:139:0x0499, B:140:0x04ad, B:141:0x04c1, B:146:0x04e8, B:147:0x04f6, B:148:0x050a, B:149:0x0522, B:153:0x0533, B:154:0x053c, B:155:0x0548, B:156:0x055c, B:157:0x0570, B:158:0x0584, B:159:0x0598, B:160:0x05ac, B:161:0x05c0, B:162:0x05d4, B:163:0x05e8, B:164:0x0600, B:165:0x0615, B:166:0x0629, B:167:0x063d, B:168:0x0651, B:170:0x0660, B:173:0x0667, B:174:0x066d, B:175:0x0677, B:176:0x068b, B:177:0x069f, B:178:0x06b7, B:179:0x06c5, B:180:0x06d9, B:181:0x06ed, B:182:0x0701, B:183:0x0715, B:184:0x0729, B:185:0x073d, B:186:0x0751), top: B:213:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x077d A[LOOP:4: B:194:0x0779->B:196:0x077d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0790  */
    /* JADX WARN: Code duplicated, block: B:201:0x0794  */
    /* JADX WARN: Code duplicated, block: B:207:0x07a2 A[LOOP:1: B:205:0x079e->B:207:0x07a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:237:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.google.android.gms.internal.measurement.zzna] */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, zzna zznaVar, zzkp zzkpVar) throws Throwable {
        T t2;
        int i2;
        Object objZza;
        T t3;
        zzkr<?> zzkrVar;
        zzkp zzkpVar2;
        zznx zznxVar;
        T t4;
        zzmp<T> zzmpVar;
        Object objZza2;
        T t5;
        zznx zznxVar2;
        zznx zznxVar3;
        int i3;
        Object objZza3;
        T t6;
        zzmp<T> zzmpVar2 = this;
        zzkp zzkpVar3 = zzkpVar;
        zzkpVar3.getClass();
        zzf(t);
        zznx zznxVar4 = zzmpVar2.zzp;
        zzkr<?> zzkrVar2 = zzmpVar2.zzq;
        Object objZza4 = null;
        zzkv zzkvVarZzb = null;
        while (true) {
            try {
                int iZzc = zznaVar.zzc();
                int iZza = zzmpVar2.zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        int i4 = zzmpVar2.zzl;
                        Object objZza5 = objZza4;
                        while (i4 < zzmpVar2.zzm) {
                            objZza5 = zzmpVar2.zza(t, zzmpVar2.zzk[i4], objZza5, (zznx<UT, Object>) zznxVar4, t);
                            i4++;
                            zzmpVar2 = zzmpVar2;
                        }
                        if (objZza5 != null) {
                            zznxVar4.zzb(t, objZza5);
                            return;
                        }
                        return;
                    }
                    zzmpVar = zzmpVar2;
                    t5 = t;
                    try {
                        Object objZza6 = !zzmpVar.zzh ? null : zzkrVar2.zza(zzkpVar3, zzmpVar.zzg, iZzc);
                        if (objZza6 != null) {
                            if (zzkvVarZzb == null) {
                                try {
                                    zzkvVarZzb = zzkrVar2.zzb(t5);
                                } catch (Throwable th) {
                                    th = th;
                                    t2 = t5;
                                }
                            }
                            zzkv zzkvVar = zzkvVarZzb;
                            zznx zznxVar5 = zznxVar4;
                            try {
                                objZza4 = zzkrVar2.zza(t5, zznaVar, objZza6, zzkpVar3, zzkvVar, objZza4, zznxVar5);
                                zzkvVarZzb = zzkvVar;
                                zznxVar4 = zznxVar5;
                                zzkrVar = zzkrVar2;
                                zzkpVar2 = zzkpVar3;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                            } catch (Throwable th2) {
                                th = th2;
                                t2 = t5;
                                zznxVar4 = zznxVar5;
                            }
                        } else {
                            zzkrVar = zzkrVar2;
                            t2 = t5;
                            zzkpVar2 = zzkpVar3;
                            try {
                                zznxVar4.zza((zzna) zznaVar);
                                if (objZza4 == null) {
                                    try {
                                        objZza4 = zznxVar4.zzc(t2);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                if (!zznxVar4.zza(objZza4, (zzna) zznaVar, 0)) {
                                    int i5 = zzmpVar.zzl;
                                    Object objZza7 = objZza4;
                                    while (i5 < zzmpVar.zzm) {
                                        zzmp<T> zzmpVar3 = zzmpVar;
                                        objZza7 = zzmpVar3.zza(t2, zzmpVar.zzk[i5], objZza7, (zznx<UT, Object>) zznxVar4, t);
                                        i5++;
                                        zznxVar4 = zznxVar4;
                                        zzmpVar = zzmpVar3;
                                    }
                                    zznx zznxVar6 = zznxVar4;
                                    if (objZza7 != null) {
                                        zznxVar6.zzb(t2, objZza7);
                                        return;
                                    }
                                    return;
                                }
                                zzmpVar2 = zzmpVar;
                                zznxVar4 = zznxVar4;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                            } catch (Throwable th4) {
                                th = th4;
                                zzmpVar2 = zzmpVar;
                                zznxVar = zznxVar4;
                                zznxVar4 = zznxVar;
                                i2 = zzmpVar2.zzl;
                                objZza = objZza4;
                                while (i2 < zzmpVar2.zzm) {
                                    objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                                    i2++;
                                    zzmpVar2 = this;
                                }
                                t3 = t2;
                                if (objZza != null) {
                                    zznxVar4.zzb(t3, objZza);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        zznx zznxVar7 = zznxVar4;
                        t4 = t5;
                        zzmpVar2 = zzmpVar;
                        zznxVar = zznxVar7;
                        t2 = t4;
                        zznxVar4 = zznxVar;
                        i2 = zzmpVar2.zzl;
                        objZza = objZza4;
                        while (i2 < zzmpVar2.zzm) {
                            objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                            i2++;
                            zzmpVar2 = this;
                        }
                        t3 = t2;
                        if (objZza != null) {
                            zznxVar4.zzb(t3, objZza);
                        }
                        throw th;
                    }
                    zzmpVar2 = zzmpVar;
                } else {
                    zzkrVar = zzkrVar2;
                    zzkpVar2 = zzkpVar3;
                    zznxVar = zznxVar4;
                    t4 = t;
                    try {
                        int iZzc2 = zzmpVar2.zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, zznaVar.zza());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 1:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzb());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 2:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzl());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 3:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzo());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 4:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzg());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 5:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzk());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 6:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzf());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 7:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zzc(t4, iZzc2 & 1048575, zznaVar.zzs());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 8:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzmpVar.zza((Object) t4, iZzc2, (zzna) zznaVar);
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 9:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzml zzmlVar = (zzml) zzmpVar.zza((Object) t4, iZza);
                                zznaVar.zzb(zzmlVar, zzmpVar.zze(iZza), zzkpVar2);
                                zzmpVar.zza(t4, iZza, zzmlVar);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 10:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, zznaVar.zzp());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 11:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzj());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 12:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                int iZze = zznaVar.zze();
                                zzlg zzlgVarZzd = zzmpVar.zzd(iZza);
                                if (zzlgVarZzd != null && !zzlgVarZzd.zza(iZze)) {
                                    objZza4 = zznf.zza(t4, iZzc, iZze, objZza4, zznxVar4);
                                    zzkvVarZzb = zzkvVarZzb;
                                } else {
                                    zzny.zza((Object) t4, iZzc2 & 1048575, iZze);
                                    zzmpVar.zzb((Object) t4, iZza);
                                    zzkvVarZzb = zzkvVarZzb;
                                }
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 13:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzh());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 14:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzm());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 15:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzi());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 16:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza((Object) t4, iZzc2 & 1048575, zznaVar.zzn());
                                zzmpVar.zzb((Object) t4, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 17:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzml zzmlVar2 = (zzml) zzmpVar.zza((Object) t4, iZza);
                                zznaVar.zza(zzmlVar2, zzmpVar.zze(iZza), zzkpVar2);
                                zzmpVar.zza(t4, iZza, zzmlVar2);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 18:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzc(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzg(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 20:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzi(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 21:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzq(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 22:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzh(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 23:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzf(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 24:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zze(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 25:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zza(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 26:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                boolean zZzg = zzg(iZzc2);
                                zzlv zzlvVar = zzmpVar.zzo;
                                if (zZzg) {
                                    zznaVar.zzo(zzlvVar.zza(t4, iZzc2 & 1048575));
                                    zzkvVarZzb = zzkvVarZzb;
                                } else {
                                    zznaVar.zzn(zzlvVar.zza(t4, iZzc2 & 1048575));
                                    zzkvVarZzb = zzkvVarZzb;
                                }
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzb(zzmpVar.zzo.zza(t4, iZzc2 & 1048575), zzmpVar.zze(iZza), zzkpVar2);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 28:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzb(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 29:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzp(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 30:
                                zzmpVar = zzmpVar2;
                                List listZza = zzmpVar.zzo.zza(t4, iZzc2 & 1048575);
                                zznaVar.zzd(listZza);
                                objZza2 = zznf.zza(t4, iZzc, listZza, zzmpVar.zzd(iZza), objZza4, zznxVar);
                                zznxVar4 = zznxVar;
                                objZza4 = objZza2;
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 31:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzj(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 32:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzk(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 33:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzl(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 34:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzm(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzc(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 36:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzg(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 37:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzi(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 38:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzq(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 39:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzh(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 40:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzf(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case RequestError.NO_DEV_KEY /* 41 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zze(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 42:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zza(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 43:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzp(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 44:
                                zzmpVar = zzmpVar2;
                                t5 = t4;
                                List listZza2 = zzmpVar.zzo.zza(t5, iZzc2 & 1048575);
                                zznaVar.zzd(listZza2);
                                zzlg zzlgVarZzd2 = zzmpVar.zzd(iZza);
                                Object obj = objZza4;
                                try {
                                    objZza2 = zznf.zza(t5, iZzc, listZza2, zzlgVarZzd2, obj, zznxVar);
                                    zznxVar4 = zznxVar;
                                    objZza4 = objZza2;
                                    zzkvVarZzb = zzkvVarZzb;
                                } catch (zzln unused) {
                                    zznxVar3 = zznxVar;
                                    objZza4 = obj;
                                    zznxVar4 = zznxVar3;
                                    zznxVar4.zza((zzna) zznaVar);
                                    if (objZza4 == null) {
                                        objZza4 = zznxVar4.zzc(t5);
                                    }
                                    if (!zznxVar4.zza(objZza4, (zzna) zznaVar, 0)) {
                                        i3 = zzmpVar.zzl;
                                        objZza3 = objZza4;
                                        while (i3 < zzmpVar.zzm) {
                                            T t7 = t5;
                                            objZza3 = zzmpVar.zza(t7, zzmpVar.zzk[i3], objZza3, (zznx<UT, Object>) zznxVar4, t);
                                            i3++;
                                            t5 = t7;
                                        }
                                        t6 = t5;
                                        if (objZza3 != null) {
                                            zznxVar4.zzb(t6, objZza3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzkvVarZzb = zzkvVarZzb;
                                } catch (Throwable th6) {
                                    th = th6;
                                    zznxVar2 = zznxVar;
                                    objZza4 = obj;
                                    zznxVar4 = zznxVar2;
                                    t2 = t5;
                                    zzmpVar2 = zzmpVar;
                                    i2 = zzmpVar2.zzl;
                                    objZza = objZza4;
                                    while (i2 < zzmpVar2.zzm) {
                                        objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                                        i2++;
                                        zzmpVar2 = this;
                                    }
                                    t3 = t2;
                                    if (objZza != null) {
                                        zznxVar4.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 45:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzj(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 46:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzk(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 47:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzl(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zzm(zzmpVar.zzo.zza(t4, iZzc2 & 1048575));
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 49:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zznaVar.zza(zzmpVar.zzo.zza(t4, iZzc2 & 1048575), zzmpVar.zze(iZza), zzkpVar2);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 50:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                Object objZzf = zzmpVar.zzf(iZza);
                                long jZzc = zzmpVar.zzc(iZza) & 1048575;
                                Object objZze = zzny.zze(t4, jZzc);
                                zzme zzmeVar = zzmpVar.zzr;
                                if (objZze == null) {
                                    objZze = zzmeVar.zzb(objZzf);
                                    zzny.zza(t4, jZzc, objZze);
                                } else if (zzmeVar.zzf(objZze)) {
                                    Object objZzb = zzmpVar.zzr.zzb(objZzf);
                                    zzmpVar.zzr.zza(objZzb, objZze);
                                    zzny.zza(t4, jZzc, objZzb);
                                    objZze = objZzb;
                                }
                                zznaVar.zza(zzmpVar.zzr.zze(objZze), zzmpVar.zzr.zza(objZzf), zzkpVar2);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 51:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Double.valueOf(zznaVar.zza()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 52:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Float.valueOf(zznaVar.zzb()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 53:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Long.valueOf(zznaVar.zzl()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 54:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Long.valueOf(zznaVar.zzo()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 55:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(zznaVar.zzg()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 56:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Long.valueOf(zznaVar.zzk()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 57:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(zznaVar.zzf()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 58:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Boolean.valueOf(zznaVar.zzs()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 59:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzmpVar.zza((Object) t4, iZzc2, (zzna) zznaVar);
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzml zzmlVar3 = (zzml) zzmpVar.zza(t4, iZzc, iZza);
                                zznaVar.zzb(zzmlVar3, zzmpVar.zze(iZza), zzkpVar2);
                                zzmpVar.zza(t4, iZzc, iZza, zzmlVar3);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 61:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, zznaVar.zzp());
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 62:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(zznaVar.zzj()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                int iZze2 = zznaVar.zze();
                                zzlg zzlgVarZzd3 = zzmpVar.zzd(iZza);
                                if (zzlgVarZzd3 != null && !zzlgVarZzd3.zza(iZze2)) {
                                    objZza4 = zznf.zza(t4, iZzc, iZze2, objZza4, zznxVar4);
                                    zzkvVarZzb = zzkvVarZzb;
                                } else {
                                    zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    zzmpVar.zzb(t4, iZzc, iZza);
                                    zzkvVarZzb = zzkvVarZzb;
                                }
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 64:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(zznaVar.zzh()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 65:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Long.valueOf(zznaVar.zzm()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 66:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Integer.valueOf(zznaVar.zzi()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 67:
                                zzmpVar = zzmpVar2;
                                zznxVar4 = zznxVar;
                                zzny.zza(t4, iZzc2 & 1048575, Long.valueOf(zznaVar.zzn()));
                                zzmpVar.zzb(t4, iZzc, iZza);
                                zzkvVarZzb = zzkvVarZzb;
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            case 68:
                                zzmpVar = zzmpVar2;
                                t5 = t4;
                                zznxVar4 = zznxVar;
                                try {
                                    zzml zzmlVar4 = (zzml) zzmpVar.zza(t5, iZzc, iZza);
                                    zznaVar.zza(zzmlVar4, zzmpVar.zze(iZza), zzkpVar2);
                                    zzmpVar.zza(t5, iZzc, iZza, zzmlVar4);
                                    zzkvVarZzb = zzkvVarZzb;
                                } catch (zzln unused2) {
                                    zznxVar4.zza((zzna) zznaVar);
                                    if (objZza4 == null) {
                                        objZza4 = zznxVar4.zzc(t5);
                                    }
                                    if (!zznxVar4.zza(objZza4, (zzna) zznaVar, 0)) {
                                        i3 = zzmpVar.zzl;
                                        objZza3 = objZza4;
                                        while (i3 < zzmpVar.zzm) {
                                            T t8 = t5;
                                            objZza3 = zzmpVar.zza(t8, zzmpVar.zzk[i3], objZza3, (zznx<UT, Object>) zznxVar4, t);
                                            i3++;
                                            t5 = t8;
                                        }
                                        t6 = t5;
                                        if (objZza3 != null) {
                                            zznxVar4.zzb(t6, objZza3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzkvVarZzb = zzkvVarZzb;
                                }
                                zzmpVar2 = zzmpVar;
                                zzkpVar3 = zzkpVar2;
                                zzkrVar2 = zzkrVar;
                                zzkvVarZzb = zzkvVarZzb;
                                break;
                            default:
                                if (objZza4 == null) {
                                    try {
                                        objZza4 = zznxVar.zzc(t4);
                                    } catch (zzln unused3) {
                                        zznxVar3 = zznxVar;
                                        zzmpVar = zzmpVar2;
                                        t5 = t4;
                                        zznxVar4 = zznxVar3;
                                        zznxVar4.zza((zzna) zznaVar);
                                        if (objZza4 == null) {
                                            objZza4 = zznxVar4.zzc(t5);
                                        }
                                        if (!zznxVar4.zza(objZza4, (zzna) zznaVar, 0)) {
                                            i3 = zzmpVar.zzl;
                                            objZza3 = objZza4;
                                            while (i3 < zzmpVar.zzm) {
                                                T t9 = t5;
                                                objZza3 = zzmpVar.zza(t9, zzmpVar.zzk[i3], objZza3, (zznx<UT, Object>) zznxVar4, t);
                                                i3++;
                                                t5 = t9;
                                            }
                                            t6 = t5;
                                            if (objZza3 != null) {
                                                zznxVar4.zzb(t6, objZza3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzkvVarZzb = zzkvVarZzb;
                                    }
                                }
                                try {
                                    if (!zznxVar.zza(objZza4, (zzna) zznaVar, 0)) {
                                        int i6 = zzmpVar2.zzl;
                                        Object objZza8 = objZza4;
                                        while (i6 < zzmpVar2.zzm) {
                                            T t10 = t4;
                                            zznx zznxVar8 = zznxVar;
                                            objZza8 = zzmpVar2.zza(t10, zzmpVar2.zzk[i6], objZza8, (zznx<UT, Object>) zznxVar8, t);
                                            i6++;
                                            t4 = t10;
                                            zzmpVar2 = zzmpVar2;
                                            zznxVar = zznxVar8;
                                        }
                                        T t11 = t4;
                                        zznx zznxVar9 = zznxVar;
                                        if (objZza8 != null) {
                                            zznxVar9.zzb(t11, objZza8);
                                            return;
                                        }
                                        return;
                                    }
                                    zzmpVar = zzmpVar2;
                                    zznxVar4 = zznxVar;
                                    zzkvVarZzb = zzkvVarZzb;
                                    zzmpVar2 = zzmpVar;
                                    zzkpVar3 = zzkpVar2;
                                    zzkrVar2 = zzkrVar;
                                    zzkvVarZzb = zzkvVarZzb;
                                } catch (Throwable th7) {
                                    th = th7;
                                    zznxVar2 = zznxVar;
                                    zzmpVar = zzmpVar2;
                                    t5 = t4;
                                    zznxVar4 = zznxVar2;
                                    t2 = t5;
                                    zzmpVar2 = zzmpVar;
                                    i2 = zzmpVar2.zzl;
                                    objZza = objZza4;
                                    while (i2 < zzmpVar2.zzm) {
                                        objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                                        i2++;
                                        zzmpVar2 = this;
                                    }
                                    t3 = t2;
                                    if (objZza != null) {
                                        zznxVar4.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        t2 = t4;
                        zznxVar4 = zznxVar;
                        i2 = zzmpVar2.zzl;
                        objZza = objZza4;
                        while (i2 < zzmpVar2.zzm) {
                            objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                            i2++;
                            zzmpVar2 = this;
                        }
                        t3 = t2;
                        if (objZza != null) {
                            zznxVar4.zzb(t3, objZza);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                t2 = t;
            }
            i2 = zzmpVar2.zzl;
            objZza = objZza4;
            while (i2 < zzmpVar2.zzm) {
                objZza = zzmpVar2.zza(t2, zzmpVar2.zzk[i2], objZza, (zznx<UT, Object>) zznxVar4, t);
                i2++;
                zzmpVar2 = this;
            }
            t3 = t2;
            if (objZza != null) {
                zznxVar4.zzb(t3, objZza);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, byte[] bArr, int i2, int i3, zzjn zzjnVar) throws IOException {
        zza(t, bArr, i2, i3, 0, zzjnVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i2) {
        if (zzc((Object) t2, i2)) {
            long jZzc = zzc(i2) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zznd zzndVarZze = zze(i2);
                if (!zzc((Object) t, i2)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzndVarZze.zza();
                        zzndVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb((Object) t, i2);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzndVarZze.zza();
                    zzndVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzndVarZze.zza(object2, object);
                return;
            }
            e.f(androidx.activity.a.i(this.zzc[i2], "Source subfield ", " is present but null: ", String.valueOf(t2)));
        }
    }

    private final void zza(Object obj, int i2, zzna zznaVar) throws IOException {
        if (zzg(i2)) {
            zzny.zza(obj, i2 & 1048575, zznaVar.zzr());
        } else if (this.zzi) {
            zzny.zza(obj, i2 & 1048575, zznaVar.zzq());
        } else {
            zzny.zza(obj, i2 & 1048575, zznaVar.zzp());
        }
    }

    private final void zza(T t, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((Object) t, i2);
    }

    private final void zza(T t, int i2, int i3, Object obj) {
        zzb.putObject(t, zzc(i3) & 1048575, obj);
        zzb(t, i2, i3);
    }

    private final <K, V> void zza(zzos zzosVar, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            zzosVar.zza(i2, this.zzr.zza(zzf(i3)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i2, Object obj, zzos zzosVar) throws IOException {
        if (obj instanceof String) {
            zzosVar.zza(i2, (String) obj);
        } else {
            zzosVar.zza(i2, (zzjs) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, zzos zzosVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i2;
        int i3;
        int i4;
        Iterator itZzc;
        Map.Entry<?, ?> entry2;
        zzmp<T> zzmpVar = this;
        int i5 = 267386880;
        boolean z = true;
        int i6 = 1048575;
        if (zzosVar.zza() == 2) {
            zza(zzmpVar.zzp, t, zzosVar);
            if (zzmpVar.zzh) {
                zzkv<T> zzkvVarZza = zzmpVar.zzq.zza(t);
                if (zzkvVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry2 = null;
                } else {
                    itZzc = zzkvVarZza.zzc();
                    entry2 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry2 = null;
            }
            for (int length = zzmpVar.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzmpVar.zzc(length);
                int i7 = zzmpVar.zzc[length];
                while (entry2 != null && zzmpVar.zzq.zza(entry2) > i7) {
                    zzmpVar.zzq.zza(zzosVar, entry2);
                    entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzb(i7, zzny.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zze(i7, zzny.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzc(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzb(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zza(i7, zzny.zze(t, iZzc & 1048575), zzosVar);
                        }
                        break;
                    case 9:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzb(i7, zzny.zze(t, iZzc & 1048575), zzmpVar.zze(length));
                        }
                        break;
                    case 10:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, (zzjs) zzny.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzf(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzd(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzc(i7, zzny.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zze(i7, zzny.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zzd(i7, zzny.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzmpVar.zzc((Object) t, length)) {
                            zzosVar.zza(i7, zzny.zze(t, iZzc & 1048575), zzmpVar.zze(length));
                        }
                        break;
                    case 18:
                        zznf.zzb(zzmpVar.zzc[length], (List<Double>) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        zznf.zzf(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 20:
                        zznf.zzh(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 21:
                        zznf.zzn(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 22:
                        zznf.zzg(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 23:
                        zznf.zze(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 24:
                        zznf.zzd(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 25:
                        zznf.zza(zzmpVar.zzc[length], (List<Boolean>) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 26:
                        zznf.zzb(zzmpVar.zzc[length], (List<String>) zzny.zze(t, iZzc & 1048575), zzosVar);
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        zznf.zzb(zzmpVar.zzc[length], (List<?>) zzny.zze(t, iZzc & 1048575), zzosVar, (zznd<?>) zzmpVar.zze(length));
                        break;
                    case 28:
                        zznf.zza(zzmpVar.zzc[length], (List<zzjs>) zzny.zze(t, iZzc & 1048575), zzosVar);
                        break;
                    case 29:
                        zznf.zzm(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 30:
                        zznf.zzc(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 31:
                        zznf.zzi(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 32:
                        zznf.zzj(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 33:
                        zznf.zzk(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case 34:
                        zznf.zzl(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, false);
                        break;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        zznf.zzb(zzmpVar.zzc[length], (List<Double>) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 36:
                        zznf.zzf(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 37:
                        zznf.zzh(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 38:
                        zznf.zzn(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 39:
                        zznf.zzg(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 40:
                        zznf.zze(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        zznf.zzd(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 42:
                        zznf.zza(zzmpVar.zzc[length], (List<Boolean>) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 43:
                        zznf.zzm(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 44:
                        zznf.zzc(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 45:
                        zznf.zzi(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 46:
                        zznf.zzj(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 47:
                        zznf.zzk(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        zznf.zzl(zzmpVar.zzc[length], (List) zzny.zze(t, iZzc & 1048575), zzosVar, true);
                        break;
                    case 49:
                        zznf.zza(zzmpVar.zzc[length], (List<?>) zzny.zze(t, iZzc & 1048575), zzosVar, (zznd<?>) zzmpVar.zze(length));
                        break;
                    case 50:
                        zzmpVar.zza(zzosVar, i7, zzny.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzb(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zze(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzc(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 56:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 57:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzb(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zze(t, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zza(i7, zzny.zze(t, iZzc & 1048575), zzosVar);
                        }
                        break;
                    case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzb(i7, zzny.zze(t, iZzc & 1048575), zzmpVar.zze(length));
                        }
                        break;
                    case 61:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, (zzjs) zzny.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 62:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzf(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzd(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 65:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzc(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zze(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zzd(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzmpVar.zzc(t, i7, length)) {
                            zzosVar.zza(i7, zzny.zze(t, iZzc & 1048575), zzmpVar.zze(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                zzmpVar.zzq.zza(zzosVar, entry2);
                entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (zzmpVar.zzh) {
            zzkv<T> zzkvVarZza2 = zzmpVar.zzq.zza(t);
            if (zzkvVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzkvVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = zzmpVar.zzc.length;
        Unsafe unsafe = zzb;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i8 < length2) {
            int iZzc2 = zzmpVar.zzc(i8);
            int i11 = i5;
            int[] iArr = zzmpVar.zzc;
            int i12 = iArr[i8];
            int i13 = (iZzc2 & i11) >>> 20;
            boolean z2 = z;
            if (i13 <= 17) {
                int i14 = iArr[i8 + 2];
                int i15 = i14 & i6;
                if (i15 != i10) {
                    i9 = i15 == i6 ? 0 : unsafe.getInt(t, i15);
                    i10 = i15;
                }
                i2 = i10;
                i3 = i9;
                i4 = (z2 ? 1 : 0) << (i14 >>> 20);
            } else {
                i2 = i10;
                i3 = i9;
                i4 = 0;
            }
            while (entry != null && zzmpVar.zzq.zza(entry) <= i12) {
                zzmpVar.zzq.zza(zzosVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Iterator it2 = it;
            long j2 = iZzc2 & i6;
            switch (i13) {
                case 0:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, zzny.zza(t, j2));
                    }
                    break;
                case 1:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, zzny.zzb(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 2:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzb(i12, unsafe.getLong(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 3:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zze(i12, unsafe.getLong(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 4:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzc(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 5:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, unsafe.getLong(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 6:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzb(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 7:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, zzny.zzh(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 8:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zza(i12, unsafe.getObject(t, j2), zzosVar);
                    }
                    zzmpVar = this;
                    break;
                case 9:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzb(i12, unsafe.getObject(t, j2), zzmpVar.zze(i8));
                    }
                    break;
                case 10:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, (zzjs) unsafe.getObject(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 11:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzf(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 12:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 13:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzd(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 14:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzc(i12, unsafe.getLong(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 15:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zze(i12, unsafe.getInt(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 16:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zzd(i12, unsafe.getLong(t, j2));
                    }
                    zzmpVar = this;
                    break;
                case 17:
                    z = z2 ? 1 : 0;
                    if (zzmpVar.zza(t, i8, i2, i3, i4)) {
                        zzosVar.zza(i12, unsafe.getObject(t, j2), zzmpVar.zze(i8));
                    }
                    break;
                case 18:
                    z = z2 ? 1 : 0;
                    zznf.zzb(zzmpVar.zzc[i8], (List<Double>) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    z = z2 ? 1 : 0;
                    zznf.zzf(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 20:
                    z = z2 ? 1 : 0;
                    zznf.zzh(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 21:
                    z = z2 ? 1 : 0;
                    zznf.zzn(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 22:
                    z = z2 ? 1 : 0;
                    zznf.zzg(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 23:
                    z = z2 ? 1 : 0;
                    zznf.zze(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 24:
                    z = z2 ? 1 : 0;
                    zznf.zzd(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 25:
                    z = z2 ? 1 : 0;
                    zznf.zza(zzmpVar.zzc[i8], (List<Boolean>) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 26:
                    z = z2 ? 1 : 0;
                    zznf.zzb(zzmpVar.zzc[i8], (List<String>) unsafe.getObject(t, j2), zzosVar);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    z = z2 ? 1 : 0;
                    zznf.zzb(zzmpVar.zzc[i8], (List<?>) unsafe.getObject(t, j2), zzosVar, (zznd<?>) zzmpVar.zze(i8));
                    break;
                case 28:
                    z = z2 ? 1 : 0;
                    zznf.zza(zzmpVar.zzc[i8], (List<zzjs>) unsafe.getObject(t, j2), zzosVar);
                    break;
                case 29:
                    z = z2 ? 1 : 0;
                    zznf.zzm(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 30:
                    z = z2 ? 1 : 0;
                    zznf.zzc(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 31:
                    z = z2 ? 1 : 0;
                    zznf.zzi(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 32:
                    z = z2 ? 1 : 0;
                    zznf.zzj(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 33:
                    z = z2 ? 1 : 0;
                    zznf.zzk(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case 34:
                    z = z2 ? 1 : 0;
                    zznf.zzl(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    z = z2 ? 1 : 0;
                    zznf.zzb(zzmpVar.zzc[i8], (List<Double>) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 36:
                    z = z2 ? 1 : 0;
                    zznf.zzf(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 37:
                    z = z2 ? 1 : 0;
                    zznf.zzh(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 38:
                    z = z2 ? 1 : 0;
                    zznf.zzn(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 39:
                    z = z2 ? 1 : 0;
                    zznf.zzg(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 40:
                    z = z2 ? 1 : 0;
                    zznf.zze(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    z = z2 ? 1 : 0;
                    zznf.zzd(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 42:
                    z = z2 ? 1 : 0;
                    zznf.zza(zzmpVar.zzc[i8], (List<Boolean>) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 43:
                    z = z2 ? 1 : 0;
                    zznf.zzm(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 44:
                    z = z2 ? 1 : 0;
                    zznf.zzc(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 45:
                    z = z2 ? 1 : 0;
                    zznf.zzi(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 46:
                    z = z2 ? 1 : 0;
                    zznf.zzj(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case 47:
                    z = z2 ? 1 : 0;
                    zznf.zzk(zzmpVar.zzc[i8], (List) unsafe.getObject(t, j2), zzosVar, z);
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    int i16 = zzmpVar.zzc[i8];
                    List list = (List) unsafe.getObject(t, j2);
                    z = z2 ? 1 : 0;
                    zznf.zzl(i16, list, zzosVar, z);
                    break;
                case 49:
                    zznf.zza(zzmpVar.zzc[i8], (List<?>) unsafe.getObject(t, j2), zzosVar, (zznd<?>) zzmpVar.zze(i8));
                    z = z2 ? 1 : 0;
                    break;
                case 50:
                    zzmpVar.zza(zzosVar, i12, unsafe.getObject(t, j2), i8);
                    z = z2 ? 1 : 0;
                    break;
                case 51:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, zza(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 52:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, zzb(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 53:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzb(i12, zzd(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 54:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zze(i12, zzd(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 55:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzc(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 56:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, zzd(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 57:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzb(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 58:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, zze(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 59:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zza(i12, unsafe.getObject(t, j2), zzosVar);
                    }
                    z = z2 ? 1 : 0;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzb(i12, unsafe.getObject(t, j2), zzmpVar.zze(i8));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 61:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, (zzjs) unsafe.getObject(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 62:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzf(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 64:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzd(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 65:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzc(i12, zzd(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 66:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zze(i12, zzc(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 67:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zzd(i12, zzd(t, j2));
                    }
                    z = z2 ? 1 : 0;
                    break;
                case 68:
                    if (zzmpVar.zzc(t, i12, i8)) {
                        zzosVar.zza(i12, unsafe.getObject(t, j2), zzmpVar.zze(i8));
                    }
                    z = z2 ? 1 : 0;
                    break;
                default:
                    z = z2 ? 1 : 0;
                    break;
            }
            i8 += 3;
            i9 = i3;
            it = it2;
            i6 = 1048575;
            i10 = i2;
            entry = entry;
            i5 = i11;
        }
        Iterator it3 = it;
        while (entry != null) {
            zzmpVar.zzq.zza(zzosVar, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        zza(zzmpVar.zzp, t, zzosVar);
    }

    private static <UT, UB> void zza(zznx<UT, UB> zznxVar, T t, zzos zzosVar) throws IOException {
        zznxVar.zzb(zznxVar.zzd(t), zzosVar);
    }

    private final boolean zza(T t, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzc((Object) t, i2);
        }
        return (i4 & i5) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i2, zznd zzndVar) {
        return zzndVar.zze(zzny.zze(obj, i2 & 1048575));
    }
}
