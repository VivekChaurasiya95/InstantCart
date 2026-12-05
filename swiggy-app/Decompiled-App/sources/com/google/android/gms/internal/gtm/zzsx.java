package com.google.android.gms.internal.gtm;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzsx extends zzsq implements Set {
    private transient zzst zza;

    public static int zzf(int i2) {
        int iMax = Math.max(i2, 2);
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
            return iHighestOneBit;
        }
        if (iMax < 1073741824) {
            return 1073741824;
        }
        c.t("collection too large");
        return 0;
    }

    public static zzsx zzi(Object obj, Object obj2, Object obj3) {
        return zzl(3, "", "0", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }

    public static zzsx zzj(Object obj, Object obj2, Object obj3, Object obj4) {
        return zzl(4, APIConstants.HTTP_REQUEST_TYPE_GET, "HEAD", APIConstants.HTTP_REQUEST_TYPE_POST, "PUT");
    }

    private static zzsx zzl(int i2, Object... objArr) {
        if (i2 == 0) {
            return zztf.zza;
        }
        if (i2 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new zzth(obj);
        }
        int iZzf = zzf(i2);
        Object[] objArr2 = new Object[iZzf];
        int i3 = iZzf - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                c.s(l.i(i6, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iZza = zzsp.zza(iHashCode);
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
            obj4.getClass();
            return new zzth(obj4);
        }
        if (zzf(i5) < iZzf / 2) {
            return zzl(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new zztf(objArr, i4, objArr2, i3, i5);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzsx) && zzk() && ((zzsx) obj).zzk() && hashCode() != obj.hashCode()) {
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
        return zztg.zza(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzsq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zzd */
    public abstract zzti iterator();

    public final zzst zzg() {
        zzst zzstVar = this.zza;
        if (zzstVar != null) {
            return zzstVar;
        }
        zzst zzstVarZzh = zzh();
        this.zza = zzstVarZzh;
        return zzstVarZzh;
    }

    public zzst zzh() {
        Object[] array = toArray();
        int i2 = zzst.zzd;
        return zzst.zzg(array, array.length);
    }

    public boolean zzk() {
        return false;
    }
}
