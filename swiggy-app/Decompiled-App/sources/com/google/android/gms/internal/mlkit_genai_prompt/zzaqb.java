package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.e;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzaqb implements Iterator {
    final /* synthetic */ zzaqe zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzaqb(zzaqe zzaqeVar, zzaqd zzaqdVar) {
        Objects.requireNonNull(zzaqeVar);
        this.zza = zzaqeVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zzb + 1;
        zzaqe zzaqeVar = this.zza;
        if (i2 >= zzaqeVar.zzb) {
            return !zzaqeVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzaqe zzaqeVar = this.zza;
        return i2 < zzaqeVar.zzb ? (zzaqa) zzaqeVar.zza[i2] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            e.f("remove() was called before next()");
            return;
        }
        this.zzc = false;
        zzaqe zzaqeVar = this.zza;
        zzaqeVar.zzo();
        int i2 = this.zzb;
        if (i2 >= zzaqeVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i2 - 1;
            zzaqeVar.zzm(i2);
        }
    }
}
