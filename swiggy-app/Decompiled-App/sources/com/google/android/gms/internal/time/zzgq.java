package com.google.android.gms.internal.time;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzgq extends AbstractMap {
    private static final Comparator zza = new zzgn();
    private final Object[] zzb;
    private final int[] zzc;
    private final Set zzd;
    private Integer zze;
    private String zzf;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.time.zzgq, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.time.zzgq] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public zzgq(zzgq zzgqVar, zzgq zzgqVar2) {
        int i2;
        Object objZzc;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.zzd = new zzgp(abstractMap, -1);
        abstractMap.zze = null;
        abstractMap.zzf = null;
        int size = zzgqVar2.size() + zzgqVar.size();
        int i3 = zzgqVar.zzc[zzgqVar.size()] + zzgqVar2.zzc[zzgqVar2.size()];
        int i4 = size + 1;
        Object[] objArr2 = new Object[i3];
        int[] iArr = new int[i4];
        int i5 = 0;
        iArr[0] = size;
        Map.Entry entryZze = zzgqVar.zze(0);
        Map.Entry entryZze2 = zzgqVar2.zze(0);
        int i6 = 0;
        int i7 = 0;
        int iZzd = size;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (entryZze == null && entryZze2 == null) {
                break;
            }
            i8++;
            if (entryZze != null) {
                if (entryZze2 != null) {
                    int iCompareTo = ((String) entryZze.getKey()).compareTo((String) entryZze2.getKey());
                    if (iCompareTo == 0) {
                        int i10 = i6 + 1;
                        int i11 = i7 + 1;
                        objArr2[i8] = abstractMap.zzf((String) entryZze.getKey(), i8);
                        zzgp zzgpVar = (zzgp) entryZze.getValue();
                        zzgp zzgpVar2 = (zzgp) entryZze2.getValue();
                        int i12 = 0;
                        int i13 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            if (i12 >= zzgpVar.zza() - zzgpVar.zzb() && i13 >= zzgpVar2.zza() - zzgpVar2.zzb()) {
                                break;
                            }
                            int iCompare = i12 == zzgpVar.zza() - zzgpVar.zzb() ? i9 : i13 == zzgpVar2.zza() - zzgpVar2.zzb() ? -1 : 0;
                            iCompare = iCompare == 0 ? zzgs.zza.compare(zzgpVar.zzc(i12), zzgpVar2.zzc(i13)) : iCompare;
                            if (iCompare < 0) {
                                i2 = i12 + 1;
                                objZzc = zzgpVar.zzc(i12);
                            } else {
                                int i14 = i13 + 1;
                                Object objZzc2 = zzgpVar2.zzc(i13);
                                i13 = i14;
                                i2 = iCompare == 0 ? i12 + 1 : i12;
                                objZzc = objZzc2;
                            }
                            objArr2[iZzd] = objZzc;
                            i12 = i2;
                            iZzd++;
                            i9 = 1;
                            abstractMap = this;
                        }
                        iArr[i8] = iZzd;
                        entryZze = zzgqVar.zze(i11);
                        entryZze2 = zzgqVar2.zze(i10);
                        i7 = i11;
                        i6 = i10;
                        i5 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i5 = 0;
                        abstractMap = this;
                    }
                }
                i7++;
                iZzd = zzd(entryZze, i8, iZzd, objArr2, iArr);
                entryZze = zzgqVar.zze(i7);
                i5 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryZze;
            i6++;
            int iZzd2 = zzd(entryZze2, i8, iZzd, objArr2, iArr);
            entryZze2 = zzgqVar2.zze(i6);
            iZzd = iZzd2;
            entryZze = entry;
            i5 = 0;
            abstractMap = this;
        }
        int i15 = iArr[i5];
        int i16 = i15 - i8;
        if (i16 != 0) {
            for (int i17 = i5; i17 <= i8; i17++) {
                iArr[i17] = iArr[i17] - i16;
            }
            int i18 = iArr[i8];
            int i19 = i18 - i8;
            if (zzg(i3, i18)) {
                objArr = new Object[i18];
                System.arraycopy(objArr2, i5, objArr, i5, i8);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i15, objArr, i8, i19);
            objArr2 = objArr;
        }
        abstractMap.zzb = objArr2;
        int i20 = iArr[i5] + 1;
        abstractMap.zzc = zzg(i4, i20) ? Arrays.copyOf(iArr, i20) : iArr;
    }

    private final int zzd(Map.Entry entry, int i2, int i3, Object[] objArr, int[] iArr) {
        zzgp zzgpVar = (zzgp) entry.getValue();
        int iZza = zzgpVar.zza() - zzgpVar.zzb();
        System.arraycopy(zzgpVar.zzb.zzb, zzgpVar.zzb(), objArr, i3, iZza);
        objArr[i2] = zzf((String) entry.getKey(), i2);
        int i4 = i3 + iZza;
        iArr[i2 + 1] = i4;
        return i4;
    }

    private final Map.Entry zze(int i2) {
        if (i2 < this.zzc[0]) {
            return (Map.Entry) this.zzb[i2];
        }
        return null;
    }

    private final Map.Entry zzf(String str, int i2) {
        return new AbstractMap.SimpleImmutableEntry(str, new zzgp(this, i2));
    }

    private static boolean zzg(int i2, int i3) {
        return i2 > 16 && i2 * 9 > i3 * 10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zze == null) {
            this.zze = Integer.valueOf(super.hashCode());
        }
        return this.zze.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.zzf == null) {
            this.zzf = super.toString();
        }
        return this.zzf;
    }

    public zzgq(List list) {
        this.zzd = new zzgp(this, -1);
        this.zze = null;
        this.zzf = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.zzb = zzg(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.zzc = iArr;
                return;
            }
            zzgm.zza((zzgm) it2.next());
            throw null;
        }
        zzgm.zza((zzgm) it.next());
        throw null;
    }
}
