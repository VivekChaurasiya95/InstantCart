package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.e;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.c;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import in.swiggy.android.widget.list.expandable.cta.di.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzau {
    public static i zza(final e eVar) {
        i iVar = new i();
        iVar.f21802a.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.zzah
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                e eVar2 = eVar;
                if (task.r()) {
                    eVar2.setResult(Status.f20586e);
                    return;
                }
                if (task.p()) {
                    eVar2.setFailedResult(Status.f20590i);
                    return;
                }
                Exception excM = task.m();
                if (excM instanceof ApiException) {
                    eVar2.setFailedResult(((ApiException) excM).f20577a);
                } else {
                    eVar2.setFailedResult(Status.f20588g);
                }
            }
        });
        return iVar;
    }

    public final q flushLocations(n nVar) {
        return ((f0) nVar).b.doWrite(new zzaj(this, nVar));
    }

    public final Location getLastLocation(n nVar) {
        c0.b(nVar != null, "GoogleApiClient parameter is required.");
        com.google.android.gms.common.api.i iVar = zzbp.zzb;
        nVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final LocationAvailability getLocationAvailability(n nVar) {
        c0.b(nVar != null, "GoogleApiClient parameter is required.");
        com.google.android.gms.common.api.i iVar = zzbp.zzb;
        nVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final q removeLocationUpdates(n nVar, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzao(this, nVar, pendingIntent));
    }

    public final q requestLocationUpdates(n nVar, LocationRequest locationRequest, c cVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            c0.j(looper, "invalid null looper");
        }
        return ((f0) nVar).b.doWrite(new zzak(this, nVar, a.s(looper, cVar, c.class.getSimpleName()), locationRequest));
    }

    public final q setMockLocation(n nVar, Location location) {
        return ((f0) nVar).b.doWrite(new zzar(this, nVar, location));
    }

    public final q setMockMode(n nVar, boolean z) {
        return ((f0) nVar).b.doWrite(new zzaq(this, nVar, z));
    }

    public final q removeLocationUpdates(n nVar, LocationCallback locationCallback) {
        return ((f0) nVar).b.doWrite(new zzap(this, nVar, locationCallback));
    }

    public final q removeLocationUpdates(n nVar, c cVar) {
        return ((f0) nVar).b.doWrite(new zzan(this, nVar, cVar));
    }

    public final q requestLocationUpdates(n nVar, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            c0.j(looper, "invalid null looper");
        }
        return ((f0) nVar).b.doWrite(new zzal(this, nVar, a.s(looper, locationCallback, "LocationCallback"), locationRequest));
    }

    public final q requestLocationUpdates(n nVar, LocationRequest locationRequest, c cVar) {
        Looper looperMyLooper = Looper.myLooper();
        c0.j(looperMyLooper, "invalid null looper");
        return ((f0) nVar).b.doWrite(new zzak(this, nVar, a.s(looperMyLooper, cVar, c.class.getSimpleName()), locationRequest));
    }

    public final q requestLocationUpdates(n nVar, LocationRequest locationRequest, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzam(this, nVar, pendingIntent, locationRequest));
    }
}
