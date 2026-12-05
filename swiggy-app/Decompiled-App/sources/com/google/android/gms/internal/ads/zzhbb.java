package com.google.android.gms.internal.ads;

import defpackage.e;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzhbb implements Iterator {
    final /* synthetic */ zzhbe zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zzb + 1;
        zzhbe zzhbeVar = this.zza;
        if (i2 >= zzhbeVar.zzb) {
            return !zzhbeVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzhbe zzhbeVar = this.zza;
        return i2 < zzhbeVar.zzb ? (zzhba) zzhbeVar.zza[i2] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            e.f("remove() was called before next()");
            return;
        }
        this.zzc = false;
        zzhbe zzhbeVar = this.zza;
        zzhbeVar.zzo();
        int i2 = this.zzb;
        if (i2 >= zzhbeVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i2 - 1;
            zzhbeVar.zzm(i2);
        }
    }
}
