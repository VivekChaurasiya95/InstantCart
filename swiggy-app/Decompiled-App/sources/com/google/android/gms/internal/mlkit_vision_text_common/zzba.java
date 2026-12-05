package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzba extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();
    transient int[] zza;
    transient Object[] zzb;
    transient Object[] zzc;
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;
    private transient Set zzh;
    private transient Set zzi;
    private transient Collection zzj;

    public zzba(int i2) {
        zzp(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] zzA() {
        int[] iArr = this.zza;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public static /* synthetic */ Object zzg(zzba zzbaVar, int i2) {
        return zzbaVar.zzB()[i2];
    }

    public static /* synthetic */ Object zzi(zzba zzbaVar) {
        Object obj = zzbaVar.zze;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static /* synthetic */ Object zzj(zzba zzbaVar, int i2) {
        return zzbaVar.zzC()[i2];
    }

    public static /* synthetic */ void zzn(zzba zzbaVar, int i2, Object obj) {
        zzbaVar.zzC()[i2] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzw(Object obj) {
        if (zzr()) {
            return -1;
        }
        int iZza = zzbc.zza(obj);
        int iZzv = zzv();
        Object obj2 = this.zze;
        Objects.requireNonNull(obj2);
        int iZzc = zzbb.zzc(obj2, iZza & iZzv);
        if (iZzc != 0) {
            int i2 = ~iZzv;
            int i3 = iZza & i2;
            do {
                int i4 = iZzc - 1;
                int i5 = zzA()[i4];
                if ((i5 & i2) == i3 && zzw.zza(obj, zzB()[i4])) {
                    return i4;
                }
                iZzc = i5 & iZzv;
            } while (iZzc != 0);
        }
        return -1;
    }

    private final int zzx(int i2, int i3, int i4, int i5) {
        int i6 = i3 - 1;
        Object objZzd = zzbb.zzd(i3);
        if (i5 != 0) {
            zzbb.zze(objZzd, i4 & i6, i5 + 1);
        }
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iZzc = zzbb.zzc(obj, i7);
            while (iZzc != 0) {
                int i8 = iZzc - 1;
                int i9 = iArrZzA[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iZzc2 = zzbb.zzc(objZzd, i11);
                zzbb.zze(objZzd, i11, iZzc);
                iArrZzA[i8] = ((~i6) & i10) | (iZzc2 & i6);
                iZzc = i9 & i2;
            }
        }
        this.zze = objZzd;
        zzz(i6);
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(Object obj) {
        if (!zzr()) {
            int iZzv = zzv();
            Object obj2 = this.zze;
            Objects.requireNonNull(obj2);
            int iZzb = zzbb.zzb(obj, null, iZzv, obj2, zzA(), zzB(), null);
            if (iZzb != -1) {
                Object obj3 = zzC()[iZzb];
                zzq(iZzb, iZzv);
                this.zzg--;
                zzo();
                return obj3;
            }
        }
        return zzd;
    }

    private final void zzz(int i2) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i2)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr()) {
            return;
        }
        zzo();
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = zzcq.zza(size(), 3, 1073741823);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(zzB(), 0, this.zzg, (Object) null);
        Arrays.fill(zzC(), 0, this.zzg, (Object) null);
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(zzA(), 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsKey(obj);
        }
        return zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.zzg; i2++) {
            if (zzw.zza(obj, zzC()[i2])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzau zzauVar = new zzau(this);
        this.zzi = zzauVar;
        return zzauVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzw = zzw(obj);
        if (iZzw == -1) {
            return null;
        }
        return zzC()[iZzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzax zzaxVar = new zzax(this);
        this.zzh = zzaxVar;
        return zzaxVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i2;
        if (zzr()) {
            zzx.zzd(zzr(), "Arrays already allocated");
            int i3 = this.zzf;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzbb.zzd(iMax2);
            zzz(iMax2 - 1);
            this.zza = new int[i3];
            this.zzb = new Object[i3];
            this.zzc = new Object[i3];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int i4 = this.zzg;
        int i5 = i4 + 1;
        int iZza = zzbc.zza(obj);
        int iZzv = zzv();
        int i6 = iZza & iZzv;
        Object obj3 = this.zze;
        Objects.requireNonNull(obj3);
        int iZzc = zzbb.zzc(obj3, i6);
        if (iZzc == 0) {
            if (i5 > iZzv) {
                iZzv = zzx(iZzv, zzbb.zza(iZzv), iZza, i4);
            } else {
                Object obj4 = this.zze;
                Objects.requireNonNull(obj4);
                zzbb.zze(obj4, i6, i5);
            }
            i2 = 1;
        } else {
            int i7 = ~iZzv;
            int i8 = iZza & i7;
            int i9 = 0;
            while (true) {
                int i10 = iZzc - 1;
                int i11 = iArrZzA[i10];
                i2 = 1;
                int i12 = i11 & i7;
                if (i12 == i8 && zzw.zza(obj, objArrZzB[i10])) {
                    Object obj5 = objArrZzC[i10];
                    objArrZzC[i10] = obj2;
                    return obj5;
                }
                int i13 = i11 & iZzv;
                i9++;
                if (i13 == 0) {
                    if (i9 < 9) {
                        if (i5 <= iZzv) {
                            iArrZzA[i10] = (i5 & iZzv) | i12;
                            break;
                        }
                        iZzv = zzx(iZzv, zzbb.zza(iZzv), iZza, i4);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                    int iZze = zze();
                    while (iZze >= 0) {
                        linkedHashMap.put(zzB()[iZze], zzC()[iZze]);
                        iZze = zzf(iZze);
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    zzo();
                    return linkedHashMap.put(obj, obj2);
                }
                iZzc = i13;
            }
        }
        int length = zzA().length;
        if (i5 > length) {
            int i14 = i2;
            int iMin = Math.min(1073741823, (Math.max(i14, length >>> 1) + length) | i14);
            if (iMin != length) {
                this.zza = Arrays.copyOf(zzA(), iMin);
                this.zzb = Arrays.copyOf(zzB(), iMin);
                this.zzc = Arrays.copyOf(zzC(), iMin);
            }
        }
        zzA()[i4] = (~iZzv) & iZza;
        zzB()[i4] = obj;
        zzC()[i4] = obj2;
        this.zzg = i5;
        zzo();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.remove(obj);
        }
        Object objZzy = zzy(obj);
        if (objZzy == zzd) {
            return null;
        }
        return objZzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzaz zzazVar = new zzaz(this);
        this.zzj = zzazVar;
        return zzazVar;
    }

    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    public final int zzf(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.zzg) {
            return i3;
        }
        return -1;
    }

    public final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzo() {
        this.zzf += 32;
    }

    public final void zzp(int i2) {
        this.zzf = zzcq.zza(i2, 1, 1073741823);
    }

    public final void zzq(int i2, int i3) {
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrZzB[i2] = null;
            objArrZzC[i2] = null;
            iArrZzA[i2] = 0;
            return;
        }
        int i5 = i2 + 1;
        Object obj2 = objArrZzB[i4];
        objArrZzB[i2] = obj2;
        objArrZzC[i2] = objArrZzC[i4];
        objArrZzB[i4] = null;
        objArrZzC[i4] = null;
        iArrZzA[i2] = iArrZzA[i4];
        iArrZzA[i4] = 0;
        int iZza = zzbc.zza(obj2) & i3;
        int iZzc = zzbb.zzc(obj, iZza);
        if (iZzc == size) {
            zzbb.zze(obj, iZza, i5);
            return;
        }
        while (true) {
            int i6 = iZzc - 1;
            int i7 = iArrZzA[i6];
            int i8 = i7 & i3;
            if (i8 == size) {
                iArrZzA[i6] = ((~i3) & i7) | (i5 & i3);
                return;
            }
            iZzc = i8;
        }
    }

    public final boolean zzr() {
        return this.zze == null;
    }

    public zzba() {
        zzp(3);
    }
}
