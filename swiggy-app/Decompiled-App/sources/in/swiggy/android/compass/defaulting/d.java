package in.swiggy.android.compass.defaulting;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;
import in.swiggy.koordinates.addressDefaulting.models.LastKnownLocationType;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.addressDefaulting.models.i;
import in.swiggy.koordinates.addressDefaulting.models.m;
import in.swiggy.koordinates.addressDefaulting.models.n;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import in.swiggy.koordinates.core.AddressAnnotations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33058a;
    public final LocationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f33059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.location.a f33060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.addressDefaulting.a f33061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f33063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f33064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.dataModels.i f33065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public GpsOffReason f33066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f33067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f33068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.dataModels.b f33069m;
    public final in.swiggy.koordinates.core.e n;

    public d(Context context, LocationManager locationManager, SharedPreferences sharedPreferences, in.swiggy.android.feature.location.a aVar, in.swiggy.koordinates.addressDefaulting.a aVar2) {
        long j2;
        int i2;
        context.getClass();
        locationManager.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        this.f33058a = context;
        this.b = locationManager;
        this.f33059c = sharedPreferences;
        this.f33060d = aVar;
        this.f33061e = aVar2;
        String string = sharedPreferences.getString("gps_timeout_in_seconds_v2", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        long j3 = 0;
        try {
            if (string == null) {
                j2 = Long.parseLong(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
            } else {
                try {
                    j2 = Long.parseLong(string);
                } catch (Exception unused) {
                    j2 = Long.parseLong(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
                }
            }
        } catch (Exception unused2) {
            j2 = 0;
        }
        long j4 = 1000 * j2;
        String string2 = sharedPreferences.getString("android_gps_retry_count_threshold_v2", "1");
        int i3 = 0;
        try {
            if (string2 == null) {
                i2 = Integer.parseInt("1");
            } else {
                try {
                    i2 = Integer.parseInt(string2);
                } catch (Exception unused3) {
                    i3 = Integer.parseInt("1");
                }
            }
            i3 = i2;
        } catch (Exception unused4) {
        }
        String string3 = sharedPreferences.getString("android_gps_last_known_location_time_threshold_in_min_v2", "10");
        try {
            if (string3 == null) {
                j3 = Long.parseLong("10");
            } else {
                try {
                    j3 = Long.parseLong(string3);
                } catch (Exception unused5) {
                    j3 = Long.parseLong("10");
                }
            }
        } catch (Exception unused6) {
        }
        this.f33069m = new in.swiggy.koordinates.compass.core.dataModels.b(j4, i3, j3 * 60000, Double.MAX_VALUE);
        this.n = new in.swiggy.koordinates.core.e(12.928393d, 77.693136d);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:63:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    public final Object a(in.swiggy.koordinates.compass.core.b bVar, ArrayList arrayList, in.swiggy.koordinates.core.a aVar, boolean z, in.swiggy.koordinates.compass.core.dataModels.i iVar, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AppDefaultingContext$performDefaulting$1 appDefaultingContext$performDefaulting$1;
        GpsOffReason gpsOffReason;
        in.swiggy.koordinates.core.e eVar;
        Object next;
        Object mVar;
        ListBuilder listBuilderA;
        i iVarB;
        in.swiggy.koordinates.compass.core.dataModels.i iVar2;
        boolean z2;
        String str;
        String str2;
        double d2;
        double d3;
        double d4;
        double d5;
        ArrayList arrayList2 = arrayList;
        boolean z3 = z;
        if (continuationImpl instanceof AppDefaultingContext$performDefaulting$1) {
            appDefaultingContext$performDefaulting$1 = (AppDefaultingContext$performDefaulting$1) continuationImpl;
            int i2 = appDefaultingContext$performDefaulting$1.f33056f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appDefaultingContext$performDefaulting$1.f33056f = i2 - Integer.MIN_VALUE;
            } else {
                appDefaultingContext$performDefaulting$1 = new AppDefaultingContext$performDefaulting$1(this, continuationImpl);
            }
        } else {
            appDefaultingContext$performDefaulting$1 = new AppDefaultingContext$performDefaulting$1(this, continuationImpl);
        }
        Object objB = appDefaultingContext$performDefaulting$1.f33054d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appDefaultingContext$performDefaulting$1.f33056f;
        if (i3 == 0) {
            l.b(objB);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f33067k = jCurrentTimeMillis;
            this.f33068l = jCurrentTimeMillis;
            Context context = this.f33058a;
            context.getClass();
            if (androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                LocationManager locationManager = this.b;
                locationManager.getClass();
                gpsOffReason = (locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network")) ? null : GpsOffReason.GPS_OFF;
            } else {
                gpsOffReason = GpsOffReason.PERMISSION_MISSING;
            }
            ListBuilder listBuilderB = z.b();
            SharedPreferences sharedPreferences = this.f33059c;
            String string = sharedPreferences.getString("last_known_location_context_location", null);
            if (string != null) {
                List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
                if (listSplit$default.size() == 2) {
                    try {
                        eVar = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                    } catch (Exception unused) {
                        eVar = null;
                    }
                } else {
                    eVar = null;
                }
            } else {
                eVar = null;
            }
            String string2 = sharedPreferences.getString("last_known_location_context_location_id", null);
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((in.swiggy.koordinates.core.a) next).c().equals(string2));
            in.swiggy.koordinates.core.a aVar2 = (in.swiggy.koordinates.core.a) next;
            if (eVar == null) {
                mVar = null;
            } else {
                mVar = aVar2 != null ? new m(aVar2, LastKnownLocationType.LAST_KNOWN_ADDRESS) : new n(eVar, LastKnownLocationType.LAST_KNOWN_LAT_LNG);
            }
            if (mVar != null) {
                listBuilderB.add(mVar);
            }
            if (aVar != null) {
                listBuilderB.add(new m(aVar, LastKnownLocationType.LAST_DELIVERED_ADDRESS));
            }
            listBuilderA = z.a(listBuilderB);
            if (gpsOffReason == null) {
                if (iVar == null) {
                    boolean zBooleanValue = ((Boolean) this.f33060d.b.getF87262a()).booleanValue();
                    appDefaultingContext$performDefaulting$1.f33052a = arrayList2;
                    appDefaultingContext$performDefaulting$1.b = listBuilderA;
                    appDefaultingContext$performDefaulting$1.f33053c = z3;
                    appDefaultingContext$performDefaulting$1.f33056f = 1;
                    objB = ((in.swiggy.koordinates.compass.impl.c) bVar).b(this.f33069m, true, zBooleanValue, appDefaultingContext$performDefaulting$1);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    iVar2 = iVar;
                }
                z2 = z3;
                this.f33065i = iVar2;
                if (iVar2 instanceof f) {
                    in.swiggy.koordinates.compass.core.dataModels.a aVarA = ((f) iVar2).a();
                    in.swiggy.koordinates.core.e eVar2 = aVarA.f84847a;
                    iVarB = this.f33061e.a(arrayList2, new in.swiggy.koordinates.core.e(eVar2.f85061a, eVar2.b), aVarA.b);
                    this.f33063g = iVarB;
                    if (!(iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.c)) {
                        String strI = "none";
                        if (!iVarB.equals(in.swiggy.koordinates.addressDefaulting.models.c.f84787a) || (iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.d)) {
                            str = "none";
                            str2 = "gps-saved-address";
                            d2 = 0.0d;
                            d3 = 0.0d;
                        } else {
                            String str3 = "saved-address";
                            if (iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                                in.swiggy.koordinates.addressDefaulting.models.f fVar = (in.swiggy.koordinates.addressDefaulting.models.f) iVarB;
                                d4 = fVar.a().d().f85061a;
                                d5 = fVar.a().d().b;
                                strI = fVar.b().i();
                            } else if (iVarB instanceof g) {
                                g gVar = (g) iVarB;
                                d4 = gVar.a().d().f85061a;
                                d5 = gVar.a().d().b;
                            } else if (iVarB instanceof h) {
                                h hVar = (h) iVarB;
                                d4 = hVar.a().f85061a;
                                d5 = hVar.a().b;
                                str3 = "gps-new-area";
                            } else {
                                if (!(iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.e)) {
                                    p.j();
                                    return null;
                                }
                                in.swiggy.koordinates.addressDefaulting.models.e eVar3 = (in.swiggy.koordinates.addressDefaulting.models.e) iVarB;
                                in.swiggy.koordinates.core.e eVarA = eVar3.b().a();
                                d4 = eVarA.f85061a;
                                d5 = eVarA.b;
                                strI = eVar3.a().i();
                                str3 = "last-known-location";
                            }
                            str = strI;
                            str2 = str3;
                            d2 = d4;
                            d3 = d5;
                        }
                        this.f33064h = new e(str2, d2, d3, "true", str, z2);
                    }
                } else {
                    iVarB = b(GpsOffReason.GPS_FETCH_TIMEOUT, listBuilderA, arrayList2, z2);
                }
            } else {
                iVarB = b(gpsOffReason, listBuilderA, arrayList2, z3);
            }
            this.f33068l = System.currentTimeMillis();
            LogInstrumentation.d("compass-logs", "Defaulting Completed, Result = " + iVarB);
            return iVarB;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z4 = appDefaultingContext$performDefaulting$1.f33053c;
        listBuilderA = appDefaultingContext$performDefaulting$1.b;
        ArrayList arrayList3 = appDefaultingContext$performDefaulting$1.f33052a;
        l.b(objB);
        z3 = z4;
        arrayList2 = arrayList3;
        iVar2 = (in.swiggy.koordinates.compass.core.dataModels.i) objB;
        z2 = z3;
        this.f33065i = iVar2;
        if (iVar2 instanceof f) {
            in.swiggy.koordinates.compass.core.dataModels.a aVarA2 = ((f) iVar2).a();
            in.swiggy.koordinates.core.e eVar4 = aVarA2.f84847a;
            iVarB = this.f33061e.a(arrayList2, new in.swiggy.koordinates.core.e(eVar4.f85061a, eVar4.b), aVarA2.b);
            this.f33063g = iVarB;
            if (!(iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.c)) {
                String strI2 = "none";
                if (iVarB.equals(in.swiggy.koordinates.addressDefaulting.models.c.f84787a)) {
                    str = "none";
                    str2 = "gps-saved-address";
                    d2 = 0.0d;
                    d3 = 0.0d;
                } else {
                    str = "none";
                    str2 = "gps-saved-address";
                    d2 = 0.0d;
                    d3 = 0.0d;
                }
                this.f33064h = new e(str2, d2, d3, "true", str, z2);
            }
        } else {
            iVarB = b(GpsOffReason.GPS_FETCH_TIMEOUT, listBuilderA, arrayList2, z2);
        }
        this.f33068l = System.currentTimeMillis();
        LogInstrumentation.d("compass-logs", "Defaulting Completed, Result = " + iVarB);
        return iVarB;
    }

    public final i b(GpsOffReason gpsOffReason, List list, List list2, boolean z) {
        String str;
        String str2;
        String str3;
        this.f33066j = gpsOffReason;
        i iVarB = this.f33061e.b(list2, list, this.n, gpsOffReason);
        this.f33063g = iVarB;
        if (!(iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.d)) {
            if (iVarB instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
                in.swiggy.koordinates.addressDefaulting.models.e eVar = (in.swiggy.koordinates.addressDefaulting.models.e) iVarB;
                int i2 = c.f33057a[gpsOffReason.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                } else {
                    if (i2 != 3) {
                        p.j();
                        return null;
                    }
                    str = "GPS_TIMEOUT";
                }
                in.swiggy.koordinates.core.e eVarA = eVar.b().a();
                this.f33064h = new e("last-known-location", eVarA.f85061a, eVarA.b, str, eVar.a().i(), z);
            }
            return iVarB;
        }
        in.swiggy.koordinates.addressDefaulting.models.d dVar = (in.swiggy.koordinates.addressDefaulting.models.d) iVarB;
        boolean zEquals = dVar.a().c().equals(dVar.a().c());
        int i3 = c.f33057a[gpsOffReason.ordinal()];
        if (i3 == 1 || i3 == 2) {
            str2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        } else {
            if (i3 != 3) {
                p.j();
                return null;
            }
            str2 = "GPS_TIMEOUT";
        }
        in.swiggy.koordinates.core.a aVarA = dVar.a();
        if (zEquals) {
            str3 = "last-order-location";
        } else {
            str3 = (aVarA.a() == AddressAnnotations.HOME || aVarA.a() == AddressAnnotations.WORK) ? "annotation-h-w" : "saved-address";
        }
        this.f33064h = new e(str3, aVarA.d().f85061a, aVarA.d().b, str2, dVar.b().i(), z);
        return iVarB;
    }

    public final void c(in.swiggy.koordinates.core.e eVar, boolean z) {
        String str;
        if (z) {
            str = "pick-location";
        } else {
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            str = ((d2 == 12.928393d && d3 == 77.693136d) || (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? "-" : "last-known-location";
        }
        this.f33064h = new e(str, eVar.f85061a, eVar.b, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, "", false);
    }
}
