package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.WorkSource;
import androidx.appcompat.app.w;
import androidx.collection.z0;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.h;
import com.google.android.gms.common.internal.i;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p0;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.a;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzda extends i {
    public static final /* synthetic */ int zze = 0;
    private final z0 zzf;
    private final z0 zzg;
    private final z0 zzh;

    public zzda(Context context, Looper looper, h hVar, g gVar, p pVar) {
        super(context, looper, 23, hVar, gVar, pVar);
        this.zzf = new z0(0);
        this.zzg = new z0(0);
        this.zzh = new z0(0);
    }

    private final boolean zzE(Feature feature) {
        Feature feature2;
        Feature[] availableFeatures = getAvailableFeatures();
        if (availableFeatures == null) {
            return false;
        }
        int length = availableFeatures.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                feature2 = null;
                break;
            }
            feature2 = availableFeatures[i2];
            if (feature.f20572a.equals(feature2.f20572a)) {
                break;
            }
            i2++;
        }
        return feature2 != null && feature2.a() >= feature.a();
    }

    @Override // com.google.android.gms.common.internal.f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof zzo ? (zzo) iInterfaceQueryLocalInterface : new zzn(iBinder);
    }

    @Override // com.google.android.gms.common.internal.f
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.location.g.f21153g;
    }

    @Override // com.google.android.gms.common.internal.f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.f
    public final void onConnectionSuspended(int i2) {
        super.onConnectionSuspended(i2);
        synchronized (this.zzf) {
            this.zzf.clear();
        }
        synchronized (this.zzg) {
            this.zzg.clear();
        }
        synchronized (this.zzh) {
            this.zzh.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.f
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void zzA(boolean z, com.google.android.gms.tasks.i iVar) throws RemoteException {
        if (zzE(com.google.android.gms.location.g.f21150d)) {
            ((zzo) getService()).zzx(z, new zzcl(this, null, iVar));
        } else {
            ((zzo) getService()).zzw(z);
            iVar.b(null);
        }
    }

    public final void zzB(m mVar, boolean z, com.google.android.gms.tasks.i iVar) throws RemoteException {
        synchronized (this.zzg) {
            try {
                zzcw zzcwVar = (zzcw) this.zzg.remove(mVar);
                if (zzcwVar == null) {
                    iVar.b(Boolean.FALSE);
                    return;
                }
                zzcwVar.zzh();
                if (!z) {
                    iVar.b(Boolean.TRUE);
                } else if (zzE(com.google.android.gms.location.g.f21152f)) {
                    ((zzo) getService()).zzy(zzdb.zzb(null, zzcwVar, null, null), new zzcl(this, Boolean.TRUE, iVar));
                } else {
                    ((zzo) getService()).zzz(new zzdf(2, null, null, zzcwVar, null, new zzcn(Boolean.TRUE, iVar), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzC(m mVar, boolean z, com.google.android.gms.tasks.i iVar) throws RemoteException {
        synchronized (this.zzf) {
            try {
                zzcz zzczVar = (zzcz) this.zzf.remove(mVar);
                if (zzczVar == null) {
                    iVar.b(Boolean.FALSE);
                    return;
                }
                zzczVar.zzg();
                if (!z) {
                    iVar.b(Boolean.TRUE);
                } else if (zzE(com.google.android.gms.location.g.f21152f)) {
                    ((zzo) getService()).zzy(zzdb.zzc(null, zzczVar, null, null), new zzcl(this, Boolean.TRUE, iVar));
                } else {
                    ((zzo) getService()).zzz(new zzdf(2, null, zzczVar, null, null, new zzcn(Boolean.TRUE, iVar), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzD(PendingIntent pendingIntent, com.google.android.gms.tasks.i iVar, Object obj) throws RemoteException {
        if (zzE(com.google.android.gms.location.g.f21152f)) {
            ((zzo) getService()).zzy(zzdb.zza(pendingIntent, null, null), new zzcl(this, null, iVar));
        } else {
            ((zzo) getService()).zzz(new zzdf(2, null, null, null, pendingIntent, new zzcn(null, iVar), null));
        }
    }

    public final LocationAvailability zzp() throws RemoteException {
        return ((zzo) getService()).zzf(getContext().getPackageName());
    }

    public final void zzq(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, com.google.android.gms.tasks.i iVar) throws RemoteException {
        c0.j(geofencingRequest, "geofencingRequest can't be null.");
        c0.j(pendingIntent, "PendingIntent must be specified.");
        ((zzo) getService()).zzg(geofencingRequest, pendingIntent, new zzci(iVar));
    }

    public final void zzr(com.google.android.gms.tasks.i iVar) throws RemoteException {
        ((zzo) getService()).zzi(new zzcn(null, iVar));
    }

    public final void zzs(CurrentLocationRequest currentLocationRequest, a aVar, final com.google.android.gms.tasks.i iVar) throws RemoteException {
        int i2;
        boolean z;
        long jMin;
        long j2;
        getContext();
        if (zzE(com.google.android.gms.location.g.b)) {
            final n nVarZze = ((zzo) getService()).zze(currentLocationRequest, new zzcm(this, iVar));
            if (aVar != null) {
                ((l) aVar).f21811a.h(j.f21803a, new w(new com.google.android.gms.tasks.g() { // from class: com.google.android.gms.internal.location.zzcf
                    @Override // com.google.android.gms.tasks.g
                    public final void onCanceled() {
                        try {
                            p0 p0Var = (p0) nVarZze;
                            p0Var.zzC(2, p0Var.zza());
                        } catch (RemoteException unused) {
                        }
                    }
                }));
                return;
            }
            return;
        }
        o oVarT = in.swiggy.android.widget.list.expandable.cta.di.a.t(new zzcj(this, iVar), "GetCurrentLocation", zzdx.zza());
        final m mVarB = oVarT.b();
        mVarB.getClass();
        zzck zzckVar = new zzck(this, oVarT, iVar);
        com.google.android.gms.tasks.i iVar2 = new com.google.android.gms.tasks.i();
        int priority = currentLocationRequest.getPriority();
        com.google.android.gms.location.g.a(priority);
        long jA = currentLocationRequest.a();
        c0.b(jA > 0, "durationMillis must be greater than 0");
        int iX1 = currentLocationRequest.x1();
        org.slf4j.helpers.g.o0(iX1);
        long jY1 = currentLocationRequest.y1();
        c0.b(jY1 == -1 || jY1 >= 0, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
        boolean zZze = currentLocationRequest.zze();
        int iZza = currentLocationRequest.zza();
        if (iZza == 0 || iZza == 1) {
            i2 = iZza;
            z = true;
        } else if (iZza == 2) {
            iZza = 2;
            i2 = iZza;
            z = true;
        } else {
            i2 = iZza;
            z = false;
        }
        c0.c(z, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(iZza));
        String strZzd = Build.VERSION.SDK_INT < 30 ? currentLocationRequest.zzd() : null;
        WorkSource workSourceZ1 = currentLocationRequest.z1();
        if (0 == -1) {
            jMin = 0;
            j2 = 0;
        } else {
            jMin = priority != 105 ? Math.min(0L, 0L) : 0L;
            j2 = 0;
        }
        zzu(zzckVar, new LocationRequest(priority, j2, jMin, Math.max(j2, j2), Long.MAX_VALUE, jA, Integer.MAX_VALUE, b.DEFAULT_ASPECT_RATIO, true, jY1 == -1 ? j2 : jY1, iX1, i2, strZzd, zZze, new WorkSource(workSourceZ1), null), iVar2);
        iVar2.f21802a.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.zzcg
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                com.google.android.gms.tasks.i iVar3 = iVar;
                if (task.r()) {
                    return;
                }
                Exception excM = task.m();
                excM.getClass();
                iVar3.c(excM);
            }
        });
        if (aVar != null) {
            ((l) aVar).f21811a.h(j.f21803a, new w(new com.google.android.gms.tasks.g() { // from class: com.google.android.gms.internal.location.zzch
                @Override // com.google.android.gms.tasks.g
                public final void onCanceled() {
                    try {
                        this.zza.zzB(mVarB, true, new com.google.android.gms.tasks.i());
                    } catch (RemoteException unused) {
                    }
                }
            }));
        }
    }

    public final void zzt(LastLocationRequest lastLocationRequest, com.google.android.gms.tasks.i iVar) throws RemoteException {
        getContext();
        if (zzE(com.google.android.gms.location.g.f21149c)) {
            ((zzo) getService()).zzj(lastLocationRequest, new zzcm(this, iVar));
        } else {
            iVar.b(((zzo) getService()).zzd());
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    public final void zzu(zzcs zzcsVar, LocationRequest locationRequest, com.google.android.gms.tasks.i iVar) throws RemoteException {
        zzcw zzcwVar;
        long j2;
        o oVarZza = zzcsVar.zza();
        m mVarB = oVarZza.b();
        mVarB.getClass();
        boolean zZzE = zzE(com.google.android.gms.location.g.f21152f);
        synchronized (this.zzg) {
            try {
                zzcw zzcwVar2 = (zzcw) this.zzg.get(mVarB);
                if (zzcwVar2 == null || zZzE) {
                    zzcw zzcwVar3 = new zzcw(zzcsVar);
                    this.zzg.put(mVarB, zzcwVar3);
                    zzcwVar = zzcwVar3;
                } else {
                    zzcwVar2.zzg(oVarZza);
                    zzcwVar = zzcwVar2;
                    zzcwVar2 = null;
                }
                getContext();
                String strA = mVarB.a();
                if (zZzE) {
                    ((zzo) getService()).zzk(zzdb.zzb(zzcwVar2, zzcwVar, null, strA), locationRequest, new zzcl(this, null, iVar));
                } else {
                    zzo zzoVar = (zzo) getService();
                    int i2 = locationRequest.f21111a;
                    long j3 = locationRequest.b;
                    long j4 = locationRequest.f21112c;
                    long j5 = locationRequest.f21113d;
                    long jMin = j4;
                    long j6 = locationRequest.f21114e;
                    int i3 = locationRequest.f21115f;
                    float f2 = locationRequest.f21116g;
                    boolean z = locationRequest.f21117h;
                    long j7 = locationRequest.f21118i;
                    int i4 = locationRequest.f21119j;
                    int i5 = locationRequest.f21120k;
                    String str = locationRequest.f21121l;
                    boolean z2 = locationRequest.f21122m;
                    WorkSource workSource = locationRequest.n;
                    zzd zzdVar = locationRequest.o;
                    String str2 = Build.VERSION.SDK_INT < 30 ? null : str;
                    if (jMin == -1) {
                        jMin = j3;
                    } else {
                        if (i2 != 105) {
                            jMin = Math.min(jMin, j3);
                        }
                        long jMax = Math.max(j5, j3);
                        if (j7 == -1) {
                            j2 = j3;
                        } else {
                            j2 = j7;
                        }
                        zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i2, j3, jMin, jMax, Long.MAX_VALUE, j6, i3, f2, z, j2, i4, i5, str2, z2, new WorkSource(workSource), zzdVar)), null, zzcwVar, null, new zzcp(iVar, zzcwVar), strA));
                    }
                    long jMax2 = Math.max(j5, j3);
                    if (j7 == -1) {
                        j2 = j3;
                    } else {
                        j2 = j7;
                    }
                    zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i2, j3, jMin, jMax2, Long.MAX_VALUE, j6, i3, f2, z, j2, i4, i5, str2, z2, new WorkSource(workSource), zzdVar)), null, zzcwVar, null, new zzcp(iVar, zzcwVar), strA));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    public final void zzv(zzcs zzcsVar, LocationRequest locationRequest, com.google.android.gms.tasks.i iVar) throws RemoteException {
        zzcz zzczVar;
        long j2;
        o oVarZza = zzcsVar.zza();
        m mVarB = oVarZza.b();
        mVarB.getClass();
        boolean zZzE = zzE(com.google.android.gms.location.g.f21152f);
        synchronized (this.zzf) {
            try {
                zzcz zzczVar2 = (zzcz) this.zzf.get(mVarB);
                if (zzczVar2 == null || zZzE) {
                    zzcz zzczVar3 = new zzcz(zzcsVar);
                    this.zzf.put(mVarB, zzczVar3);
                    zzczVar = zzczVar3;
                } else {
                    zzczVar2.zzf(oVarZza);
                    zzczVar = zzczVar2;
                    zzczVar2 = null;
                }
                getContext();
                String strA = mVarB.a();
                if (zZzE) {
                    ((zzo) getService()).zzk(zzdb.zzc(zzczVar2, zzczVar, null, strA), locationRequest, new zzcl(this, null, iVar));
                } else {
                    zzo zzoVar = (zzo) getService();
                    int i2 = locationRequest.f21111a;
                    long j3 = locationRequest.b;
                    long jMin = locationRequest.f21112c;
                    long j4 = locationRequest.f21113d;
                    long j5 = locationRequest.f21114e;
                    int i3 = locationRequest.f21115f;
                    float f2 = locationRequest.f21116g;
                    boolean z = locationRequest.f21117h;
                    long j6 = locationRequest.f21118i;
                    int i4 = locationRequest.f21119j;
                    int i5 = locationRequest.f21120k;
                    String str = locationRequest.f21121l;
                    boolean z2 = locationRequest.f21122m;
                    WorkSource workSource = locationRequest.n;
                    zzd zzdVar = locationRequest.o;
                    String str2 = Build.VERSION.SDK_INT < 30 ? null : str;
                    if (jMin == -1) {
                        jMin = j3;
                    } else {
                        if (i2 != 105) {
                            jMin = Math.min(jMin, j3);
                        }
                        long jMax = Math.max(j4, j3);
                        if (j6 == -1) {
                            j2 = j3;
                        } else {
                            j2 = j6;
                        }
                        zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i2, j3, jMin, jMax, Long.MAX_VALUE, j5, i3, f2, z, j2, i4, i5, str2, z2, new WorkSource(workSource), zzdVar)), zzczVar, null, null, new zzco(iVar, zzczVar), strA));
                    }
                    long jMax2 = Math.max(j4, j3);
                    if (j6 == -1) {
                        j2 = j3;
                    } else {
                        j2 = j6;
                    }
                    zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i2, j3, jMin, jMax2, Long.MAX_VALUE, j5, i3, f2, z, j2, i4, i5, str2, z2, new WorkSource(workSource), zzdVar)), zzczVar, null, null, new zzco(iVar, zzczVar), strA));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzw(PendingIntent pendingIntent, LocationRequest locationRequest, com.google.android.gms.tasks.i iVar) throws RemoteException {
        getContext();
        if (zzE(com.google.android.gms.location.g.f21152f)) {
            ((zzo) getService()).zzk(zzdb.zza(pendingIntent, null, null), locationRequest, new zzcl(this, null, iVar));
            return;
        }
        zzo zzoVar = (zzo) getService();
        int i2 = locationRequest.f21111a;
        long j2 = locationRequest.b;
        long j3 = locationRequest.f21112c;
        long j4 = locationRequest.f21113d;
        long jMin = j3;
        long j5 = locationRequest.f21114e;
        int i3 = locationRequest.f21115f;
        float f2 = locationRequest.f21116g;
        boolean z = locationRequest.f21117h;
        long j6 = locationRequest.f21118i;
        int i4 = locationRequest.f21119j;
        int i5 = locationRequest.f21120k;
        String str = locationRequest.f21121l;
        boolean z2 = locationRequest.f21122m;
        WorkSource workSource = locationRequest.n;
        zzd zzdVar = locationRequest.o;
        String str2 = Build.VERSION.SDK_INT < 30 ? null : str;
        if (jMin == -1) {
            jMin = j2;
        } else if (i2 != 105) {
            jMin = Math.min(jMin, j2);
        }
        zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i2, j2, jMin, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f2, z, j6 == -1 ? j2 : j6, i4, i5, str2, z2, new WorkSource(workSource), zzdVar)), null, null, pendingIntent, new zzcn(null, iVar), androidx.camera.camera2.internal.l.i(pendingIntent.hashCode(), "PendingIntent@")));
    }

    public final void zzx(PendingIntent pendingIntent, com.google.android.gms.tasks.i iVar) throws RemoteException {
        c0.j(pendingIntent, "PendingIntent must be specified.");
        ((zzo) getService()).zzn(pendingIntent, new zzci(iVar), getContext().getPackageName());
    }

    public final void zzy(List list, com.google.android.gms.tasks.i iVar) throws RemoteException {
        c0.b((list == null || list.isEmpty()) ? false : true, "geofenceRequestIds can't be null nor empty.");
        ((zzo) getService()).zzo((String[]) list.toArray(new String[0]), new zzci(iVar), getContext().getPackageName());
    }

    public final void zzz(Location location, com.google.android.gms.tasks.i iVar) throws RemoteException {
        if (zzE(com.google.android.gms.location.g.f21151e)) {
            ((zzo) getService()).zzv(location, new zzcl(this, null, iVar));
        } else {
            ((zzo) getService()).zzu(location);
            iVar.b(null);
        }
    }
}
