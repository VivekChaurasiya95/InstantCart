package in.swiggy.android.utils.locationdefaulting;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.addressDefaulting.models.e;
import in.swiggy.koordinates.addressDefaulting.models.f;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.compass.core.dataModels.i;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.m;
import in.swiggy.koordinates.compass.core.dataModels.n;
import in.swiggy.koordinates.compass.core.dataModels.o;
import in.swiggy.koordinates.compass.core.dataModels.p;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.compass.impl.c;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z;
import kotlinx.serialization.json.r;
import okio.b0;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68063a;
    public final LocationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a f68064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f68065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f68066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f68067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f68068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f68069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f68070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f68071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f68072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f68073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f68074m;
    public boolean n;
    public i o;

    public a(Context context, LocationManager locationManager, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, d dVar, in.swiggy.android.commoninterfaces.d dVar2, IFeatureFlags iFeatureFlags) {
        context.getClass();
        locationManager.getClass();
        aVar.getClass();
        dVar.getClass();
        dVar2.getClass();
        iFeatureFlags.getClass();
        this.f68063a = context;
        this.b = locationManager;
        this.f68064c = aVar;
        this.f68065d = dVar;
        this.f68066e = dVar2;
        this.f68067f = iFeatureFlags;
    }

    public static j d(in.swiggy.koordinates.addressDefaulting.models.i iVar, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
            in.swiggy.koordinates.core.a aVar = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a;
            return new j(aVar.b, new l(aVar.f85041a));
        }
        if (iVar instanceof e) {
            return new j(((e) iVar).f84789a.f84808a, o.f84871a);
        }
        if (iVar instanceof f) {
            in.swiggy.koordinates.core.a aVar2 = ((f) iVar).f84790a;
            return new j(aVar2.b, new l(aVar2.f85041a));
        }
        if (iVar instanceof g) {
            in.swiggy.koordinates.core.a aVar3 = ((g) iVar).f84792a;
            return new j(aVar3.b, new l(aVar3.f85041a));
        }
        if (iVar instanceof h) {
            in.swiggy.koordinates.compass.core.dataModels.a aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) ((c) bVar).f85012h.getValue();
            return aVar4 != null ? new j(aVar4.f84847a, new n(aVar4.b)) : new j(new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), p.f84872a);
        }
        if (!Intrinsics.e(iVar, in.swiggy.koordinates.addressDefaulting.models.c.f84787a) && iVar != null) {
            androidx.work.impl.model.p.j();
        }
        return null;
    }

    public static float g(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.e eVar2) {
        eVar.getClass();
        Location location = new Location("");
        location.setLatitude(eVar.f85061a);
        location.setLongitude(eVar.b);
        Location location2 = new Location("");
        location2.setLatitude(eVar2.f85061a);
        location2.setLongitude(eVar2.b);
        return location.distanceTo(location2);
    }

    public final void a() {
        Object next;
        d dVar = this.f68065d;
        in.swiggy.koordinates.compass.analytics.c cVarE = in.swiggy.android.widget.instamart.grid.di.a.e(dVar);
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = this.f68064c;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64821c = cVarE;
        Object obj = h().get();
        obj.getClass();
        String strO = com.bumptech.glide.e.o((in.swiggy.koordinates.compass.core.b) obj);
        if (strO == null) {
            return;
        }
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) i().get())).p();
        listP.getClass();
        Iterator it = CollectionsKt.E0(listP).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Address) next).getId(), strO));
        Address address = (Address) next;
        if (address != null) {
            in.swiggy.koordinates.core.e eVar = ((j) ((c) ((in.swiggy.koordinates.compass.core.b) h().get())).f85010f.getValue()).f84864a;
            dagger.a aVar2 = this.f68072k;
            if (aVar2 == null) {
                Intrinsics.l("userLocationManager");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            in.swiggy.android.apputils.n.g(eVar, address, (in.swiggy.android.repositories.saveablecontexts.g) obj2, aVar);
            in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
            List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) i().get())).p();
            listP2.getClass();
            in.swiggy.android.apputils.n.a(iVar, listP2, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        if (m(r10, false, r4, r2) == r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        AddressReDefaultingUtil$evaluateReDefaulting$1 addressReDefaultingUtil$evaluateReDefaulting$1;
        String str2;
        Function1 function2;
        if (continuationImpl instanceof AddressReDefaultingUtil$evaluateReDefaulting$1) {
            addressReDefaultingUtil$evaluateReDefaulting$1 = (AddressReDefaultingUtil$evaluateReDefaulting$1) continuationImpl;
            int i2 = addressReDefaultingUtil$evaluateReDefaulting$1.f68047e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressReDefaultingUtil$evaluateReDefaulting$1.f68047e = i2 - Integer.MIN_VALUE;
            } else {
                addressReDefaultingUtil$evaluateReDefaulting$1 = new AddressReDefaultingUtil$evaluateReDefaulting$1(this, continuationImpl);
            }
        } else {
            addressReDefaultingUtil$evaluateReDefaulting$1 = new AddressReDefaultingUtil$evaluateReDefaulting$1(this, continuationImpl);
        }
        Object objK = addressReDefaultingUtil$evaluateReDefaulting$1.f68045c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressReDefaultingUtil$evaluateReDefaulting$1.f68047e;
        if (i3 != 0) {
            if (i3 == 1) {
                function2 = addressReDefaultingUtil$evaluateReDefaulting$1.b;
                String str3 = addressReDefaultingUtil$evaluateReDefaulting$1.f68044a;
                kotlin.l.b(objK);
                str2 = str3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            this.o = null;
            return Unit.f87273a;
        }
        kotlin.l.b(objK);
        this.f68066e.getClass();
        this.o = null;
        d dVar = this.f68065d;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
        Object obj2 = h().get();
        obj2.getClass();
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) obj2;
        str2 = str;
        addressReDefaultingUtil$evaluateReDefaulting$1.f68044a = str2;
        addressReDefaultingUtil$evaluateReDefaulting$1.b = function1;
        addressReDefaultingUtil$evaluateReDefaulting$1.f68047e = 1;
        if (com.facebook.appevents.j.O(this.f68067f.getValue("android_redefaulting"), false)) {
            Long l2 = e().f68077a;
            long jLongValue = l2 != null ? l2.longValue() : com.facebook.appevents.j.U(-1L, "30");
            Long l3 = e().b;
            long jLongValue2 = l3 != null ? l3.longValue() : com.facebook.appevents.j.U(-1L, "0");
            if (jLongValue > 0) {
                if ((jLongValue * 60000) + dVar.f33068l >= System.currentTimeMillis() || j(iVar, bVar)) {
                    objK = Boolean.FALSE;
                } else {
                    objK = k(jLongValue2, addressReDefaultingUtil$evaluateReDefaulting$1);
                }
            } else {
                objK = Boolean.FALSE;
            }
        } else {
            objK = Boolean.FALSE;
        }
        if (objK != obj) {
            function2 = function1;
        }
        return obj;
        if (((Boolean) objK).booleanValue()) {
            MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
            in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
            addressReDefaultingUtil$evaluateReDefaulting$1.f68044a = null;
            addressReDefaultingUtil$evaluateReDefaulting$1.b = null;
            addressReDefaultingUtil$evaluateReDefaulting$1.f68047e = 2;
        }
        this.o = null;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e4, code lost:
    
        if (m(r9, true, r4, r2) == r3) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, Function1 function1, ContinuationImpl continuationImpl) {
        AddressReDefaultingUtil$evaluateReDefaultingL2$1 addressReDefaultingUtil$evaluateReDefaultingL2$1;
        String str2;
        Function1 function2;
        if (continuationImpl instanceof AddressReDefaultingUtil$evaluateReDefaultingL2$1) {
            addressReDefaultingUtil$evaluateReDefaultingL2$1 = (AddressReDefaultingUtil$evaluateReDefaultingL2$1) continuationImpl;
            int i2 = addressReDefaultingUtil$evaluateReDefaultingL2$1.f68051e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressReDefaultingUtil$evaluateReDefaultingL2$1.f68051e = i2 - Integer.MIN_VALUE;
            } else {
                addressReDefaultingUtil$evaluateReDefaultingL2$1 = new AddressReDefaultingUtil$evaluateReDefaultingL2$1(this, continuationImpl);
            }
        } else {
            addressReDefaultingUtil$evaluateReDefaultingL2$1 = new AddressReDefaultingUtil$evaluateReDefaultingL2$1(this, continuationImpl);
        }
        Object objK = addressReDefaultingUtil$evaluateReDefaultingL2$1.f68049c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressReDefaultingUtil$evaluateReDefaultingL2$1.f68051e;
        if (i3 != 0) {
            if (i3 == 1) {
                function2 = addressReDefaultingUtil$evaluateReDefaultingL2$1.b;
                str2 = addressReDefaultingUtil$evaluateReDefaultingL2$1.f68048a;
                kotlin.l.b(objK);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            this.o = null;
            this.n = false;
            return Unit.f87273a;
        }
        kotlin.l.b(objK);
        if (!this.n) {
            return Unit.f87273a;
        }
        this.n = false;
        this.o = null;
        d dVar = this.f68065d;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
        Object obj2 = h().get();
        obj2.getClass();
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) obj2;
        addressReDefaultingUtil$evaluateReDefaultingL2$1.f68048a = str;
        addressReDefaultingUtil$evaluateReDefaultingL2$1.b = function1;
        addressReDefaultingUtil$evaluateReDefaultingL2$1.f68051e = 1;
        if (com.facebook.appevents.j.O(this.f68067f.getValue("android_l2_redefaulting"), false)) {
            Long l2 = f().f68077a;
            long jLongValue = l2 != null ? l2.longValue() : com.facebook.appevents.j.U(-1L, "40");
            Long l3 = f().b;
            long jLongValue2 = l3 != null ? l3.longValue() : com.facebook.appevents.j.U(-1L, "0");
            if (jLongValue > 0) {
                if ((jLongValue * 60000) + dVar.f33068l >= System.currentTimeMillis() || j(iVar, bVar)) {
                    objK = Boolean.FALSE;
                } else {
                    objK = k(jLongValue2, addressReDefaultingUtil$evaluateReDefaultingL2$1);
                }
            } else {
                objK = Boolean.FALSE;
            }
        } else {
            objK = Boolean.FALSE;
        }
        if (objK != obj) {
            str2 = str;
            function2 = function1;
        }
        return obj;
        if (((Boolean) objK).booleanValue()) {
            MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
            in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
            addressReDefaultingUtil$evaluateReDefaultingL2$1.f68048a = null;
            addressReDefaultingUtil$evaluateReDefaultingL2$1.b = null;
            addressReDefaultingUtil$evaluateReDefaultingL2$1.f68051e = 2;
        }
        this.o = null;
        this.n = false;
        return Unit.f87273a;
    }

    public final in.swiggy.android.utils.locationdefaulting.model.c e() {
        try {
            String value = this.f68067f.getValue("address_redefaulting_config");
            if (value == null) {
                value = "{\"time_threshold\":\"30\", \"distance_threshold\":\"0\"}";
            }
            r rVar = t.f32023a;
            rVar.getClass();
            return (in.swiggy.android.utils.locationdefaulting.model.c) rVar.b(value, in.swiggy.android.utils.locationdefaulting.model.c.Companion.serializer());
        } catch (Exception e2) {
            w.h("AddressReDefaultingUtil", "Error parsing redefaulting config: " + e2);
            w.l("AddressReDefaultingUtil", e2);
            return new in.swiggy.android.utils.locationdefaulting.model.c(Long.valueOf(com.facebook.appevents.j.U(0L, "30")), Long.valueOf(com.facebook.appevents.j.U(0L, "0")));
        }
    }

    public final in.swiggy.android.utils.locationdefaulting.model.c f() {
        try {
            String value = this.f68067f.getValue("address_home_refresh");
            if (value == null) {
                value = "{\"time_threshold\":\"40\", \"distance_threshold\":\"0\"}";
            }
            r rVar = t.f32023a;
            rVar.getClass();
            return (in.swiggy.android.utils.locationdefaulting.model.c) rVar.b(value, in.swiggy.android.utils.locationdefaulting.model.c.Companion.serializer());
        } catch (Exception e2) {
            w.h("AddressReDefaultingUtil", "Error parsing L2 redefaulting config: " + e2);
            w.l("AddressReDefaultingUtil", e2);
            return new in.swiggy.android.utils.locationdefaulting.model.c(Long.valueOf(com.facebook.appevents.j.U(0L, "40")), Long.valueOf(com.facebook.appevents.j.U(0L, "0")));
        }
    }

    public final dagger.a h() {
        dagger.a aVar = this.f68068g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final dagger.a i() {
        dagger.a aVar = this.f68070i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final boolean j(in.swiggy.koordinates.addressDefaulting.models.i iVar, in.swiggy.koordinates.compass.core.b bVar) {
        q qVar = ((j) ((c) bVar).f85010f.getValue()).b;
        String str = qVar instanceof l ? ((l) qVar).f84868a : null;
        boolean z = qVar instanceof m;
        j jVarD = d(iVar, bVar);
        q qVar2 = jVarD != null ? jVarD.b : null;
        return (((in.swiggy.android.swiggylocation.utils.eventmanager.c) this.f68064c).f64822d == null && !z && Intrinsics.e(str, qVar2 instanceof l ? ((l) qVar2).f84868a : null)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object k(long j2, ContinuationImpl continuationImpl) {
        AddressReDefaultingUtil$isDistanceThresholdBreached$1 addressReDefaultingUtil$isDistanceThresholdBreached$1;
        long j3 = j2;
        if (continuationImpl instanceof AddressReDefaultingUtil$isDistanceThresholdBreached$1) {
            addressReDefaultingUtil$isDistanceThresholdBreached$1 = (AddressReDefaultingUtil$isDistanceThresholdBreached$1) continuationImpl;
            int i2 = addressReDefaultingUtil$isDistanceThresholdBreached$1.f68054d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressReDefaultingUtil$isDistanceThresholdBreached$1.f68054d = i2 - Integer.MIN_VALUE;
            } else {
                addressReDefaultingUtil$isDistanceThresholdBreached$1 = new AddressReDefaultingUtil$isDistanceThresholdBreached$1(this, continuationImpl);
            }
        } else {
            addressReDefaultingUtil$isDistanceThresholdBreached$1 = new AddressReDefaultingUtil$isDistanceThresholdBreached$1(this, continuationImpl);
        }
        Object objB = addressReDefaultingUtil$isDistanceThresholdBreached$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressReDefaultingUtil$isDistanceThresholdBreached$1.f68054d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objB);
                if (j3 == 0) {
                    return Boolean.TRUE;
                }
                Context context = this.f68063a;
                context.getClass();
                if (androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    LocationManager locationManager = this.b;
                    locationManager.getClass();
                    if (locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network")) {
                        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) h().get();
                        in.swiggy.koordinates.compass.core.dataModels.b bVar2 = new in.swiggy.koordinates.compass.core.dataModels.b(3000L, 1, 2147483647L, Double.MAX_VALUE);
                        addressReDefaultingUtil$isDistanceThresholdBreached$1.f68052a = j3;
                        addressReDefaultingUtil$isDistanceThresholdBreached$1.f68054d = 1;
                        objB = ((c) bVar).b(bVar2, true, false, addressReDefaultingUtil$isDistanceThresholdBreached$1);
                        if (objB == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Boolean.TRUE;
            }
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = addressReDefaultingUtil$isDistanceThresholdBreached$1.f68052a;
            kotlin.l.b(objB);
            i iVar = (i) objB;
            this.o = iVar;
            in.swiggy.koordinates.core.e eVar = ((j) ((c) ((in.swiggy.koordinates.compass.core.b) h().get())).f85010f.getValue()).f84864a;
            in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((c) ((in.swiggy.koordinates.compass.core.b) h().get())).f85012h.getValue();
            in.swiggy.koordinates.core.e eVar2 = aVar != null ? aVar.f84847a : null;
            if (!(iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f)) {
                return Boolean.TRUE;
            }
            if (eVar2 == null) {
                return Boolean.FALSE;
            }
            return ((double) g(eVar, eVar2)) + ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a.b > ((double) j3) ? Boolean.TRUE : Boolean.FALSE;
        } catch (Exception unused) {
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x017f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0183  */
    /* JADX WARN: Code duplicated, block: B:58:0x0188  */
    /* JADX WARN: Code duplicated, block: B:59:0x018b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(String str, boolean z, boolean z2, Function1 function1, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AddressReDefaultingUtil$performDefaulting$1 addressReDefaultingUtil$performDefaulting$1;
        Object next;
        in.swiggy.koordinates.addressDefaulting.models.i iVar;
        String str2;
        String str3;
        boolean z3;
        in.swiggy.koordinates.addressDefaulting.models.i iVar2;
        dagger.a aVar;
        in.swiggy.android.analytics.interfaces.a aVar2;
        in.swiggy.android.compass.defaulting.e eVar;
        dagger.a aVar3;
        boolean z4;
        String str4;
        String str5;
        boolean z5;
        String str6;
        if (continuationImpl instanceof AddressReDefaultingUtil$performDefaulting$1) {
            addressReDefaultingUtil$performDefaulting$1 = (AddressReDefaultingUtil$performDefaulting$1) continuationImpl;
            int i2 = addressReDefaultingUtil$performDefaulting$1.f68061h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressReDefaultingUtil$performDefaulting$1.f68061h = i2 - Integer.MIN_VALUE;
            } else {
                addressReDefaultingUtil$performDefaulting$1 = new AddressReDefaultingUtil$performDefaulting$1(this, continuationImpl);
            }
        } else {
            addressReDefaultingUtil$performDefaulting$1 = new AddressReDefaultingUtil$performDefaulting$1(this, continuationImpl);
        }
        AddressReDefaultingUtil$performDefaulting$1 addressReDefaultingUtil$performDefaulting$2 = addressReDefaultingUtil$performDefaulting$1;
        Object objA = addressReDefaultingUtil$performDefaulting$2.f68059f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressReDefaultingUtil$performDefaulting$2.f68061h;
        if (i3 == 0) {
            kotlin.l.b(objA);
            dagger.a aVar4 = this.f68069h;
            if (aVar4 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = ((SharedPreferences) aVar4.get()).getString("last_delivered_address_id", null);
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) i().get())).p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), string));
            Address address = (Address) next;
            Object obj = h().get();
            obj.getClass();
            in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) obj;
            List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) i().get())).p();
            listP2.getClass();
            ArrayList arrayListN = s.n(listP2);
            in.swiggy.koordinates.core.a aVarM = address != null ? s.m(address) : null;
            i iVar3 = z ? this.o : null;
            addressReDefaultingUtil$performDefaulting$2.f68055a = str;
            addressReDefaultingUtil$performDefaulting$2.b = function1;
            addressReDefaultingUtil$performDefaulting$2.f68057d = z;
            addressReDefaultingUtil$performDefaulting$2.f68058e = z2;
            addressReDefaultingUtil$performDefaulting$2.f68061h = 1;
            objA = this.f68065d.a(bVar, arrayListN, aVarM, false, iVar3, addressReDefaultingUtil$performDefaulting$2);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            z2 = addressReDefaultingUtil$performDefaulting$2.f68058e;
            z = addressReDefaultingUtil$performDefaulting$2.f68057d;
            function1 = addressReDefaultingUtil$performDefaulting$2.b;
            str = addressReDefaultingUtil$performDefaulting$2.f68055a;
            kotlin.l.b(objA);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = addressReDefaultingUtil$performDefaulting$2.f68058e;
            z = addressReDefaultingUtil$performDefaulting$2.f68057d;
            iVar2 = addressReDefaultingUtil$performDefaulting$2.f68056c;
            str3 = addressReDefaultingUtil$performDefaulting$2.f68055a;
            kotlin.l.b(objA);
        }
        iVar = iVar2;
        str2 = str3;
        z2 = z3;
        Object obj2 = h().get();
        obj2.getClass();
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.L(iVar, (in.swiggy.koordinates.compass.core.b) obj2);
        if (!z) {
            return Unit.f87273a;
        }
        a();
        aVar = this.f68073l;
        if (aVar != null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj3 = aVar.get();
        obj3.getClass();
        aVar2 = (in.swiggy.android.analytics.interfaces.a) obj3;
        eVar = this.f68065d.f33064h;
        aVar3 = this.f68071j;
        if (aVar3 != null) {
            Intrinsics.l("addressDefaulting");
            throw null;
        }
        z4 = aVar3.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d;
        r rVar = t.f32023a;
        in.swiggy.android.utils.locationdefaulting.model.c cVarE = e();
        r rVar2 = t.f32023a;
        rVar2.getClass();
        in.swiggy.android.utils.locationdefaulting.model.b bVar2 = in.swiggy.android.utils.locationdefaulting.model.c.Companion;
        String strD = rVar2.d(bVar2.serializer(), cVarE);
        String strD2 = rVar2.d(bVar2.serializer(), f());
        r rVar3 = in.swiggy.android.apputils.n.f30370a;
        str2.getClass();
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar5 = this.f68064c;
        aVar5.getClass();
        r rVar4 = in.swiggy.android.apputils.n.f30370a;
        String strD3 = rVar4.d(b0.b(rVar4.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar5);
        if (eVar != null) {
            str4 = eVar.f33070a;
        } else {
            str4 = "-";
        }
        String str7 = str4;
        if (z4) {
            str5 = "v2";
        } else {
            str5 = "v1";
        }
        Pair pair = new Pair("address-defaulting-version", str5);
        if (eVar != null) {
            z5 = eVar.f33074f;
        } else {
            z5 = false;
        }
        Pair pair2 = new Pair("from-pn", String.valueOf(z5));
        if (z2) {
            str6 = "l2";
        } else {
            str6 = "l1";
        }
        aVar2.a(aVar2.s(str2, "defaulting-logic", str7, 9999, strD3, p0.g(pair, pair2, new Pair("redefaulting_id", str6), new Pair("redefaulting_config", strD), new Pair("redefaulting_l2_config", strD2))));
        in.swiggy.android.apputils.n.e(aVar2);
        return Unit.f87273a;
        iVar = (in.swiggy.koordinates.addressDefaulting.models.i) objA;
        if (z) {
            z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            AddressReDefaultingUtil$performDefaulting$2 addressReDefaultingUtil$performDefaulting$3 = new AddressReDefaultingUtil$performDefaulting$2(function1, iVar, null);
            addressReDefaultingUtil$performDefaulting$2.f68055a = str;
            addressReDefaultingUtil$performDefaulting$2.b = null;
            addressReDefaultingUtil$performDefaulting$2.f68056c = iVar;
            addressReDefaultingUtil$performDefaulting$2.f68057d = z;
            addressReDefaultingUtil$performDefaulting$2.f68058e = z2;
            addressReDefaultingUtil$performDefaulting$2.f68061h = 2;
            if (kotlinx.coroutines.n.D(zVarW2, addressReDefaultingUtil$performDefaulting$3, addressReDefaultingUtil$performDefaulting$2) != coroutineSingletons) {
                str3 = str;
                z3 = z2;
                iVar2 = iVar;
                iVar = iVar2;
                str2 = str3;
                z2 = z3;
            }
            return coroutineSingletons;
        }
        str2 = str;
        Object obj4 = h().get();
        obj4.getClass();
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.L(iVar, (in.swiggy.koordinates.compass.core.b) obj4);
        if (!z) {
            return Unit.f87273a;
        }
        a();
        aVar = this.f68073l;
        if (aVar != null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj5 = aVar.get();
        obj5.getClass();
        aVar2 = (in.swiggy.android.analytics.interfaces.a) obj5;
        eVar = this.f68065d.f33064h;
        aVar3 = this.f68071j;
        if (aVar3 != null) {
            Intrinsics.l("addressDefaulting");
            throw null;
        }
        z4 = aVar3.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d;
        r rVar5 = t.f32023a;
        in.swiggy.android.utils.locationdefaulting.model.c cVarE2 = e();
        r rVar6 = t.f32023a;
        rVar6.getClass();
        in.swiggy.android.utils.locationdefaulting.model.b bVar3 = in.swiggy.android.utils.locationdefaulting.model.c.Companion;
        String strD4 = rVar6.d(bVar3.serializer(), cVarE2);
        String strD5 = rVar6.d(bVar3.serializer(), f());
        r rVar7 = in.swiggy.android.apputils.n.f30370a;
        str2.getClass();
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar6 = this.f68064c;
        aVar6.getClass();
        r rVar8 = in.swiggy.android.apputils.n.f30370a;
        String strD6 = rVar8.d(b0.b(rVar8.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar6);
        if (eVar != null) {
            str4 = eVar.f33070a;
        } else {
            str4 = "-";
        }
        String str8 = str4;
        if (z4) {
            str5 = "v2";
        } else {
            str5 = "v1";
        }
        Pair pair3 = new Pair("address-defaulting-version", str5);
        if (eVar != null) {
            z5 = eVar.f33074f;
        } else {
            z5 = false;
        }
        Pair pair4 = new Pair("from-pn", String.valueOf(z5));
        if (z2) {
            str6 = "l2";
        } else {
            str6 = "l1";
        }
        aVar2.a(aVar2.s(str2, "defaulting-logic", str8, 9999, strD6, p0.g(pair3, pair4, new Pair("redefaulting_id", str6), new Pair("redefaulting_config", strD4), new Pair("redefaulting_l2_config", strD5))));
        in.swiggy.android.apputils.n.e(aVar2);
        return Unit.f87273a;
    }

    public final Object m(String str, boolean z, Function1 function1, ContinuationImpl continuationImpl) throws LocationPermissionException {
        Object objL = l(str, true, z, new in.swiggy.android.dls.compose.filterchip.dropdown.a(27, this, (j) ((c) ((in.swiggy.koordinates.compass.core.b) h().get())).f85010f.getValue(), function1), continuationImpl);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    public final void n() {
        this.n = true;
    }
}
