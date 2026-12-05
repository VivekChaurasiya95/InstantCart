package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzhat implements Iterator {
    private final ArrayDeque zza;
    private zzgxg zzb;

    public /* synthetic */ zzhat(zzgxk zzgxkVar, zzhau zzhauVar) {
        if (!(zzgxkVar instanceof zzhav)) {
            this.zza = null;
            this.zzb = (zzgxg) zzgxkVar;
            return;
        }
        zzhav zzhavVar = (zzhav) zzgxkVar;
        ArrayDeque arrayDeque = new ArrayDeque(zzhavVar.zzf());
        this.zza = arrayDeque;
        arrayDeque.push(zzhavVar);
        this.zzb = zzb(zzhavVar.zzd);
    }

    private final zzgxg zzb(zzgxk zzgxkVar) {
        while (zzgxkVar instanceof zzhav) {
            zzhav zzhavVar = (zzhav) zzgxkVar;
            this.zza.push(zzhavVar);
            zzgxkVar = zzhavVar.zzd;
        }
        return (zzgxg) zzgxkVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgxg next() {
        zzgxg zzgxgVarZzb;
        zzgxg zzgxgVar = this.zzb;
        zzgxg zzgxgVar2 = null;
        if (zzgxgVar == null) {
            b.a();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                zzgxgVarZzb = zzb(((zzhav) arrayDeque.pop()).zze);
            }
            this.zzb = zzgxgVar2;
            return zzgxgVar;
        } while (zzgxgVarZzb.zzd() == 0);
        zzgxgVar2 = zzgxgVarZzb;
        this.zzb = zzgxgVar2;
        return zzgxgVar;
    }
}
