package com.google.android.gms.internal.time;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzei extends zzha implements zzgw {
    protected final Object[] zza;
    protected final StringBuilder zzb;
    private int zzc;

    public zzei(zzfr zzfrVar, Object[] objArr, StringBuilder sb) {
        super(zzfrVar);
        this.zzc = 0;
        this.zza = objArr;
        this.zzb = sb;
    }

    public static StringBuilder zzb(zzen zzenVar, StringBuilder sb) {
        if (zzenVar.zzh() == null) {
            sb.append(zzer.zza(zzenVar.zzi()));
            return sb;
        }
        zzei zzeiVar = new zzei(zzenVar.zzh(), zzenVar.zzq(), sb);
        StringBuilder sb2 = (StringBuilder) zzeiVar.zzj();
        if (zzenVar.zzq().length > zzeiVar.zzh()) {
            sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        return sb2;
    }

    private static void zzm(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(zzer.zza(obj));
        sb.append("]");
    }

    @Override // com.google.android.gms.internal.time.zzha
    public final /* bridge */ /* synthetic */ Object zza() {
        zzi().zzd(this.zzb, zzk(), this.zzc, zzk().length());
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzha
    public final void zzc(int i2, int i3, zzgv zzgvVar) {
        zzi().zzd(this.zzb, zzk(), this.zzc, i2);
        zzgvVar.zze(this, this.zza);
        this.zzc = i3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    @Override // com.google.android.gms.internal.time.zzgw
    public final void zzd(Object obj, zzej zzejVar, zzek zzekVar) {
        boolean zIsValidCodePoint;
        int iOrdinal = zzejVar.zzd().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                zzm(this.zzb, obj, zzejVar.zze());
                return;
            }
        }
        StringBuilder sb = this.zzb;
        int iOrdinal2 = zzejVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (zzekVar.zzj()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && zzekVar.zze(128, false, false).equals(zzekVar)) {
                        zzer.zzb(sb, (Number) obj, zzekVar);
                        return;
                    }
                } else if (zzekVar.zzj()) {
                    sb.append(obj);
                    return;
                }
            } else if (zzekVar.zzj()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            zzer.zzc((Formattable) obj, sb, zzekVar);
            return;
        } else if (zzekVar.zzj()) {
            sb.append(zzer.zza(obj));
            return;
        }
        String strZze = zzejVar.zze();
        if (!zzekVar.zzj()) {
            int iZza = zzejVar.zza();
            if (zzekVar.zzk()) {
                iZza &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            zzekVar.zzh(sb2);
            sb2.append((char) iZza);
            strZze = sb2.toString();
        }
        sb.append(String.format(zzer.zza, strZze, obj));
    }

    @Override // com.google.android.gms.internal.time.zzgw
    public final void zze(Object obj, zzgt zzgtVar, zzek zzekVar) {
        if ((obj instanceof Date) || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb = new StringBuilder("%");
            zzekVar.zzh(sb);
            sb.append(true != zzekVar.zzk() ? 't' : 'T');
            sb.append(zzgtVar.zza());
            this.zzb.append(String.format(zzer.zza, sb.toString(), obj));
            return;
        }
        zzm(this.zzb, obj, "%t" + zzgtVar.zza());
    }

    @Override // com.google.android.gms.internal.time.zzgw
    public final void zzf() {
        this.zzb.append("[ERROR: MISSING LOG ARGUMENT]");
    }

    @Override // com.google.android.gms.internal.time.zzgw
    public final void zzg() {
        this.zzb.append("null");
    }
}
