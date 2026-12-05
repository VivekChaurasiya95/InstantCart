package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzki extends zzkd implements List, RandomAccess {
    private static final zzlq zza = new zzkf(zzld.zza, 0);
    public static final /* synthetic */ int zzd = 0;

    public static zzki zzj(Object[] objArr, int i2) {
        return i2 == 0 ? zzld.zza : new zzld(objArr, i2);
    }

    public static zzki zzk(Collection collection) {
        if (!(collection instanceof zzkd)) {
            Object[] array = collection.toArray();
            int length = array.length;
            zzkx.zzb(array, length);
            return zzj(array, length);
        }
        zzki zzkiVarZzd = ((zzkd) collection).zzd();
        if (!zzkiVarZzd.zzf()) {
            return zzkiVarZzd;
        }
        Object[] array2 = zzkiVarZzd.toArray();
        return zzj(array2, array2.length);
    }

    public static zzki zzl() {
        return zzld.zza;
    }

    public static zzki zzm(Object obj) {
        Object[] objArr = {obj};
        zzkx.zzb(objArr, 1);
        return zzj(objArr, 1);
    }

    public static zzki zzn(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {"auxiliary_lora_file", "auxiliary_drafter_lora_file", "auxiliary_session_state_file"};
        zzkx.zzb(objArr, 3);
        return zzj(objArr, 3);
    }

    public static Collector zzp() {
        return zzjp.zza();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i2 = 0; i2 < size; i2++) {
                if (!Objects.equals(get(i2), list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode = (iHashCode * 31) + get(i2).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (obj.equals(get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public int zza(Object[] objArr, int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i3] = get(i3);
        }
        return size;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    @Deprecated
    public final zzki zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    /* JADX INFO: renamed from: zze */
    public final zzlp iterator() {
        return listIterator(0);
    }

    public zzki zzh() {
        return size() <= 1 ? this : new zzkg(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public zzki subList(int i2, int i3) {
        zziw.zzg(i2, i3, size());
        int i4 = i3 - i2;
        if (i4 == size()) {
            return this;
        }
        return i4 == 0 ? zzld.zza : new zzkh(this, i2, i4);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
    public final zzlq listIterator(int i2) {
        zziw.zzb(i2, size(), FirebaseAnalytics.Param.INDEX);
        return isEmpty() ? zza : new zzkf(this, i2);
    }
}
