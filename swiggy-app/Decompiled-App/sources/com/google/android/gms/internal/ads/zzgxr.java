package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxr implements zzhaq {
    private final zzgxq zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzgxr(zzgxq zzgxqVar) {
        zzgzf.zzc(zzgxqVar, "input");
        this.zza = zzgxqVar;
        zzgxqVar.zzd = this;
    }

    private final void zzO(Object obj, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        int i2 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzhawVar.zzh(obj, this, zzgycVar);
            if (this.zzb != this.zzc) {
                throw new zzgzh("Failed to parse the message.");
            }
            this.zzc = i2;
        } catch (Throwable th) {
            this.zzc = i2;
            throw th;
        }
    }

    private final void zzP(Object obj, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        zzgxq zzgxqVar = this.zza;
        int iZzm = zzgxqVar.zzm();
        if (zzgxqVar.zzb >= zzgxqVar.zzc) {
            d.g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iZzd = zzgxqVar.zzd(iZzm);
        zzgxqVar.zzb++;
        zzhawVar.zzh(obj, this, zzgycVar);
        zzgxqVar.zzy(0);
        zzgxqVar.zzb--;
        zzgxqVar.zzz(iZzd);
    }

    private final void zzQ(int i2) throws IOException {
        if (this.zza.zzc() == i2) {
            return;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final void zzR(int i2) throws IOException {
        if ((this.zzb & 7) == i2) {
            return;
        }
        d.c();
    }

    private static final void zzS(int i2) throws IOException {
        if ((i2 & 3) == 0) {
            return;
        }
        d.g("Failed to parse the message.");
    }

    private static final void zzT(int i2) throws IOException {
        if ((i2 & 7) == 0) {
            return;
        }
        d.g("Failed to parse the message.");
    }

    public static zzgxr zzq(zzgxq zzgxqVar) {
        zzgxr zzgxrVar = zzgxqVar.zzd;
        return zzgxrVar != null ? zzgxrVar : new zzgxr(zzgxqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzA(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgzs;
        int i2 = this.zzb;
        if (z) {
            zzgzs zzgzsVar = (zzgzs) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzT(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgzsVar.zzg(zzgxqVar.zzn());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgzsVar.zzg(zzgxqVar2.zzn());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzT(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Long.valueOf(zzgxqVar3.zzn()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Long.valueOf(zzgxqVar4.zzn()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzB(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyj;
        int i2 = this.zzb;
        if (z) {
            zzgyj zzgyjVar = (zzgyj) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzS(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgyjVar.zzh(zzgxqVar.zzb());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgyjVar.zzh(zzgxqVar2.zzb());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzS(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Float.valueOf(zzgxqVar3.zzb()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            if (i4 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Float.valueOf(zzgxqVar4.zzb()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    @Deprecated
    public final void zzC(List list, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        int iZzl;
        int i2 = this.zzb;
        if ((i2 & 7) != 3) {
            d.c();
            return;
        }
        do {
            Object objZze = zzhawVar.zze();
            zzO(objZze, zzhawVar, zzgycVar);
            zzhawVar.zzf(objZze);
            list.add(objZze);
            zzgxq zzgxqVar = this.zza;
            if (zzgxqVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZzl = zzgxqVar.zzl();
            }
        } while (iZzl == i2);
        this.zzd = iZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzD(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgytVar.zzi(zzgxqVar.zzg());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zzg());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zzg()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zzg()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzE(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgzs;
        int i2 = this.zzb;
        if (z) {
            zzgzs zzgzsVar = (zzgzs) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgzsVar.zzg(zzgxqVar.zzo());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgzsVar.zzg(zzgxqVar2.zzo());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Long.valueOf(zzgxqVar3.zzo()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Long.valueOf(zzgxqVar4.zzo()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzF(List list, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        int iZzl;
        int i2 = this.zzb;
        if ((i2 & 7) != 2) {
            d.c();
            return;
        }
        do {
            Object objZze = zzhawVar.zze();
            zzP(objZze, zzhawVar, zzgycVar);
            zzhawVar.zzf(objZze);
            list.add(objZze);
            zzgxq zzgxqVar = this.zza;
            if (zzgxqVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZzl = zzgxqVar.zzl();
            }
        } while (iZzl == i2);
        this.zzd = iZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzG(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzS(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgytVar.zzi(zzgxqVar.zzj());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zzj());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzS(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zzj()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            if (i4 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zzj()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzH(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgzs;
        int i2 = this.zzb;
        if (z) {
            zzgzs zzgzsVar = (zzgzs) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzT(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgzsVar.zzg(zzgxqVar.zzs());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgzsVar.zzg(zzgxqVar2.zzs());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzT(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Long.valueOf(zzgxqVar3.zzs()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Long.valueOf(zzgxqVar4.zzs()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzI(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgytVar.zzi(zzgxqVar.zzk());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zzk());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zzk()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zzk()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzJ(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgzs;
        int i2 = this.zzb;
        if (z) {
            zzgzs zzgzsVar = (zzgzs) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgzsVar.zzg(zzgxqVar.zzt());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgzsVar.zzg(zzgxqVar2.zzt());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Long.valueOf(zzgxqVar3.zzt()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Long.valueOf(zzgxqVar4.zzt()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    public final void zzK(List list, boolean z) throws IOException {
        int iZzl;
        int iZzl2;
        if ((this.zzb & 7) != 2) {
            d.c();
            return;
        }
        if ((list instanceof zzgzp) && !z) {
            zzgzp zzgzpVar = (zzgzp) list;
            do {
                zzp();
                zzgzpVar.zzb();
                zzgxq zzgxqVar = this.zza;
                if (zzgxqVar.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            do {
                list.add(z ? zzs() : zzr());
                zzgxq zzgxqVar2 = this.zza;
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar2.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzL(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgytVar.zzi(zzgxqVar.zzm());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zzm());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zzm()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zzm()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzM(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgzs;
        int i2 = this.zzb;
        if (z) {
            zzgzs zzgzsVar = (zzgzs) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgzsVar.zzg(zzgxqVar.zzu());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgzsVar.zzg(zzgxqVar2.zzu());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Long.valueOf(zzgxqVar3.zzu()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Long.valueOf(zzgxqVar4.zzu()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final boolean zzN() throws IOException {
        zzR(0);
        return this.zza.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final double zza() throws IOException {
        zzR(1);
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final float zzb() throws IOException {
        zzR(5);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzc() throws IOException {
        int iZzl = this.zzd;
        if (iZzl != 0) {
            this.zzb = iZzl;
            this.zzd = 0;
        } else {
            iZzl = this.zza.zzl();
            this.zzb = iZzl;
        }
        if (iZzl == 0 || iZzl == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZzl >>> 3;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zze() throws IOException {
        zzR(0);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzf() throws IOException {
        zzR(5);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzg() throws IOException {
        zzR(0);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzh() throws IOException {
        zzR(5);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzi() throws IOException {
        zzR(0);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final int zzj() throws IOException {
        zzR(0);
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final long zzk() throws IOException {
        zzR(1);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final long zzl() throws IOException {
        zzR(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final long zzm() throws IOException {
        zzR(1);
        return this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final long zzn() throws IOException {
        zzR(0);
        return this.zza.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final long zzo() throws IOException {
        zzR(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final zzgxk zzp() throws IOException {
        zzR(2);
        return this.zza.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final String zzr() throws IOException {
        zzR(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final String zzs() throws IOException {
        zzR(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzt(Object obj, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        zzR(3);
        zzO(obj, zzhawVar, zzgycVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzu(Object obj, zzhaw zzhawVar, zzgyc zzgycVar) throws IOException {
        zzR(2);
        zzP(obj, zzhawVar, zzgycVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzv(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgxa;
        int i2 = this.zzb;
        if (z) {
            zzgxa zzgxaVar = (zzgxa) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgxaVar.zzg(zzgxqVar.zzB());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgxaVar.zzg(zzgxqVar2.zzB());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Boolean.valueOf(zzgxqVar3.zzB()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Boolean.valueOf(zzgxqVar4.zzB()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzw(List list) throws IOException {
        int iZzl;
        if ((this.zzb & 7) != 2) {
            d.c();
            return;
        }
        do {
            list.add(zzp());
            zzgxq zzgxqVar = this.zza;
            if (zzgxqVar.zzA()) {
                return;
            } else {
                iZzl = zzgxqVar.zzl();
            }
        } while (iZzl == this.zzb);
        this.zzd = iZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzx(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgxz;
        int i2 = this.zzb;
        if (z) {
            zzgxz zzgxzVar = (zzgxz) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzT(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgxzVar.zzh(zzgxqVar.zza());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgxzVar.zzh(zzgxqVar2.zza());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzT(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Double.valueOf(zzgxqVar3.zza()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Double.valueOf(zzgxqVar4.zza()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzy(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar = this.zza;
                int iZzc = zzgxqVar.zzc() + zzgxqVar.zzm();
                do {
                    zzgytVar.zzi(zzgxqVar.zze());
                } while (zzgxqVar.zzc() < iZzc);
                zzQ(iZzc);
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zze());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    d.c();
                    return;
                }
                zzgxq zzgxqVar3 = this.zza;
                int iZzc2 = zzgxqVar3.zzc() + zzgxqVar3.zzm();
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zze()));
                } while (zzgxqVar3.zzc() < iZzc2);
                zzQ(iZzc2);
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zze()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final void zzz(List list) throws IOException {
        int iZzl;
        int iZzl2;
        boolean z = list instanceof zzgyt;
        int i2 = this.zzb;
        if (z) {
            zzgyt zzgytVar = (zzgyt) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzgxq zzgxqVar = this.zza;
                int iZzm = zzgxqVar.zzm();
                zzS(iZzm);
                int iZzc = zzgxqVar.zzc() + iZzm;
                do {
                    zzgytVar.zzi(zzgxqVar.zzf());
                } while (zzgxqVar.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar2 = this.zza;
                zzgytVar.zzi(zzgxqVar2.zzf());
                if (zzgxqVar2.zzA()) {
                    return;
                } else {
                    iZzl2 = zzgxqVar2.zzl();
                }
            } while (iZzl2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzgxq zzgxqVar3 = this.zza;
                int iZzm2 = zzgxqVar3.zzm();
                zzS(iZzm2);
                int iZzc2 = zzgxqVar3.zzc() + iZzm2;
                do {
                    list.add(Integer.valueOf(zzgxqVar3.zzf()));
                } while (zzgxqVar3.zzc() < iZzc2);
                return;
            }
            if (i4 != 5) {
                d.c();
                return;
            }
            do {
                zzgxq zzgxqVar4 = this.zza;
                list.add(Integer.valueOf(zzgxqVar4.zzf()));
                if (zzgxqVar4.zzA()) {
                    return;
                } else {
                    iZzl = zzgxqVar4.zzl();
                }
            } while (iZzl == this.zzb);
            iZzl2 = iZzl;
        }
        this.zzd = iZzl2;
    }
}
