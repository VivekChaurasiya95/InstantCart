package com.google.android.gms.internal.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import com.airbnb.lottie.parser.l;
import com.google.android.exoplayer2.upstream.p;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.b;
import com.google.android.gms.location.c;
import com.google.android.gms.location.g;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.a;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzbp extends k implements b {
    static final h zza;
    public static final i zzb;

    static {
        h hVar = new h();
        zza = hVar;
        zzb = new i("LocationServices.API", new zzbm(), hVar);
    }

    public zzbp(Activity activity) {
        super(activity, activity, zzb, e.d1, j.f20687c);
    }

    private final Task zza(final LocationRequest locationRequest, o oVar) {
        final zzbo zzboVar = new zzbo(this, oVar, new zzbn() { // from class: com.google.android.gms.internal.location.zzax
            @Override // com.google.android.gms.internal.location.zzbn
            public final void zza(zzda zzdaVar, m mVar, boolean z, com.google.android.gms.tasks.i iVar) throws RemoteException {
                zzdaVar.zzB(mVar, z, iVar);
            }
        });
        s sVar = new s() { // from class: com.google.android.gms.internal.location.zzay
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzu(zzboVar, locationRequest, (com.google.android.gms.tasks.i) obj2);
            }
        };
        p pVarA = r.a();
        pVarA.c(sVar);
        pVarA.e(zzboVar);
        pVarA.f(oVar);
        pVarA.d(2436);
        return doRegisterEventListener(pVarA.b());
    }

    private final Task zzb(final LocationRequest locationRequest, o oVar) {
        final zzbo zzboVar = new zzbo(this, oVar, new zzbn() { // from class: com.google.android.gms.internal.location.zzbd
            @Override // com.google.android.gms.internal.location.zzbn
            public final void zza(zzda zzdaVar, m mVar, boolean z, com.google.android.gms.tasks.i iVar) throws RemoteException {
                zzdaVar.zzC(mVar, z, iVar);
            }
        });
        s sVar = new s() { // from class: com.google.android.gms.internal.location.zzbf
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzv(zzboVar, locationRequest, (com.google.android.gms.tasks.i) obj2);
            }
        };
        p pVarA = r.a();
        pVarA.c(sVar);
        pVarA.e(zzboVar);
        pVarA.f(oVar);
        pVarA.d(2435);
        return doRegisterEventListener(pVarA.b());
    }

    public final Task<Void> flushLocations() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzav
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzda) obj).zzr((com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2422;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.location.b
    public final Task<Location> getCurrentLocation(int i2, a aVar) {
        l lVar = new l();
        lVar.e(i2);
        CurrentLocationRequest currentLocationRequestB = lVar.b();
        if (aVar != null) {
            c0.b(!((com.google.android.gms.tasks.l) aVar).f21811a.q(), "cancellationToken may not be already canceled");
        }
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new zzbh(currentLocationRequestB, aVar);
        wVarBuilder.f20674d = 2415;
        Task<Location> taskDoRead = doRead(wVarBuilder.a());
        if (aVar == null) {
            return taskDoRead;
        }
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i(aVar);
        taskDoRead.j(new zzbi(iVar));
        return iVar.f21802a;
    }

    public final Task<Location> getLastLocation(final LastLocationRequest lastLocationRequest) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbj
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzt(lastLocationRequest, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2414;
        wVarBuilder.f20673c = new Feature[]{g.f21149c};
        return doRead(wVarBuilder.a());
    }

    public final Task<LocationAvailability> getLocationAvailability() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzba
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((com.google.android.gms.tasks.i) obj2).b(((zzda) obj).zzp());
            }
        };
        wVarBuilder.f20674d = 2416;
        return doRead(wVarBuilder.a());
    }

    @Override // com.google.android.gms.location.b
    public final Task<Void> removeLocationUpdates(c cVar) {
        return doUnregisterEventListener(in.swiggy.android.widget.list.expandable.cta.di.a.u(cVar, c.class.getSimpleName()), 2418).i(zzbk.zza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.location.zzbl
            @Override // com.google.android.gms.tasks.c
            public final Object then(Task task) {
                i iVar = zzbp.zzb;
                return null;
            }
        });
    }

    @Override // com.google.android.gms.location.b
    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, c cVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            c0.j(looper, "invalid null looper");
        }
        return zzb(locationRequest, in.swiggy.android.widget.list.expandable.cta.di.a.s(looper, cVar, c.class.getSimpleName()));
    }

    public final Task<Void> setMockLocation(final Location location) {
        c0.a(location != null);
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzaw
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzz(location, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2421;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> setMockMode(final boolean z) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbb
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzA(z, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2420;
        return doWrite(wVarBuilder.a());
    }

    public zzbp(Context context) {
        super(context, null, zzb, e.d1, j.f20687c);
    }

    @Override // com.google.android.gms.location.b
    public final Task<Void> removeLocationUpdates(LocationCallback locationCallback) {
        return doUnregisterEventListener(in.swiggy.android.widget.list.expandable.cta.di.a.u(locationCallback, "LocationCallback"), 2418).i(zzbk.zza, new com.google.android.gms.tasks.c() { // from class: com.google.android.gms.internal.location.zzbc
            @Override // com.google.android.gms.tasks.c
            public final Object then(Task task) {
                i iVar = zzbp.zzb;
                return null;
            }
        });
    }

    @Override // com.google.android.gms.location.b
    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            c0.j(looper, "invalid null looper");
        }
        return zza(locationRequest, in.swiggy.android.widget.list.expandable.cta.di.a.s(looper, locationCallback, "LocationCallback"));
    }

    public final Task<Void> removeLocationUpdates(final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbg
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzD(pendingIntent, (com.google.android.gms.tasks.i) obj2, null);
            }
        };
        wVarBuilder.f20674d = 2418;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> requestLocationUpdates(final LocationRequest locationRequest, final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzaz
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzw(pendingIntent, locationRequest, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2417;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.location.b
    public final Task<Location> getLastLocation() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbe
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzda) obj).zzt(new LastLocationRequest(Long.MAX_VALUE, 0, false, null, null), (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 2414;
        return doRead(wVarBuilder.a());
    }

    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, LocationCallback locationCallback) {
        return zza(locationRequest, in.swiggy.android.widget.list.expandable.cta.di.a.t(locationCallback, "LocationCallback", executor));
    }

    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, c cVar) {
        return zzb(locationRequest, in.swiggy.android.widget.list.expandable.cta.di.a.t(cVar, c.class.getSimpleName(), executor));
    }

    @Override // com.google.android.gms.location.b
    public final Task<Location> getCurrentLocation(CurrentLocationRequest currentLocationRequest, a aVar) {
        if (aVar != null) {
            c0.b(!((com.google.android.gms.tasks.l) aVar).f21811a.q(), "cancellationToken may not be already canceled");
        }
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new zzbh(currentLocationRequest, aVar);
        wVarBuilder.f20674d = 2415;
        Task<Location> taskDoRead = doRead(wVarBuilder.a());
        if (aVar == null) {
            return taskDoRead;
        }
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i(aVar);
        taskDoRead.j(new zzbi(iVar));
        return iVar.f21802a;
    }
}
