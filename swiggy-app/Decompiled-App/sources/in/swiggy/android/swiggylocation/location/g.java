package in.swiggy.android.swiggylocation.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f64788a;
    public final /* synthetic */ LocationGps b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f64789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocationManager f64790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f64791e;

    public /* synthetic */ g(n nVar, LocationGps locationGps, Context context, LocationManager locationManager, long j2) {
        this.f64788a = nVar;
        this.b = locationGps;
        this.f64789c = context;
        this.f64790d = locationManager;
        this.f64791e = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object failure;
        boolean zK;
        n nVar = this.f64788a;
        LocationGps locationGps = this.b;
        Context context = this.f64789c;
        LocationManager locationManager = this.f64790d;
        Location location = (Location) obj;
        try {
            k kVar = Result.b;
            d dVar = new d(String.valueOf(location.getAccuracy()), 24);
            f fVarY = in.swiggy.android.widget.clustercard.di.a.y(location, locationGps, com.facebook.appevents.c.f(context, locationManager));
            e eVar = new e(dVar, fVarY);
            if (location.getAccuracy() > locationGps.getLocAccuracy() || System.currentTimeMillis() - location.getTime() > this.f64791e) {
                dVar.a();
                fVarY.a(String.valueOf(location.getAccuracy()));
                InvalidLocation invalidLocation = new InvalidLocation(new LocationData(location, eVar), null, 2);
                w.e("LOCRES", "addOnSuccessListener invalidData " + invalidLocation);
                zK = ((m) nVar).f87766d.k(invalidLocation, false);
            } else {
                fVarY.a(String.valueOf(location.getAccuracy()));
                LocationData locationData = new LocationData(location, eVar);
                w.e("LOCRES", "addOnSuccessListener locationData " + locationData);
                ((m) nVar).f87766d.g(locationData);
                zK = ((m) nVar).k0(null);
            }
            failure = Boolean.valueOf(zK);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.e("LOCRES", "addOnSuccessListener exception " + thA);
            ((m) nVar).k0(new InvalidLocation(null, thA, 1));
        }
        return Unit.f87273a;
    }
}
