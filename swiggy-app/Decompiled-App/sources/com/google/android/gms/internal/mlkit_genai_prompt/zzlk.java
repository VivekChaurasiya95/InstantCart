package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzlk extends zzkq {
    static final zzlk zzc;
    final transient zzki zzd;

    static {
        int i2 = zzki.zzd;
        zzc = new zzlk(zzld.zza, zzkw.zza);
    }

    public zzlk(zzki zzkiVar, Comparator comparator) {
        super(comparator);
        this.zzd = zzkiVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.NavigableSet
    public final Object ceiling(Object obj) {
        zzki zzkiVar = this.zzd;
        int iZzt = zzt(obj, true);
        if (iZzt == zzkiVar.size()) {
            return null;
        }
        return zzkiVar.get(iZzt);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.zzd, obj, ((zzkq) this).zza) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof zzkv) {
            collection = ((zzkv) collection).zza();
        }
        Comparator comparator = ((zzkq) this).zza;
        if (!zzlo.zza(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        zzlq zzlqVarListIterator = this.zzd.listIterator(0);
        Iterator it = collection.iterator();
        if (!zzlqVarListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = zzlqVarListIterator.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!zzlqVarListIterator.hasNext()) {
                        return false;
                    }
                    next2 = zzlqVarListIterator.next();
                } else {
                    if (iCompare != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        zzki zzkiVar = this.zzd;
        if (zzkiVar.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!zzlo.zza(((zzkq) this).zza, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            zzlq zzlqVarListIterator = zzkiVar.listIterator(0);
            while (zzlqVarListIterator.hasNext()) {
                E next = zzlqVarListIterator.next();
                Object next2 = it.next();
                if (next2 == null || ((zzkq) this).zza.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.zzd.get(0);
        }
        retrofit2.b.a();
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.NavigableSet
    public final Object floor(Object obj) {
        int iZzs = zzs(obj, true) - 1;
        if (iZzs == -1) {
            return null;
        }
        return this.zzd.get(iZzs);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.NavigableSet
    public final Object higher(Object obj) {
        zzki zzkiVar = this.zzd;
        int iZzt = zzt(obj, false);
        if (iZzt == zzkiVar.size()) {
            return null;
        }
        return zzkiVar.get(iZzt);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzd.listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            retrofit2.b.a();
            return null;
        }
        zzki zzkiVar = this.zzd;
        return zzkiVar.get(zzkiVar.size() - 1);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.NavigableSet
    public final Object lower(Object obj) {
        int iZzs = zzs(obj, false) - 1;
        if (iZzs == -1) {
            return null;
        }
        return this.zzd.get(iZzs);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzd.size();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zza(Object[] objArr, int i2) {
        return this.zzd.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzb() {
        return this.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final zzki zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    /* JADX INFO: renamed from: zze */
    public final zzlp iterator() {
        return this.zzd.listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final Object[] zzg() {
        return this.zzd.zzg();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq
    public final zzkq zzl() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(((zzkq) this).zza);
        return isEmpty() ? zzkq.zzq(comparatorReverseOrder) : new zzlk(this.zzd.zzh(), comparatorReverseOrder);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq
    public final zzkq zzm(Object obj, boolean z) {
        return zzu(0, zzs(obj, z));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq
    public final zzkq zzo(Object obj, boolean z, Object obj2, boolean z2) {
        return zzp(obj, z).zzm(obj2, z2);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq
    public final zzkq zzp(Object obj, boolean z) {
        return zzu(zzt(obj, z), this.zzd.size());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkq, java.util.NavigableSet
    /* JADX INFO: renamed from: zzr */
    public final zzlp descendingIterator() {
        return this.zzd.zzh().listIterator(0);
    }

    public final int zzs(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.zzd, obj, ((zzkq) this).zza);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int zzt(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.zzd, obj, ((zzkq) this).zza);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    public final zzlk zzu(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == this.zzd.size()) {
                return this;
            }
            i2 = 0;
        }
        if (i2 >= i3) {
            return zzkq.zzq(((zzkq) this).zza);
        }
        zzki zzkiVar = this.zzd;
        return new zzlk(zzkiVar.subList(i2, i3), ((zzkq) this).zza);
    }
}
