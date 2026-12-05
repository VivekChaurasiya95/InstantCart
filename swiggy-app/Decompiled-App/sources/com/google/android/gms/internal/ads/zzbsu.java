package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.e1;
import com.google.android.gms.ads.internal.client.e2;
import com.google.android.gms.ads.internal.client.g1;
import com.google.android.gms.ads.internal.client.h1;
import com.google.android.gms.ads.internal.client.i1;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.m;
import com.google.android.gms.ads.n;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.b;
import com.google.android.gms.ads.nativead.c;
import com.google.android.gms.ads.o;
import com.google.android.gms.ads.p;
import com.google.android.gms.ads.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsu extends NativeAd {
    private final zzbia zza;
    private final zzbst zzc;
    private final b zzd;
    private final List zzb = new ArrayList();
    private final List zze = new ArrayList();

    public zzbsu(zzbia zzbiaVar) {
        zzbst zzbstVar;
        this.zza = zzbiaVar;
        zzbsr zzbsrVar = null;
        try {
            List listZzu = zzbiaVar.zzu();
            if (listZzu != null) {
                for (Object obj : listZzu) {
                    zzbgg zzbggVarZzg = obj instanceof IBinder ? zzbgf.zzg((IBinder) obj) : null;
                    if (zzbggVarZzg != null) {
                        this.zzb.add(new zzbst(zzbggVarZzg));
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
            zzbstVar = zzbggVarZzk != null ? new zzbst(zzbggVarZzk) : null;
        } catch (RemoteException e4) {
            e.d("", e4);
        }
        this.zzc = zzbstVar;
        try {
            if (this.zza.zzi() != null) {
                zzbsrVar = new zzbsr(this.zza.zzi());
            }
        } catch (RemoteException e5) {
            e.d("", e5);
        }
        this.zzd = zzbsrVar;
    }

    public final void cancelUnconfirmedClick() {
        try {
            this.zza.zzw();
        } catch (RemoteException e2) {
            e.d("Failed to cancelUnconfirmedClick", e2);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void destroy() {
        try {
            this.zza.zzx();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final void enableCustomClickGesture() {
        try {
            this.zza.zzD();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final b getAdChoicesInfo() {
        return this.zzd;
    }

    public final String getAdvertiser() {
        try {
            return this.zza.zzn();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String getBody() {
        try {
            return this.zza.zzo();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String getCallToAction() {
        try {
            return this.zza.zzp();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final Bundle getExtras() {
        try {
            Bundle bundleZzf = this.zza.zzf();
            if (bundleZzf != null) {
                return bundleZzf;
            }
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        return new Bundle();
    }

    public final String getHeadline() {
        try {
            return this.zza.zzq();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final c getIcon() {
        return this.zzc;
    }

    public final List<c> getImages() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final m getMediaContent() {
        try {
            zzbia zzbiaVar = this.zza;
            if (zzbiaVar.zzj() != null) {
                return new e2(zzbiaVar.zzj(), null);
            }
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        return null;
    }

    public final List<o> getMuteThisAdReasons() {
        return this.zze;
    }

    public final String getPrice() {
        try {
            return this.zza.zzs();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final u getResponseInfo() {
        s1 s1VarZzg;
        try {
            s1VarZzg = this.zza.zzg();
        } catch (RemoteException e2) {
            e.d("", e2);
            s1VarZzg = null;
        }
        if (s1VarZzg != null) {
            return new u(s1VarZzg);
        }
        return null;
    }

    public final Double getStarRating() {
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

    public final String getStore() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final boolean isCustomClickGestureEnabled() {
        try {
            return this.zza.zzH();
        } catch (RemoteException e2) {
            e.d("", e2);
            return false;
        }
    }

    public final boolean isCustomMuteThisAdEnabled() {
        try {
            return this.zza.zzI();
        } catch (RemoteException e2) {
            e.d("", e2);
            return false;
        }
    }

    public final void muteThisAd(o oVar) {
        try {
            try {
                if (this.zza.zzI()) {
                    if (oVar == null) {
                        this.zza.zzy(null);
                        return;
                    } else if (oVar instanceof i1) {
                        this.zza.zzy(((i1) oVar).b);
                        return;
                    } else {
                        e.c("Use mute reason from UnifiedNativeAd.getMuteThisAdReasons() or null");
                        return;
                    }
                }
            } catch (RemoteException e2) {
                e.d("", e2);
            }
            e.c("Ad is not custom mute enabled");
        } catch (RemoteException e3) {
            e.d("", e3);
        }
    }

    public final void performClick(Bundle bundle) {
        try {
            this.zza.zzz(bundle);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final void recordCustomClickGesture() {
        try {
            this.zza.zzA();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.zza.zzB(bundle);
        } catch (RemoteException e2) {
            e.d("Failed to record native event", e2);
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

    public final void setMuteThisAdListener(n nVar) {
        try {
            this.zza.zzE(new e1("com.google.android.gms.ads.internal.client.IMuteThisAdListener"));
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final void setOnPaidEventListener(p pVar) {
        try {
            this.zza.zzF(new n2());
        } catch (RemoteException e2) {
            e.d("Failed to setOnPaidEventListener", e2);
        }
    }

    public final void setUnconfirmedClickListener(com.google.android.gms.ads.nativead.e eVar) {
        try {
            this.zza.zzG(new zzbtb(eVar));
        } catch (RemoteException e2) {
            e.d("Failed to setUnconfirmedClickListener", e2);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final /* bridge */ /* synthetic */ Object zza() {
        try {
            return this.zza.zzm();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }
}
