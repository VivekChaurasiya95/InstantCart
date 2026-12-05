package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzni extends zznp {
    private final /* synthetic */ zzne zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzni(zzne zzneVar) {
        super(zzneVar);
        this.zza = zzneVar;
    }

    @Override // com.google.android.gms.internal.measurement.zznp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzng(this.zza);
    }
}
