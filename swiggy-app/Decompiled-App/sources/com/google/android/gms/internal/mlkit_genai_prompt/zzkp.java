package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzkp extends zzkd implements Set {
    private transient zzki zza;

    public static int zzh(int i2) {
        int iMax = Math.max(i2, 2);
        if (iMax >= 751619276) {
            zziw.zze(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzkp zzl(int i2, Object... objArr) {
        if (i2 == 0) {
            return zzlj.zza;
        }
        if (i2 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzlm(obj);
        }
        int iZzh = zzh(i2);
        Object[] objArr2 = new Object[iZzh];
        int i3 = iZzh - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object obj2 = objArr[i6];
            zzkx.zza(obj2, i6);
            int iHashCode = obj2.hashCode();
            int iZza = zzka.zza(iHashCode);
            while (true) {
                int i7 = iZza & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += iHashCode;
                    i5++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZza++;
            }
        }
        Arrays.fill(objArr, i5, i2, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzlm(obj4);
        }
        if (zzh(i5) < iZzh / 2) {
            return zzl(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new zzlj(objArr, i4, objArr2, i3, i5);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzkp) && zzk() && ((zzkp) obj).zzk() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzll.zza(this);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public zzki zzd() {
        zzki zzkiVar = this.zza;
        if (zzkiVar != null) {
            return zzkiVar;
        }
        zzki zzkiVarZzi = zzi();
        this.zza = zzkiVarZzi;
        return zzkiVarZzi;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public abstract zzlp iterator();

    public zzki zzi() {
        Object[] array = toArray();
        int i2 = zzki.zzd;
        return zzki.zzj(array, array.length);
    }

    public boolean zzk() {
        return false;
    }
}
