package com.google.android.gms.maps;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzai;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.internal.maps.zzan;
import com.google.android.gms.internal.maps.zzao;
import com.google.android.gms.internal.maps.zzaq;
import com.google.android.gms.internal.maps.zzar;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzm;
import com.google.android.gms.internal.maps.zzn;
import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import in.swiggy.android.mvvm.home.e1;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.maps.internal.d f21190a;
    public e1 b;

    public g(com.google.android.gms.maps.internal.d dVar) {
        new HashMap();
        new HashMap();
        c0.i(dVar);
        this.f21190a = dVar;
    }

    public final com.google.android.gms.maps.model.c a(CircleOptions circleOptions) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            zzc.zze(parcelZza, circleOptions);
            Parcel parcelZzJ = dVar.zzJ(35, parcelZza);
            zzn zznVarZzb = zzm.zzb(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.gms.maps.model.c(zznVarZzb);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final com.google.android.gms.maps.model.e b(MarkerOptions markerOptions) {
        if (markerOptions instanceof AdvancedMarkerOptions) {
            markerOptions.q = 1;
        }
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            zzc.zze(parcelZza, markerOptions);
            Parcel parcelZzJ = dVar.zzJ(11, parcelZza);
            zzaj zzajVarZzb = zzai.zzb(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            if (zzajVarZzb != null) {
                return markerOptions.q == 1 ? new com.google.android.gms.maps.model.a(zzajVarZzb) : new com.google.android.gms.maps.model.e(zzajVarZzb);
            }
            return null;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final com.google.android.gms.maps.model.f c(PolygonOptions polygonOptions) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            zzc.zze(parcelZza, polygonOptions);
            Parcel parcelZzJ = dVar.zzJ(10, parcelZza);
            zzao zzaoVarZzb = zzan.zzb(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.gms.maps.model.f(zzaoVarZzb);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final com.google.android.gms.maps.model.g d(PolylineOptions polylineOptions) {
        try {
            c0.j(polylineOptions, "PolylineOptions must not be null");
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            zzc.zze(parcelZza, polylineOptions);
            Parcel parcelZzJ = dVar.zzJ(9, parcelZza);
            zzar zzarVarZzb = zzaq.zzb(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            return new com.google.android.gms.maps.model.g(zzarVarZzb);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final void e(com.google.android.exoplayer2.text.pgs.c cVar, int i2, a aVar) {
        try {
            c0.j(cVar, "CameraUpdate must not be null.");
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            com.google.android.gms.dynamic.a aVar2 = (com.google.android.gms.dynamic.a) cVar.b;
            k kVar = aVar == null ? null : new k(aVar);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, aVar2);
            parcelZza.writeInt(i2);
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(7, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void f() {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            dVar.zzc(14, dVar.zza());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final CameraPosition g() {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZzJ = dVar.zzJ(1, dVar.zza());
            CameraPosition cameraPosition = (CameraPosition) zzc.zza(parcelZzJ, CameraPosition.CREATOR);
            parcelZzJ.recycle();
            return cameraPosition;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final e1 h() {
        com.google.android.gms.maps.internal.b bVar;
        try {
            if (this.b == null) {
                com.google.android.gms.maps.internal.d dVar = this.f21190a;
                Parcel parcelZzJ = dVar.zzJ(25, dVar.zza());
                IBinder strongBinder = parcelZzJ.readStrongBinder();
                if (strongBinder == null) {
                    bVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    bVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.maps.internal.b ? (com.google.android.gms.maps.internal.b) iInterfaceQueryLocalInterface : new com.google.android.gms.maps.internal.b(strongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
                }
                parcelZzJ.recycle();
                this.b = new e1(bVar);
            }
            return this.b;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final void i(com.google.android.exoplayer2.text.pgs.c cVar) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            com.google.android.gms.dynamic.a aVar = (com.google.android.gms.dynamic.a) cVar.b;
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, aVar);
            dVar.zzc(4, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void j(MapStyleOptions mapStyleOptions) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            zzc.zze(parcelZza, mapStyleOptions);
            Parcel parcelZzJ = dVar.zzJ(91, parcelZza);
            zzc.zzh(parcelZzJ);
            parcelZzJ.recycle();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void k(boolean z) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            int i2 = zzc.zza;
            parcelZza.writeInt(z ? 1 : 0);
            dVar.zzc(22, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void l(b bVar) {
        com.google.android.gms.maps.internal.d dVar = this.f21190a;
        try {
            if (bVar == null) {
                Parcel parcelZza = dVar.zza();
                zzc.zzg(parcelZza, null);
                dVar.zzc(99, parcelZza);
            } else {
                k kVar = new k(bVar);
                Parcel parcelZza2 = dVar.zza();
                zzc.zzg(parcelZza2, kVar);
                dVar.zzc(99, parcelZza2);
            }
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void m(c cVar) {
        com.google.android.gms.maps.internal.d dVar = this.f21190a;
        try {
            k kVar = new k(cVar);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(97, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void n(d dVar) {
        com.google.android.gms.maps.internal.d dVar2 = this.f21190a;
        try {
            k kVar = new k(dVar);
            Parcel parcelZza = dVar2.zza();
            zzc.zzg(parcelZza, kVar);
            dVar2.zzc(96, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void o(e eVar) {
        com.google.android.gms.maps.internal.d dVar = this.f21190a;
        try {
            k kVar = new k(eVar);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(28, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void p(f fVar) {
        com.google.android.gms.maps.internal.d dVar = this.f21190a;
        try {
            k kVar = new k(fVar);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(30, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void q(int i2, int i3, int i4, int i5) {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            Parcel parcelZza = dVar.zza();
            parcelZza.writeInt(i2);
            parcelZza.writeInt(i3);
            parcelZza.writeInt(i4);
            parcelZza.writeInt(i5);
            dVar.zzc(39, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void r() {
        try {
            com.google.android.gms.maps.internal.d dVar = this.f21190a;
            dVar.zzc(8, dVar.zza());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }
}
