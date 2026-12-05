package com.google.android.gms.internal.ads;

import defpackage.e;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzhah implements zzhaw {
    private final zzhad zza;
    private final zzhbi zzb;
    private final boolean zzc;
    private final zzgyd zzd;

    private zzhah(zzhbi zzhbiVar, zzgyd zzgydVar, zzhad zzhadVar) {
        this.zzb = zzhbiVar;
        this.zzc = zzhadVar instanceof zzgyo;
        this.zzd = zzgydVar;
        this.zza = zzhadVar;
    }

    public static zzhah zzc(zzhbi zzhbiVar, zzgyd zzgydVar, zzhad zzhadVar) {
        return new zzhah(zzhbiVar, zzgydVar, zzhadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final int zza(Object obj) {
        int iZzb = ((zzgys) obj).zzt.zzb();
        return this.zzc ? iZzb + ((zzgyo) obj).zza.zzd() : iZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final int zzb(Object obj) {
        int iHashCode = ((zzgys) obj).zzt.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzgyo) obj).zza.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final Object zze() {
        zzhad zzhadVar = this.zza;
        return zzhadVar instanceof zzgys ? ((zzgys) zzhadVar).zzbj() : zzhadVar.zzcY().zzbs();
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzf(Object obj) {
        this.zzb.zzi(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzg(Object obj, Object obj2) {
        zzhay.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzhay.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzh(Object obj, zzhaq zzhaqVar, zzgyc zzgycVar) throws IOException {
        this.zzb.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzi(Object obj, byte[] bArr, int i2, int i3, zzgwy zzgwyVar) throws IOException {
        zzgys zzgysVar = (zzgys) obj;
        if (zzgysVar.zzt == zzhbj.zzc()) {
            zzgysVar.zzt = zzhbj.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final void zzj(Object obj, zzhbx zzhbxVar) throws IOException {
        Iterator itZzf = ((zzgyo) obj).zza.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzgyg zzgygVar = (zzgyg) entry.getKey();
            if (zzgygVar.zzc() != zzhbw.MESSAGE || zzgygVar.zze() || zzgygVar.zzd()) {
                e.f("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzgzk) {
                zzhbxVar.zzw(zzgygVar.zza(), ((zzgzk) entry).zza().zzb());
            } else {
                zzhbxVar.zzw(zzgygVar.zza(), entry.getValue());
            }
        }
        ((zzgys) obj).zzt.zzk(zzhbxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final boolean zzk(Object obj, Object obj2) {
        if (!((zzgys) obj).zzt.equals(((zzgys) obj2).zzt)) {
            return false;
        }
        if (this.zzc) {
            return ((zzgyo) obj).zza.equals(((zzgyo) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzhaw
    public final boolean zzl(Object obj) {
        return ((zzgyo) obj).zza.zzi();
    }
}
