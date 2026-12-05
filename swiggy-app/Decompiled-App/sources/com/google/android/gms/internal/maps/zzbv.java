package com.google.android.gms.internal.maps;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbv extends zzbn {
    static final zzbn zza = new zzbv(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    private zzbv(Object obj, Object[] objArr, int i2) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object[]] */
    public static zzbv zzg(int i2, Object[] objArr, zzbm zzbmVar) {
        boolean z;
        int i3;
        int i4;
        short[] sArr;
        boolean z2;
        Object obj;
        boolean z3;
        ?? r16;
        int i5 = i2;
        Object[] objArrCopyOf = objArr;
        if (i5 == 0) {
            return (zzbv) zza;
        }
        zzbl zzblVar = null;
        ?? r2 = 0;
        zzbl zzblVar2 = null;
        zzbl zzblVar3 = null;
        boolean z4 = false;
        int i6 = 1;
        if (i5 == 1) {
            Object obj2 = objArrCopyOf[0];
            Objects.requireNonNull(obj2);
            Object obj3 = objArrCopyOf[1];
            Objects.requireNonNull(obj3);
            zzbf.zza(obj2, obj3);
            return new zzbv(null, objArrCopyOf, 1);
        }
        zzbc.zzb(i5, objArrCopyOf.length >> 1, FirebaseAnalytics.Param.INDEX);
        int iZzf = zzbo.zzf(i5);
        if (i5 == 1) {
            Object obj4 = objArrCopyOf[0];
            Objects.requireNonNull(obj4);
            Object obj5 = objArrCopyOf[1];
            Objects.requireNonNull(obj5);
            zzbf.zza(obj4, obj5);
            r16 = 0;
            i5 = 1;
            i3 = 1;
        } else {
            int i7 = iZzf - 1;
            if (iZzf <= 128) {
                byte[] bArr = new byte[iZzf];
                Arrays.fill(bArr, (byte) -1);
                int i8 = 0;
                int i9 = 0;
                while (i8 < i5) {
                    int i10 = i9 + i9;
                    int i11 = i8 + i8;
                    Object obj6 = objArrCopyOf[i11];
                    Objects.requireNonNull(obj6);
                    Object obj7 = objArrCopyOf[i11 ^ 1];
                    Objects.requireNonNull(obj7);
                    zzbf.zza(obj6, obj7);
                    int iZza = zzbg.zza(obj6.hashCode());
                    while (true) {
                        int i12 = iZza & i7;
                        z3 = z4;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            bArr[i12] = (byte) i10;
                            if (i9 < i8) {
                                objArrCopyOf[i10] = obj6;
                                objArrCopyOf[i10 ^ 1] = obj7;
                            }
                            i9++;
                            break;
                        }
                        if (obj6.equals(objArrCopyOf[i13 == true ? 1 : 0])) {
                            int i14 = ~i13;
                            Object obj8 = objArrCopyOf[i14 == true ? 1 : 0];
                            Objects.requireNonNull(obj8);
                            zzbl zzblVar4 = new zzbl(obj6, obj7, obj8);
                            objArrCopyOf[i14 == true ? 1 : 0] = obj7;
                            zzblVar2 = zzblVar4;
                            break;
                        }
                        iZza = i12 + 1;
                        z4 = z3;
                    }
                    i8++;
                    z4 = z3;
                }
                z = z4;
                obj = bArr;
                z2 = z;
                if (i9 == i5) {
                    i3 = 1;
                    r2 = obj;
                    r16 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z ? 1 : 0] = bArr;
                    sArr[1] = Integer.valueOf(i9);
                    sArr[2] = zzblVar2;
                    r2 = sArr;
                    i3 = 1;
                    r16 = z;
                }
            } else {
                z = false;
                if (iZzf <= 32768) {
                    sArr = new short[iZzf];
                    Arrays.fill(sArr, (short) -1);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i5; i16++) {
                        int i17 = i15 + i15;
                        int i18 = i16 + i16;
                        Object obj9 = objArrCopyOf[i18];
                        Objects.requireNonNull(obj9);
                        Object obj10 = objArrCopyOf[i18 ^ 1];
                        Objects.requireNonNull(obj10);
                        zzbf.zza(obj9, obj10);
                        int iZza2 = zzbg.zza(obj9.hashCode());
                        while (true) {
                            int i19 = iZza2 & i7;
                            char c2 = (char) sArr[i19];
                            if (c2 == 65535) {
                                sArr[i19] = (short) i17;
                                if (i15 < i16) {
                                    objArrCopyOf[i17] = obj9;
                                    objArrCopyOf[i17 ^ 1] = obj10;
                                }
                                i15++;
                                break;
                            }
                            if (obj9.equals(objArrCopyOf[c2])) {
                                int i20 = c2 ^ 1;
                                Object obj11 = objArrCopyOf[i20 == true ? 1 : 0];
                                Objects.requireNonNull(obj11);
                                zzbl zzblVar5 = new zzbl(obj9, obj10, obj11);
                                objArrCopyOf[i20 == true ? 1 : 0] = obj10;
                                zzblVar3 = zzblVar5;
                                break;
                            }
                            iZza2 = i19 + 1;
                        }
                    }
                    if (i15 == i5) {
                        r2 = sArr;
                        i3 = 1;
                        r16 = z;
                    } else {
                        obj = new Object[]{sArr, Integer.valueOf(i15), zzblVar3};
                        z2 = z;
                        i3 = 1;
                        r2 = obj;
                        r16 = z2;
                    }
                } else {
                    int[] iArr = new int[iZzf];
                    Arrays.fill(iArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i5) {
                        int i23 = i22 + i22;
                        int i24 = i21 + i21;
                        Object obj12 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj12);
                        Object obj13 = objArrCopyOf[i24 ^ i6];
                        Objects.requireNonNull(obj13);
                        zzbf.zza(obj12, obj13);
                        int iZza3 = zzbg.zza(obj12.hashCode());
                        while (true) {
                            int i25 = iZza3 & i7;
                            int i26 = iArr[i25];
                            if (i26 == -1) {
                                iArr[i25] = i23;
                                if (i22 < i21) {
                                    objArrCopyOf[i23] = obj12;
                                    objArrCopyOf[i23 ^ 1] = obj13;
                                }
                                i22++;
                                i4 = i6;
                                break;
                            }
                            i4 = i6;
                            if (obj12.equals(objArrCopyOf[i26])) {
                                int i27 = i26 ^ 1;
                                Object obj14 = objArrCopyOf[i27];
                                Objects.requireNonNull(obj14);
                                zzbl zzblVar6 = new zzbl(obj12, obj13, obj14);
                                objArrCopyOf[i27] = obj13;
                                zzblVar = zzblVar6;
                                break;
                            }
                            iZza3 = i25 + 1;
                            i6 = i4;
                        }
                        i21++;
                        i6 = i4;
                    }
                    i3 = i6;
                    if (i22 == i5) {
                        r2 = iArr;
                        r16 = z;
                    } else {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = iArr;
                        objArr2[i3] = Integer.valueOf(i22);
                        objArr2[2] = zzblVar;
                        r2 = objArr2;
                        r16 = z;
                    }
                }
            }
        }
        boolean z5 = r2 instanceof Object[];
        ?? r3 = r2;
        if (z5) {
            Object[] objArr3 = (Object[]) r2;
            zzbmVar.zzc = (zzbl) objArr3[2];
            Object obj15 = objArr3[r16];
            int iIntValue = ((Integer) objArr3[i3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r3 = obj15;
            i5 = iIntValue;
        }
        return new zzbv(r3, objArrCopyOf, i5);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.maps.zzbn, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i2 = this.zzd;
            Object[] objArr = this.zzb;
            if (i2 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.zzc;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iZza = zzbg.zza(obj.hashCode());
                    while (true) {
                        int i3 = iZza & length;
                        int i4 = bArr[i3] & 255;
                        if (i4 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i4])) {
                            obj2 = objArr[i4 ^ 1];
                        } else {
                            iZza = i3 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iZza2 = zzbg.zza(obj.hashCode());
                    while (true) {
                        int i5 = iZza2 & length2;
                        char c2 = (char) sArr[i5];
                        if (c2 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c2])) {
                            obj2 = objArr[c2 ^ 1];
                        } else {
                            iZza2 = i5 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iZza3 = zzbg.zza(obj.hashCode());
                    while (true) {
                        int i6 = iZza3 & length3;
                        int i7 = iArr[i6];
                        if (i7 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i7])) {
                            obj2 = objArr[i7 ^ 1];
                        } else {
                            iZza3 = i6 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.maps.zzbn
    public final zzbh zza() {
        return new zzbu(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.maps.zzbn
    public final zzbo zzd() {
        return new zzbs(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.maps.zzbn
    public final zzbo zze() {
        return new zzbt(this, new zzbu(this.zzb, 0, this.zzd));
    }
}
