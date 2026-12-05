package com.google.android.gms.internal.measurement;

import defpackage.e;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzmr<T> implements zznd<T> {
    private final zzml zza;
    private final zznx<?, ?> zzb;
    private final boolean zzc;
    private final zzkr<?> zzd;

    private zzmr(zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzml zzmlVar) {
        this.zzb = zznxVar;
        this.zzc = zzkrVar.zza(zzmlVar);
        this.zzd = zzkrVar;
        this.zza = zzmlVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, byte[] bArr, int i2, int i3, zzjn zzjnVar) throws IOException {
        int iZzc;
        zzlc zzlcVar = (zzlc) t;
        zznw zznwVarZzd = zzlcVar.zzb;
        if (zznwVarZzd == zznw.zzc()) {
            zznwVarZzd = zznw.zzd();
            zzlcVar.zzb = zznwVarZzd;
        }
        zznw zznwVar = zznwVarZzd;
        ((zzlc.zzd) t).zza();
        zzlc.zzf zzfVar = null;
        while (i2 < i3) {
            int iZzc2 = zzjo.zzc(bArr, i2, zzjnVar);
            int i4 = zzjnVar.zza;
            if (i4 == 11) {
                byte[] bArr2 = bArr;
                int i5 = i3;
                zzjn zzjnVar2 = zzjnVar;
                int i6 = 0;
                zzjs zzjsVar = null;
                while (true) {
                    if (iZzc2 >= i5) {
                        iZzc = iZzc2;
                        break;
                    }
                    iZzc = zzjo.zzc(bArr2, iZzc2, zzjnVar2);
                    int i7 = zzjnVar2.zza;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 == 2) {
                        if (i9 != 0) {
                            if (i7 != 12) {
                                break;
                                break;
                            }
                            iZzc2 = zzjo.zza(i7, bArr2, iZzc, i5, zzjnVar2);
                        } else {
                            iZzc2 = zzjo.zzc(bArr2, iZzc, zzjnVar2);
                            i6 = zzjnVar2.zza;
                            zzfVar = (zzlc.zzf) this.zzd.zza(zzjnVar2.zzd, this.zza, i6);
                        }
                    } else {
                        if (i8 == 3) {
                            if (zzfVar != null) {
                                zzmz.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i9 == 2) {
                                iZzc2 = zzjo.zza(bArr2, iZzc, zzjnVar2);
                                zzjsVar = (zzjs) zzjnVar2.zzc;
                            }
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            iZzc2 = zzjo.zza(i7, bArr2, iZzc, i5, zzjnVar2);
                        }
                    }
                }
                if (zzjsVar != null) {
                    zznwVar.zza((i6 << 3) | 2, zzjsVar);
                }
                i2 = iZzc;
                bArr = bArr2;
                i3 = i5;
                zzjnVar = zzjnVar2;
            } else if ((i4 & 7) == 2) {
                zzfVar = (zzlc.zzf) this.zzd.zza(zzjnVar.zzd, this.zza, i4 >>> 3);
                if (zzfVar != null) {
                    zzmz.zza();
                    throw new NoSuchMethodError();
                }
                i2 = zzjo.zza(i4, bArr, iZzc2, i3, zznwVar, zzjnVar);
            } else {
                i2 = zzjo.zza(i4, bArr, iZzc2, i3, zzjnVar);
            }
        }
        if (i2 != i3) {
            throw zzlk.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zzd(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zze(T t) {
        return this.zzd.zza(t).zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    public static <T> zzmr<T> zza(zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzml zzmlVar) {
        return new zzmr<>(zznxVar, zzkrVar, zzmlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final T zza() {
        zzml zzmlVar = this.zza;
        if (zzmlVar instanceof zzlc) {
            return (T) ((zzlc) zzmlVar).zzce();
        }
        return (T) zzmlVar.zzci().zzaj();
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, T t2) {
        zznf.zza(this.zzb, t, t2);
        if (this.zzc) {
            zznf.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, zzna zznaVar, zzkp zzkpVar) throws IOException {
        boolean zZzt;
        zznx<?, ?> zznxVar = this.zzb;
        zzkr<?> zzkrVar = this.zzd;
        Object objZzc = zznxVar.zzc(t);
        zzkv<T> zzkvVarZzb = zzkrVar.zzb(t);
        while (zznaVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zznaVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzkrVar.zza(zzkpVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzkrVar.zza(zznaVar, objZza, zzkpVar, zzkvVarZzb);
                        } else {
                            zZzt = zznxVar.zza(objZzc, zznaVar, 0);
                        }
                    } else {
                        zZzt = zznaVar.zzt();
                    }
                    if (!zZzt) {
                        zznxVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    zzjs zzjsVarZzp = null;
                    while (zznaVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zznaVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zznaVar.zzj();
                            objZza2 = zzkrVar.zza(zzkpVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzkrVar.zza(zznaVar, objZza2, zzkpVar, zzkvVarZzb);
                            } else {
                                zzjsVarZzp = zznaVar.zzp();
                            }
                        } else if (!zznaVar.zzt()) {
                            break;
                        }
                    }
                    if (zznaVar.zzd() != 12) {
                        throw zzlk.zzb();
                    }
                    if (zzjsVarZzp != null) {
                        if (objZza2 != null) {
                            zzkrVar.zza(zzjsVarZzp, objZza2, zzkpVar, zzkvVarZzb);
                        } else {
                            zznxVar.zza(objZzc, iZzj, zzjsVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zznxVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zznxVar.zzb(t, objZzc);
                throw th;
            }
        }
        zznxVar.zzb(t, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zza(T t) {
        zznx<?, ?> zznxVar = this.zzb;
        int iZzb = zznxVar.zzb(zznxVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zza(t).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t, zzos zzosVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzkx zzkxVar = (zzkx) entry.getKey();
            if (zzkxVar.zzc() == zzop.MESSAGE && !zzkxVar.zze() && !zzkxVar.zzd()) {
                if (entry instanceof zzlo) {
                    zzosVar.zza(zzkxVar.zza(), (Object) ((zzlo) entry).zza().zzb());
                } else {
                    zzosVar.zza(zzkxVar.zza(), entry.getValue());
                }
            } else {
                e.f("Found invalid MessageSet item.");
                return;
            }
        }
        zznx<?, ?> zznxVar = this.zzb;
        zznxVar.zza(zznxVar.zzd(t), zzosVar);
    }
}
