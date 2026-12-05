package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxy implements zzhbx {
    private final zzgxx zza;

    private zzgxy(zzgxx zzgxxVar) {
        zzgzf.zzc(zzgxxVar, "output");
        this.zza = zzgxxVar;
        zzgxxVar.zze = this;
    }

    public static zzgxy zza(zzgxx zzgxxVar) {
        zzgxy zzgxyVar = zzgxxVar.zze;
        return zzgxyVar != null ? zzgxyVar : new zzgxy(zzgxxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzA(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzs)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzk(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        if (!z) {
            while (i3 < zzgzsVar.size()) {
                this.zza.zzj(i2, zzgzsVar.zza(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgzsVar.size(); i7++) {
            zzgzsVar.zza(i7);
            i6 += 8;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgzsVar.size()) {
            zzgxxVar2.zzk(zzgzsVar.zza(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzB(int i2, int i3) throws IOException {
        zzgxx zzgxxVar = this.zza;
        zzgxxVar.zzt(i2, (i3 >> 31) ^ (i3 + i3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzC(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzgxx zzgxxVar = this.zza;
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    zzgxxVar.zzt(i2, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar2 = this.zza;
            zzgxxVar2.zzs(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iZzD += zzgxx.zzD((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzgxxVar2.zzu(iZzD);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                zzgxxVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                zzgxx zzgxxVar3 = this.zza;
                int iZzd = zzgytVar.zzd(i3);
                zzgxxVar3.zzt(i2, (iZzd >> 31) ^ (iZzd + iZzd));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar4 = this.zza;
        zzgxxVar4.zzs(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzgytVar.size(); i5++) {
            int iZzd2 = zzgytVar.zzd(i5);
            iZzD2 += zzgxx.zzD((iZzd2 >> 31) ^ (iZzd2 + iZzd2));
        }
        zzgxxVar4.zzu(iZzD2);
        while (i3 < zzgytVar.size()) {
            int iZzd3 = zzgytVar.zzd(i3);
            zzgxxVar4.zzu((iZzd3 >> 31) ^ (iZzd3 + iZzd3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzD(int i2, long j2) throws IOException {
        zzgxx zzgxxVar = this.zza;
        zzgxxVar.zzv(i2, (j2 >> 63) ^ (j2 + j2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzE(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzs)) {
            if (!z) {
                while (i3 < list.size()) {
                    zzgxx zzgxxVar = this.zza;
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    zzgxxVar.zzv(i2, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar2 = this.zza;
            zzgxxVar2.zzs(i2, 2);
            int iZzE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iZzE += zzgxx.zzE((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzgxxVar2.zzu(iZzE);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                zzgxxVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i3++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        if (!z) {
            while (i3 < zzgzsVar.size()) {
                zzgxx zzgxxVar3 = this.zza;
                long jZza = zzgzsVar.zza(i3);
                zzgxxVar3.zzv(i2, (jZza >> 63) ^ (jZza + jZza));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar4 = this.zza;
        zzgxxVar4.zzs(i2, 2);
        int iZzE2 = 0;
        for (int i5 = 0; i5 < zzgzsVar.size(); i5++) {
            long jZza2 = zzgzsVar.zza(i5);
            iZzE2 += zzgxx.zzE((jZza2 >> 63) ^ (jZza2 + jZza2));
        }
        zzgxxVar4.zzu(iZzE2);
        while (i3 < zzgzsVar.size()) {
            long jZza3 = zzgzsVar.zza(i3);
            zzgxxVar4.zzw((jZza3 >> 63) ^ (jZza3 + jZza3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    @Deprecated
    public final void zzF(int i2) throws IOException {
        this.zza.zzs(i2, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzG(int i2, String str) throws IOException {
        this.zza.zzq(i2, str);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzH(int i2, List list) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzp)) {
            while (i3 < list.size()) {
                this.zza.zzq(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        zzgzp zzgzpVar = (zzgzp) list;
        while (i3 < list.size()) {
            Object objZzc = zzgzpVar.zzc();
            boolean z = objZzc instanceof String;
            zzgxx zzgxxVar = this.zza;
            if (z) {
                zzgxxVar.zzq(i2, (String) objZzc);
            } else {
                zzgxxVar.zzN(i2, (zzgxk) objZzc);
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzI(int i2, int i3) throws IOException {
        this.zza.zzt(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzJ(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzt(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int iZzD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzD += zzgxx.zzD(((Integer) list.get(i4)).intValue());
            }
            zzgxxVar.zzu(iZzD);
            while (i3 < list.size()) {
                zzgxxVar.zzu(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                this.zza.zzt(i2, zzgytVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int iZzD2 = 0;
        for (int i5 = 0; i5 < zzgytVar.size(); i5++) {
            iZzD2 += zzgxx.zzD(zzgytVar.zzd(i5));
        }
        zzgxxVar2.zzu(iZzD2);
        while (i3 < zzgytVar.size()) {
            zzgxxVar2.zzu(zzgytVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzK(int i2, long j2) throws IOException {
        this.zza.zzv(i2, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzL(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzs)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzv(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int iZzE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzE += zzgxx.zzE(((Long) list.get(i4)).longValue());
            }
            zzgxxVar.zzu(iZzE);
            while (i3 < list.size()) {
                zzgxxVar.zzw(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        if (!z) {
            while (i3 < zzgzsVar.size()) {
                this.zza.zzv(i2, zzgzsVar.zza(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int iZzE2 = 0;
        for (int i5 = 0; i5 < zzgzsVar.size(); i5++) {
            iZzE2 += zzgxx.zzE(zzgzsVar.zza(i5));
        }
        zzgxxVar2.zzu(iZzE2);
        while (i3 < zzgzsVar.size()) {
            zzgxxVar2.zzw(zzgzsVar.zza(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzb(int i2, boolean z) throws IOException {
        this.zza.zzM(i2, z);
    }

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
    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzc(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgxa)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzM(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                i4++;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzL(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        zzgxa zzgxaVar = (zzgxa) list;
        if (!z) {
            while (i3 < zzgxaVar.size()) {
                this.zza.zzM(i2, zzgxaVar.zzh(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgxaVar.size(); i7++) {
            zzgxaVar.zzh(i7);
            i6++;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgxaVar.size()) {
            zzgxxVar2.zzL(zzgxaVar.zzh(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzd(int i2, zzgxk zzgxkVar) throws IOException {
        this.zza.zzN(i2, zzgxkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zze(int i2, List list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zzN(i2, (zzgxk) list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzf(int i2, double d2) throws IOException {
        this.zza.zzj(i2, Double.doubleToRawLongBits(d2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzg(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgxz)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                i4 += 8;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        zzgxz zzgxzVar = (zzgxz) list;
        if (!z) {
            while (i3 < zzgxzVar.size()) {
                this.zza.zzj(i2, Double.doubleToRawLongBits(zzgxzVar.zzd(i3)));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgxzVar.size(); i7++) {
            zzgxzVar.zzd(i7);
            i6 += 8;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgxzVar.size()) {
            zzgxxVar2.zzk(Double.doubleToRawLongBits(zzgxzVar.zzd(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    @Deprecated
    public final void zzh(int i2) throws IOException {
        this.zza.zzs(i2, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzi(int i2, int i3) throws IOException {
        this.zza.zzl(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzj(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int iZzE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzE += zzgxx.zzE(((Integer) list.get(i4)).intValue());
            }
            zzgxxVar.zzu(iZzE);
            while (i3 < list.size()) {
                zzgxxVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                this.zza.zzl(i2, zzgytVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int iZzE2 = 0;
        for (int i5 = 0; i5 < zzgytVar.size(); i5++) {
            iZzE2 += zzgxx.zzE(zzgytVar.zzd(i5));
        }
        zzgxxVar2.zzu(iZzE2);
        while (i3 < zzgytVar.size()) {
            zzgxxVar2.zzm(zzgytVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzk(int i2, int i3) throws IOException {
        this.zza.zzh(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzl(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzi(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                this.zza.zzh(i2, zzgytVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgytVar.size(); i7++) {
            zzgytVar.zzd(i7);
            i6 += 4;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgytVar.size()) {
            zzgxxVar2.zzi(zzgytVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzm(int i2, long j2) throws IOException {
        this.zza.zzj(i2, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzn(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzs)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzj(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzk(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        if (!z) {
            while (i3 < zzgzsVar.size()) {
                this.zza.zzj(i2, zzgzsVar.zza(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgzsVar.size(); i7++) {
            zzgzsVar.zza(i7);
            i6 += 8;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgzsVar.size()) {
            zzgxxVar2.zzk(zzgzsVar.zza(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzo(int i2, float f2) throws IOException {
        this.zza.zzh(i2, Float.floatToRawIntBits(f2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzp(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyj)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                i4 += 4;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzi(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        zzgyj zzgyjVar = (zzgyj) list;
        if (!z) {
            while (i3 < zzgyjVar.size()) {
                this.zza.zzh(i2, Float.floatToRawIntBits(zzgyjVar.zzd(i3)));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgyjVar.size(); i7++) {
            zzgyjVar.zzd(i7);
            i6 += 4;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgyjVar.size()) {
            zzgxxVar2.zzi(Float.floatToRawIntBits(zzgyjVar.zzd(i3)));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzq(int i2, Object obj, zzhaw zzhawVar) throws IOException {
        zzgxx zzgxxVar = this.zza;
        zzgxxVar.zzs(i2, 3);
        zzhawVar.zzj((zzhad) obj, zzgxxVar.zze);
        zzgxxVar.zzs(i2, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzr(int i2, int i3) throws IOException {
        this.zza.zzl(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzs(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzl(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int iZzE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzE += zzgxx.zzE(((Integer) list.get(i4)).intValue());
            }
            zzgxxVar.zzu(iZzE);
            while (i3 < list.size()) {
                zzgxxVar.zzm(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                this.zza.zzl(i2, zzgytVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int iZzE2 = 0;
        for (int i5 = 0; i5 < zzgytVar.size(); i5++) {
            iZzE2 += zzgxx.zzE(zzgytVar.zzd(i5));
        }
        zzgxxVar2.zzu(iZzE2);
        while (i3 < zzgytVar.size()) {
            zzgxxVar2.zzm(zzgytVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzt(int i2, long j2) throws IOException {
        this.zza.zzv(i2, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzu(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgzs)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzv(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int iZzE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzE += zzgxx.zzE(((Long) list.get(i4)).longValue());
            }
            zzgxxVar.zzu(iZzE);
            while (i3 < list.size()) {
                zzgxxVar.zzw(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        zzgzs zzgzsVar = (zzgzs) list;
        if (!z) {
            while (i3 < zzgzsVar.size()) {
                this.zza.zzv(i2, zzgzsVar.zza(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int iZzE2 = 0;
        for (int i5 = 0; i5 < zzgzsVar.size(); i5++) {
            iZzE2 += zzgxx.zzE(zzgzsVar.zza(i5));
        }
        zzgxxVar2.zzu(iZzE2);
        while (i3 < zzgzsVar.size()) {
            zzgxxVar2.zzw(zzgzsVar.zza(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzv(int i2, Object obj, zzhaw zzhawVar) throws IOException {
        this.zza.zzn(i2, (zzhad) obj, zzhawVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzw(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzgxk;
        zzgxx zzgxxVar = this.zza;
        if (z) {
            zzgxxVar.zzp(i2, (zzgxk) obj);
        } else {
            zzgxxVar.zzo(i2, (zzhad) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzx(int i2, int i3) throws IOException {
        this.zza.zzh(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzy(int i2, List list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzgyt)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            zzgxx zzgxxVar = this.zza;
            zzgxxVar.zzs(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            zzgxxVar.zzu(i4);
            while (i3 < list.size()) {
                zzgxxVar.zzi(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        zzgyt zzgytVar = (zzgyt) list;
        if (!z) {
            while (i3 < zzgytVar.size()) {
                this.zza.zzh(i2, zzgytVar.zzd(i3));
                i3++;
            }
            return;
        }
        zzgxx zzgxxVar2 = this.zza;
        zzgxxVar2.zzs(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < zzgytVar.size(); i7++) {
            zzgytVar.zzd(i7);
            i6 += 4;
        }
        zzgxxVar2.zzu(i6);
        while (i3 < zzgytVar.size()) {
            zzgxxVar2.zzi(zzgytVar.zzd(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final void zzz(int i2, long j2) throws IOException {
        this.zza.zzj(i2, j2);
    }
}
