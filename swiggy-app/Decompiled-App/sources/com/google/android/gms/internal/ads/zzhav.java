package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzhav extends zzgxk {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzgxk zzd;
    private final zzgxk zze;
    private final int zzf;
    private final int zzg;

    private zzhav(zzgxk zzgxkVar, zzgxk zzgxkVar2) {
        this.zzd = zzgxkVar;
        this.zze = zzgxkVar2;
        int iZzd = zzgxkVar.zzd();
        this.zzf = iZzd;
        this.zzc = zzgxkVar2.zzd() + iZzd;
        this.zzg = Math.max(zzgxkVar.zzf(), zzgxkVar2.zzf()) + 1;
    }

    public static zzgxk zzC(zzgxk zzgxkVar, zzgxk zzgxkVar2) {
        if (zzgxkVar2.zzd() == 0) {
            return zzgxkVar;
        }
        if (zzgxkVar.zzd() == 0) {
            return zzgxkVar2;
        }
        int iZzd = zzgxkVar2.zzd() + zzgxkVar.zzd();
        if (iZzd < 128) {
            return zzD(zzgxkVar, zzgxkVar2);
        }
        if (zzgxkVar instanceof zzhav) {
            zzhav zzhavVar = (zzhav) zzgxkVar;
            zzgxk zzgxkVar3 = zzhavVar.zze;
            if (zzgxkVar2.zzd() + zzgxkVar3.zzd() < 128) {
                return new zzhav(zzhavVar.zzd, zzD(zzgxkVar3, zzgxkVar2));
            }
            zzgxk zzgxkVar4 = zzhavVar.zzd;
            if (zzgxkVar4.zzf() > zzgxkVar3.zzf() && zzhavVar.zzg > zzgxkVar2.zzf()) {
                return new zzhav(zzgxkVar4, new zzhav(zzgxkVar3, zzgxkVar2));
            }
        }
        return iZzd >= zzc(Math.max(zzgxkVar.zzf(), zzgxkVar2.zzf()) + 1) ? new zzhav(zzgxkVar, zzgxkVar2) : zzhas.zza(new zzhas(null), zzgxkVar, zzgxkVar2);
    }

    private static zzgxk zzD(zzgxk zzgxkVar, zzgxk zzgxkVar2) {
        int iZzd = zzgxkVar.zzd();
        int iZzd2 = zzgxkVar2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        zzgxkVar.zzz(bArr, 0, 0, iZzd);
        zzgxkVar2.zzz(bArr, 0, iZzd, iZzd2);
        return new zzgxh(bArr);
    }

    public static int zzc(int i2) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i2 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxk)) {
            return false;
        }
        zzgxk zzgxkVar = (zzgxk) obj;
        int i2 = this.zzc;
        if (i2 != zzgxkVar.zzd()) {
            return false;
        }
        if (i2 == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzgxkVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        zzhau zzhauVar = null;
        zzhat zzhatVar = new zzhat(this, zzhauVar);
        zzgxg zzgxgVarZza = zzhatVar.next();
        zzhat zzhatVar2 = new zzhat(zzgxkVar, zzhauVar);
        zzgxg zzgxgVarZza2 = zzhatVar2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int iZzd = zzgxgVarZza.zzd() - i3;
            int iZzd2 = zzgxgVarZza2.zzd() - i4;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i3 == 0 ? zzgxgVarZza.zzg(zzgxgVarZza2, i4, iMin) : zzgxgVarZza2.zzg(zzgxgVarZza, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            if (i5 >= i2) {
                if (i5 == i2) {
                    return true;
                }
                kotlinx.io.a.z();
                return false;
            }
            if (iMin == iZzd) {
                i3 = 0;
                zzgxgVarZza = zzhatVar.next();
            } else {
                i3 += iMin;
                zzgxgVarZza = zzgxgVarZza;
            }
            if (iMin == iZzd2) {
                zzgxgVarZza2 = zzhatVar2.next();
                i4 = 0;
            } else {
                i4 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxk, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzhar(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final byte zza(int i2) {
        zzgxk.zzy(i2, this.zzc);
        return zzb(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final byte zzb(int i2) {
        int i3 = this.zzf;
        return i2 < i3 ? this.zzd.zzb(i2) : this.zze.zzb(i2 - i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        int i5 = i2 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            this.zzd.zze(bArr, i2, i3, i4);
        } else {
            if (i2 >= i6) {
                this.zze.zze(bArr, i2 - i6, i3, i4);
                return;
            }
            int i7 = i6 - i2;
            this.zzd.zze(bArr, i2, i3, i7);
            this.zze.zze(bArr, 0, i3 + i7, i4 - i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzi(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            return this.zzd.zzi(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.zze.zzi(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.zze.zzi(this.zzd.zzi(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final int zzj(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            return this.zzd.zzj(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.zze.zzj(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.zze.zzj(this.zzd.zzj(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final zzgxk zzk(int i2, int i3) {
        int i4 = this.zzc;
        int iZzq = zzgxk.zzq(i2, i3, i4);
        if (iZzq == 0) {
            return zzgxk.zzb;
        }
        if (iZzq == i4) {
            return this;
        }
        int i5 = this.zzf;
        if (i3 <= i5) {
            return this.zzd.zzk(i2, i3);
        }
        int i6 = i3 - i5;
        if (i2 >= i5) {
            return this.zze.zzk(i2 - i5, i6);
        }
        zzgxk zzgxkVar = this.zzd;
        return new zzhav(zzgxkVar.zzk(i2, zzgxkVar.zzd()), this.zze.zzk(0, i6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgxk
    public final zzgxq zzl() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        Object[] objArr = 0;
        zzhat zzhatVar = new zzhat(this, null);
        while (zzhatVar.hasNext()) {
            arrayList.add(zzhatVar.next().zzn());
        }
        int i2 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i2 = byteBuffer.hasArray() ? i2 | 1 : byteBuffer.isDirect() ? i2 | 2 : i2 | 4;
        }
        return i2 == 2 ? new zzgxm(arrayList, iRemaining, true, objArr == true ? 1 : 0) : zzgxq.zzG(new zzgzi(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final String zzm(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final ByteBuffer zzn() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final void zzo(zzgxb zzgxbVar) throws IOException {
        this.zzd.zzo(zzgxbVar);
        this.zze.zzo(zzgxbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    public final boolean zzp() {
        zzgxk zzgxkVar = this.zzd;
        zzgxk zzgxkVar2 = this.zze;
        return zzgxkVar2.zzj(zzgxkVar.zzj(0, 0, this.zzf), 0, zzgxkVar2.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxk
    /* JADX INFO: renamed from: zzs */
    public final zzgxf iterator() {
        return new zzhar(this);
    }
}
