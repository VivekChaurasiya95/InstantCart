package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvo implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzfvr zzb;

    public zzfvo(zzfvr zzfvrVar, CharSequence charSequence) {
        this.zza = charSequence;
        this.zzb = zzfvrVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzg(this.zza);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        zzfuu.zzb(sb, this, ", ");
        sb.append(']');
        return sb.toString();
    }
}
