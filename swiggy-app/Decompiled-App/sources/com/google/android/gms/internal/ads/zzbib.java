package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.b;
import com.google.android.gms.ads.internal.client.g1;
import com.google.android.gms.ads.internal.client.h1;
import com.google.android.gms.ads.internal.client.i1;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbib {
    private final zzbia zza;
    private final zzbgh zzc;
    private final List zzb = new ArrayList();
    private final w zzd = new w();
    private final List zze = new ArrayList();

    public zzbib(zzbia zzbiaVar) {
        zzbgg zzbgeVar;
        this.zza = zzbiaVar;
        zzbgh zzbghVar = null;
        try {
            List listZzu = zzbiaVar.zzu();
            if (listZzu != null) {
                for (Object obj : listZzu) {
                    if (obj instanceof IBinder) {
                        IBinder iBinder = (IBinder) obj;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzbgeVar = iInterfaceQueryLocalInterface instanceof zzbgg ? (zzbgg) iInterfaceQueryLocalInterface : new zzbge(iBinder);
                    } else {
                        zzbgeVar = null;
                    }
                    if (zzbgeVar != null) {
                        this.zzb.add(new zzbgh(zzbgeVar));
                    }
                }
            }
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        try {
            List listZzv = this.zza.zzv();
            if (listZzv != null) {
                for (Object obj2 : listZzv) {
                    h1 h1VarD = obj2 instanceof IBinder ? g1.d((IBinder) obj2) : null;
                    if (h1VarD != null) {
                        this.zze.add(new i1(h1VarD));
                    }
                }
            }
        } catch (RemoteException e3) {
            e.d("", e3);
        }
        try {
            zzbgg zzbggVarZzk = this.zza.zzk();
            if (zzbggVarZzk != null) {
                zzbghVar = new zzbgh(zzbggVarZzk);
            }
        } catch (RemoteException e4) {
            e.d("", e4);
        }
        this.zzc = zzbghVar;
        try {
            if (this.zza.zzi() != null) {
                new zzbga(this.zza.zzi());
            }
        } catch (RemoteException e5) {
            e.d("", e5);
        }
    }

    public final void performClick(Bundle bundle) {
        try {
            this.zza.zzz(bundle);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final boolean recordImpression(Bundle bundle) {
        try {
            return this.zza.zzJ(bundle);
        } catch (RemoteException e2) {
            e.d("", e2);
            return false;
        }
    }

    public final void reportTouchEvent(Bundle bundle) {
        try {
            this.zza.zzC(bundle);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final w zza() {
        try {
            zzbia zzbiaVar = this.zza;
            if (zzbiaVar.zzh() != null) {
                w wVar = this.zzd;
                v1 v1VarZzh = zzbiaVar.zzh();
                synchronized (wVar.f20269a) {
                    wVar.b = v1VarZzh;
                }
            }
        } catch (RemoteException e2) {
            e.d("Exception occurred while getting video controller", e2);
        }
        return this.zzd;
    }

    public final b zzb() {
        return this.zzc;
    }

    public final Double zzc() {
        try {
            double dZze = this.zza.zze();
            if (dZze == -1.0d) {
                return null;
            }
            return Double.valueOf(dZze);
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final Object zzd() {
        try {
            com.google.android.gms.dynamic.a aVarZzl = this.zza.zzl();
            if (aVarZzl != null) {
                return com.google.android.gms.dynamic.b.k(aVarZzl);
            }
            return null;
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zze() {
        try {
            return this.zza.zzn();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zzf() {
        try {
            return this.zza.zzo();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zzg() {
        try {
            return this.zza.zzp();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zzh() {
        try {
            return this.zza.zzq();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zzi() {
        try {
            return this.zza.zzs();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String zzj() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final List zzk() {
        return this.zzb;
    }
}
