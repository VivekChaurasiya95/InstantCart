package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzko implements zzos {
    private final zzkl zza;

    private zzko(zzkl zzklVar) {
        zzkl zzklVar2 = (zzkl) zzle.zza(zzklVar, "output");
        this.zza = zzklVar2;
        zzklVar2.zza = this;
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, List<Boolean> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzjq)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zza(i2, list.get(i3).booleanValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZza = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZza += zzkl.zza(list.get(i4).booleanValue());
            }
            this.zza.zzc(iZza);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).booleanValue());
                i3++;
            }
            return;
        }
        zzjq zzjqVar = (zzjq) list;
        if (!z) {
            while (i3 < zzjqVar.size()) {
                this.zza.zza(i2, zzjqVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZza2 = 0;
        for (int i5 = 0; i5 < zzjqVar.size(); i5++) {
            iZza2 += zzkl.zza(zzjqVar.zzb(i5));
        }
        this.zza.zzc(iZza2);
        while (i3 < zzjqVar.size()) {
            this.zza.zzb(zzjqVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, List<Double> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzkn)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).doubleValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZza = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZza += zzkl.zza(list.get(i4).doubleValue());
            }
            this.zza.zzc(iZza);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).doubleValue());
                i3++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z) {
            while (i3 < zzknVar.size()) {
                this.zza.zzb(i2, zzknVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZza2 = 0;
        for (int i5 = 0; i5 < zzknVar.size(); i5++) {
            iZza2 += zzkl.zza(zzknVar.zzb(i5));
        }
        this.zza.zzc(iZza2);
        while (i3 < zzknVar.size()) {
            this.zza.zzb(zzknVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzc(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzd = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzd += zzkl.zzd(list.get(i4).intValue());
            }
            this.zza.zzc(iZzd);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zzb(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzd2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZzd2 += zzkl.zzd(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZzd2);
        while (i3 < zzlfVar.size()) {
            this.zza.zzb(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzd(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zza(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZze = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZze += zzkl.zze(list.get(i4).intValue());
            }
            this.zza.zzc(iZze);
            while (i3 < list.size()) {
                this.zza.zza(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zza(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZze2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZze2 += zzkl.zze(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZze2);
        while (i3 < zzlfVar.size()) {
            this.zza.zza(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zze(int i2, List<Long> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlw)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zza(i2, list.get(i3).longValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzc = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzc += zzkl.zzc(list.get(i4).longValue());
            }
            this.zza.zzc(iZzc);
            while (i3 < list.size()) {
                this.zza.zza(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzlw zzlwVar = (zzlw) list;
        if (!z) {
            while (i3 < zzlwVar.size()) {
                this.zza.zza(i2, zzlwVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzc2 = 0;
        for (int i5 = 0; i5 < zzlwVar.size(); i5++) {
            iZzc2 += zzkl.zzc(zzlwVar.zzb(i5));
        }
        this.zza.zzc(iZzc2);
        while (i3 < zzlwVar.size()) {
            this.zza.zza(zzlwVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzf(int i2, List<Float> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlb)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).floatValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZza = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZza += zzkl.zza(list.get(i4).floatValue());
            }
            this.zza.zzc(iZza);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).floatValue());
                i3++;
            }
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        if (!z) {
            while (i3 < zzlbVar.size()) {
                this.zza.zzb(i2, zzlbVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZza2 = 0;
        for (int i5 = 0; i5 < zzlbVar.size(); i5++) {
            iZza2 += zzkl.zza(zzlbVar.zzb(i5));
        }
        this.zza.zzc(iZza2);
        while (i3 < zzlbVar.size()) {
            this.zza.zzb(zzlbVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzg(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzf = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzf += zzkl.zzf(list.get(i4).intValue());
            }
            this.zza.zzc(iZzf);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zzb(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzf2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZzf2 += zzkl.zzf(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZzf2);
        while (i3 < zzlfVar.size()) {
            this.zza.zzb(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzh(int i2, List<Long> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlw)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).longValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzd = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzd += zzkl.zzd(list.get(i4).longValue());
            }
            this.zza.zzc(iZzd);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzlw zzlwVar = (zzlw) list;
        if (!z) {
            while (i3 < zzlwVar.size()) {
                this.zza.zzb(i2, zzlwVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzd2 = 0;
        for (int i5 = 0; i5 < zzlwVar.size(); i5++) {
            iZzd2 += zzkl.zzd(zzlwVar.zzb(i5));
        }
        this.zza.zzc(iZzd2);
        while (i3 < zzlwVar.size()) {
            this.zza.zzb(zzlwVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzi(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zza(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzg = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzg += zzkl.zzg(list.get(i4).intValue());
            }
            this.zza.zzc(iZzg);
            while (i3 < list.size()) {
                this.zza.zza(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zza(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzg2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZzg2 += zzkl.zzg(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZzg2);
        while (i3 < zzlfVar.size()) {
            this.zza.zza(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzj(int i2, List<Long> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlw)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zza(i2, list.get(i3).longValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZze = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZze += zzkl.zze(list.get(i4).longValue());
            }
            this.zza.zzc(iZze);
            while (i3 < list.size()) {
                this.zza.zza(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzlw zzlwVar = (zzlw) list;
        if (!z) {
            while (i3 < zzlwVar.size()) {
                this.zza.zza(i2, zzlwVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZze2 = 0;
        for (int i5 = 0; i5 < zzlwVar.size(); i5++) {
            iZze2 += zzkl.zze(zzlwVar.zzb(i5));
        }
        this.zza.zzc(iZze2);
        while (i3 < zzlwVar.size()) {
            this.zza.zza(zzlwVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzk(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzk(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzh = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzh += zzkl.zzh(list.get(i4).intValue());
            }
            this.zza.zzc(iZzh);
            while (i3 < list.size()) {
                this.zza.zzk(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zzk(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzh2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZzh2 += zzkl.zzh(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZzh2);
        while (i3 < zzlfVar.size()) {
            this.zza.zzk(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzl(int i2, List<Long> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlw)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzh(i2, list.get(i3).longValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzf = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzf += zzkl.zzf(list.get(i4).longValue());
            }
            this.zza.zzc(iZzf);
            while (i3 < list.size()) {
                this.zza.zzh(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzlw zzlwVar = (zzlw) list;
        if (!z) {
            while (i3 < zzlwVar.size()) {
                this.zza.zzh(i2, zzlwVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzf2 = 0;
        for (int i5 = 0; i5 < zzlwVar.size(); i5++) {
            iZzf2 += zzkl.zzf(zzlwVar.zzb(i5));
        }
        this.zza.zzc(iZzf2);
        while (i3 < zzlwVar.size()) {
            this.zza.zzh(zzlwVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzm(int i2, List<Integer> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlf)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzd(i2, list.get(i3).intValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzj = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzj += zzkl.zzj(list.get(i4).intValue());
            }
            this.zza.zzc(iZzj);
            while (i3 < list.size()) {
                this.zza.zzc(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzlf zzlfVar = (zzlf) list;
        if (!z) {
            while (i3 < zzlfVar.size()) {
                this.zza.zzd(i2, zzlfVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzj2 = 0;
        for (int i5 = 0; i5 < zzlfVar.size(); i5++) {
            iZzj2 += zzkl.zzj(zzlfVar.zzb(i5));
        }
        this.zza.zzc(iZzj2);
        while (i3 < zzlfVar.size()) {
            this.zza.zzc(zzlfVar.zzb(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzn(int i2, List<Long> list, boolean z) throws IOException {
        int i3 = 0;
        if (!(list instanceof zzlw)) {
            if (!z) {
                while (i3 < list.size()) {
                    this.zza.zzb(i2, list.get(i3).longValue());
                    i3++;
                }
                return;
            }
            this.zza.zzc(i2, 2);
            int iZzg = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iZzg += zzkl.zzg(list.get(i4).longValue());
            }
            this.zza.zzc(iZzg);
            while (i3 < list.size()) {
                this.zza.zzb(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzlw zzlwVar = (zzlw) list;
        if (!z) {
            while (i3 < zzlwVar.size()) {
                this.zza.zzb(i2, zzlwVar.zzb(i3));
                i3++;
            }
            return;
        }
        this.zza.zzc(i2, 2);
        int iZzg2 = 0;
        for (int i5 = 0; i5 < zzlwVar.size(); i5++) {
            iZzg2 += zzkl.zzg(zzlwVar.zzb(i5));
        }
        this.zza.zzc(iZzg2);
        while (i3 < zzlwVar.size()) {
            this.zza.zzb(zzlwVar.zzb(i3));
            i3++;
        }
    }

    public static zzko zza(zzkl zzklVar) {
        zzko zzkoVar = zzklVar.zza;
        return zzkoVar != null ? zzkoVar : new zzko(zzklVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, int i3) throws IOException {
        this.zza.zza(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzc(int i2, int i3) throws IOException {
        this.zza.zzb(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzd(int i2, int i3) throws IOException {
        this.zza.zza(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zze(int i2, int i3) throws IOException {
        this.zza.zzk(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzf(int i2, int i3) throws IOException {
        this.zza.zzd(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, long j2) throws IOException {
        this.zza.zzb(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzc(int i2, long j2) throws IOException {
        this.zza.zza(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zze(int i2, long j2) throws IOException {
        this.zza.zzb(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, boolean z) throws IOException {
        this.zza.zza(i2, z);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzd(int i2, long j2) throws IOException {
        this.zza.zzh(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, Object obj, zznd zzndVar) throws IOException {
        this.zza.zza(i2, (zzml) obj, zzndVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, zzjs zzjsVar) throws IOException {
        this.zza.zza(i2, zzjsVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, List<?> list, zznd zzndVar) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzb(i2, list.get(i3), zzndVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, List<zzjs> list) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zza(i2, list.get(i3));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    @Deprecated
    public final void zzb(int i2) throws IOException {
        this.zza.zzc(i2, 3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, double d2) throws IOException {
        this.zza.zzb(i2, d2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zzb(int i2, List<String> list) throws IOException {
        int i3 = 0;
        if (list instanceof zzls) {
            zzls zzlsVar = (zzls) list;
            while (i3 < list.size()) {
                Object objZza = zzlsVar.zza(i3);
                boolean z = objZza instanceof String;
                zzkl zzklVar = this.zza;
                if (z) {
                    zzklVar.zza(i2, (String) objZza);
                } else {
                    zzklVar.zza(i2, (zzjs) objZza);
                }
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zza.zza(i2, list.get(i3));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    @Deprecated
    public final void zza(int i2) throws IOException {
        this.zza.zzc(i2, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, int i3) throws IOException {
        this.zza.zzb(i2, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, long j2) throws IOException {
        this.zza.zza(i2, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, float f2) throws IOException {
        this.zza.zzb(i2, f2);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, Object obj, zznd zzndVar) throws IOException {
        zzkl zzklVar = this.zza;
        zzklVar.zzc(i2, 3);
        zzndVar.zza((zzml) obj, zzklVar.zza);
        zzklVar.zzc(i2, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, List<?> list, zznd zzndVar) throws IOException {
        for (int i3 = 0; i3 < list.size(); i3++) {
            zza(i2, list.get(i3), zzndVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final <K, V> void zza(int i2, zzmc<K, V> zzmcVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zzc(i2, 2);
            this.zza.zzc(zzmd.zza(zzmcVar, entry.getKey(), entry.getValue()));
            zzmd.zza(this.zza, zzmcVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, Object obj) throws IOException {
        boolean z = obj instanceof zzjs;
        zzkl zzklVar = this.zza;
        if (z) {
            zzklVar.zzb(i2, (zzjs) obj);
        } else {
            zzklVar.zza(i2, (zzml) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final void zza(int i2, String str) throws IOException {
        this.zza.zza(i2, str);
    }
}
