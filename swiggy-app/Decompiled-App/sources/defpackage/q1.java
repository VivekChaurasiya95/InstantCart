package defpackage;

import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 extends LocationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzbp f90870a;
    public final /* synthetic */ m b;

    public q1(zzbp zzbpVar, m mVar) {
        this.f90870a = zzbpVar;
        this.b = mVar;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationAvailability(LocationAvailability locationAvailability) {
        locationAvailability.getClass();
        if (locationAvailability.f21109d < 1000) {
            return;
        }
        m mVar = this.b;
        if (mVar.y()) {
            return;
        }
        this.f90870a.removeLocationUpdates(this);
        k kVar = Result.b;
        mVar.resumeWith(null);
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        locationResult.getClass();
        this.f90870a.removeLocationUpdates(this);
        m mVar = this.b;
        if (mVar.y()) {
            return;
        }
        k kVar = Result.b;
        mVar.resumeWith(locationResult.a());
    }
}
