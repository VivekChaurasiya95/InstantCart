package in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling;

import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.fragmentservices.impl.e;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.addressDefaulting.models.i;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f60832a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.location.a f60833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f60834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f60835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.processors.a f60837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.request.b f60838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f60839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f60840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f60841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.eventMigration.b f60842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f60843m;
    public final Function0 n;
    public final IFeatureFlags o;
    public u1 p;
    public u1 q;
    public boolean r;

    public a(d0 d0Var, d dVar, in.swiggy.android.feature.location.a aVar, b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2, io.reactivex.processors.a aVar3, in.swiggy.android.discovery.pageskeleton.request.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, e eVar, in.swiggy.android.eventMigration.b bVar4, Function0 function0, Function0 function1, in.swiggy.android.tejas.feature.home.launchconfig.d dVar2, in.swiggy.android.feature.fingerprint.bureau.a aVar4, IFeatureFlags iFeatureFlags) {
        d0Var.getClass();
        dVar.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar2.getClass();
        bVar3.getClass();
        mutableLiveData.getClass();
        mutableLiveData2.getClass();
        eVar.getClass();
        bVar4.getClass();
        dVar2.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        this.f60832a = d0Var;
        this.b = dVar;
        this.f60833c = aVar;
        this.f60834d = bVar;
        this.f60835e = sharedPreferences;
        this.f60836f = aVar2;
        this.f60837g = aVar3;
        this.f60838h = bVar2;
        this.f60839i = mutableLiveData;
        this.f60840j = mutableLiveData2;
        this.f60841k = eVar;
        this.f60842l = bVar4;
        this.f60843m = function0;
        this.n = function1;
        this.o = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fb, code lost:
    
        if (kotlinx.coroutines.n.D(r5, r6, r11) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0114, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r3, r11) == r4) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(a aVar, in.swiggy.koordinates.compass.core.dataModels.a aVar2, ContinuationImpl continuationImpl) throws LocationPermissionException {
        LocationPermissionHandlerImpl$setCurrentLocation$1 locationPermissionHandlerImpl$setCurrentLocation$1;
        int i2;
        Object next;
        in.swiggy.koordinates.core.e eVar;
        int i3;
        in.swiggy.android.repositories.interfaces.a aVar3 = aVar.f60836f;
        if (continuationImpl instanceof LocationPermissionHandlerImpl$setCurrentLocation$1) {
            locationPermissionHandlerImpl$setCurrentLocation$1 = (LocationPermissionHandlerImpl$setCurrentLocation$1) continuationImpl;
            int i4 = locationPermissionHandlerImpl$setCurrentLocation$1.f60828e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                locationPermissionHandlerImpl$setCurrentLocation$1.f60828e = i4 - Integer.MIN_VALUE;
            } else {
                locationPermissionHandlerImpl$setCurrentLocation$1 = new LocationPermissionHandlerImpl$setCurrentLocation$1(aVar, continuationImpl);
            }
        } else {
            locationPermissionHandlerImpl$setCurrentLocation$1 = new LocationPermissionHandlerImpl$setCurrentLocation$1(aVar, continuationImpl);
        }
        LocationPermissionHandlerImpl$setCurrentLocation$1 locationPermissionHandlerImpl$setCurrentLocation$2 = locationPermissionHandlerImpl$setCurrentLocation$1;
        Object obj = locationPermissionHandlerImpl$setCurrentLocation$2.f60826c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = locationPermissionHandlerImpl$setCurrentLocation$2.f60828e;
        if (i5 != 0) {
            if (i5 == 1) {
                l.b(obj);
                return Unit.f87273a;
            }
            if (i5 == 2) {
                i3 = locationPermissionHandlerImpl$setCurrentLocation$2.b;
                eVar = locationPermissionHandlerImpl$setCurrentLocation$2.f60825a;
                l.b(obj);
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                kotlinx.coroutines.android.d dVar = m.f88127a;
                LocationPermissionHandlerImpl$setCurrentLocation$3 locationPermissionHandlerImpl$setCurrentLocation$3 = new LocationPermissionHandlerImpl$setCurrentLocation$3((i) obj, aVar, eVar, null);
                locationPermissionHandlerImpl$setCurrentLocation$2.f60825a = null;
                locationPermissionHandlerImpl$setCurrentLocation$2.b = i3;
                locationPermissionHandlerImpl$setCurrentLocation$2.f60828e = 3;
            } else {
                if (i5 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        if (aVar2 != null) {
            d dVar2 = aVar.b;
            dVar2.getClass();
            long j2 = aVar2.f84852g;
            in.swiggy.koordinates.compass.core.dataModels.b bVar = dVar2.f33069m;
            if (j2 >= bVar.f84856c || aVar2.b >= bVar.f84857d) {
                i2 = 1;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 1;
        }
        in.swiggy.koordinates.core.e eVar3 = aVar2 != null ? aVar2.f84847a : null;
        if (i2 != 0 || eVar3 == null || (eVar3.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar3.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
            kotlinx.coroutines.android.d dVar3 = m.f88127a;
            LocationPermissionHandlerImpl$setCurrentLocation$2 locationPermissionHandlerImpl$setCurrentLocation$4 = new LocationPermissionHandlerImpl$setCurrentLocation$2(aVar, null);
            locationPermissionHandlerImpl$setCurrentLocation$2.f60825a = null;
            locationPermissionHandlerImpl$setCurrentLocation$2.b = i2;
            locationPermissionHandlerImpl$setCurrentLocation$2.f60828e = 1;
        } else {
            String string = aVar.f60835e.getString("last_delivered_address_id", null);
            f fVar = (f) aVar3;
            List listP = fVar.p();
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
            d dVar4 = aVar.b;
            b bVar2 = aVar.f60834d;
            List listP2 = fVar.p();
            listP2.getClass();
            ArrayList arrayListN = s.n(listP2);
            in.swiggy.koordinates.core.a aVarM = address != null ? s.m(address) : null;
            locationPermissionHandlerImpl$setCurrentLocation$2.f60825a = eVar3;
            locationPermissionHandlerImpl$setCurrentLocation$2.b = i2;
            locationPermissionHandlerImpl$setCurrentLocation$2.f60828e = 2;
            Object objA = dVar4.a(bVar2, arrayListN, aVarM, false, null, locationPermissionHandlerImpl$setCurrentLocation$2);
            if (objA != coroutineSingletons) {
                eVar = eVar3;
                i3 = i2;
                obj = objA;
                kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
                kotlinx.coroutines.android.d dVar5 = m.f88127a;
                LocationPermissionHandlerImpl$setCurrentLocation$3 locationPermissionHandlerImpl$setCurrentLocation$5 = new LocationPermissionHandlerImpl$setCurrentLocation$3((i) obj, aVar, eVar, null);
                locationPermissionHandlerImpl$setCurrentLocation$2.f60825a = null;
                locationPermissionHandlerImpl$setCurrentLocation$2.b = i3;
                locationPermissionHandlerImpl$setCurrentLocation$2.f60828e = 3;
            }
        }
        return coroutineSingletons;
    }

    public final void b(boolean z) {
        if (z) {
            this.r = true;
            u1 u1Var = this.q;
            if (u1Var != null) {
                u1Var.e(null);
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.q = n.w(this.f60832a, kotlinx.coroutines.scheduling.d.f88225a.plus(new coil.f(a0.f87708a, 20)), null, new LocationPermissionHandlerImpl$requestCurrentLocation$2(this, null), 2);
        }
        if (this.r || z) {
            return;
        }
        this.r = true;
        c(false);
    }

    public final void c(boolean z) {
        this.f60840j.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.n(28, ((Boolean) this.f60843m.invoke()).booleanValue(), z)));
    }

    public final void d() {
        FragmentActivity activity;
        if (this.r) {
            return;
        }
        Fragment fragment = (Fragment) this.f60841k.f51555c.get();
        c(!((fragment == null || (activity = fragment.getActivity()) == null) ? false : androidx.core.app.d.y(activity, "android.permission.ACCESS_FINE_LOCATION")));
    }
}
