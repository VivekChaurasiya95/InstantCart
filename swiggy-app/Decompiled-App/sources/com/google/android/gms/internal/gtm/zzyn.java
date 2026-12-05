package com.google.android.gms.internal.gtm;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyn extends zztn implements RandomAccess, zzyo {

    @Deprecated
    public static final zzyo zza;
    private static final zzyn zzb;
    private final List zzc;

    static {
        zzyn zzynVar = new zzyn(false);
        zzb = zzynVar;
        zza = zzynVar;
    }

    public zzyn(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        super(true);
        this.zzc = arrayList;
    }

    private static String zzj(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof zzud ? ((zzud) obj).zzm(zzye.zzb) : zzye.zzd((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        zza();
        this.zzc.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        zza();
        if (collection instanceof zzyo) {
            collection = ((zzyo) collection).zzh();
        }
        boolean zAddAll = this.zzc.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        zza();
        Object objRemove = this.zzc.remove(i2);
        ((AbstractList) this).modCount++;
        return zzj(objRemove);
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        zza();
        return zzj(this.zzc.set(i2, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.gtm.zzyd
    public final /* bridge */ /* synthetic */ zzyd zzd(int i2) {
        if (i2 < size()) {
            a.w();
            return null;
        }
        ArrayList arrayList = new ArrayList(i2);
        arrayList.addAll(this.zzc);
        return new zzyn(arrayList);
    }

    @Override // com.google.android.gms.internal.gtm.zzyo
    public final zzyo zze() {
        return zzc() ? new zzaap(this) : this;
    }

    @Override // com.google.android.gms.internal.gtm.zzyo
    public final Object zzf(int i2) {
        return this.zzc.get(i2);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final String get(int i2) {
        Object obj = this.zzc.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzud) {
            zzud zzudVar = (zzud) obj;
            String strZzm = zzudVar.zzm(zzye.zzb);
            if (zzudVar.zzi()) {
                this.zzc.set(i2, strZzm);
            }
            return strZzm;
        }
        byte[] bArr = (byte[]) obj;
        String strZzd = zzye.zzd(bArr);
        if (zzaaz.zze(bArr)) {
            this.zzc.set(i2, strZzd);
        }
        return strZzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzyo
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.gtm.zzyo
    public final void zzi(zzud zzudVar) {
        zza();
        this.zzc.add(zzudVar);
        ((AbstractList) this).modCount++;
    }

    public zzyn() {
        this(10);
    }

    private zzyn(ArrayList arrayList) {
        super(true);
        this.zzc = arrayList;
    }

    private zzyn(boolean z) {
        super(false);
        this.zzc = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.gtm.zztn, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
