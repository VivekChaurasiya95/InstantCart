package in.swiggy.koordinates.compass.impl;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.k;
import in.swiggy.koordinates.compass.core.dataModels.m;
import in.swiggy.koordinates.compass.core.dataModels.n;
import in.swiggy.koordinates.compass.core.dataModels.o;
import in.swiggy.koordinates.compass.core.dataModels.p;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import in.swiggy.koordinates.core.e;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.koordinates.compass.core.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.a f85006a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f85007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f85009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f85010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f85011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f85012h;

    public c(in.swiggy.koordinates.compass.core.a aVar, Application application, SharedPreferences sharedPreferences, e eVar) {
        application.getClass();
        sharedPreferences.getClass();
        this.f85006a = aVar;
        this.b = application;
        this.f85007c = sharedPreferences;
        this.f85008d = androidx.compose.ui.unit.a.g();
        q0 q0VarA = i.a(new j(eVar == null ? new e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : eVar, p.f84872a));
        this.f85009e = q0VarA;
        this.f85010f = q0VarA;
        q0 q0VarA2 = i.a(null);
        this.f85011g = q0VarA2;
        this.f85012h = q0VarA2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(in.swiggy.koordinates.compass.core.dataModels.b bVar, boolean z, boolean z2, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AndroidLocationContext$getCurrentLocation$1 androidLocationContext$getCurrentLocation$1;
        if (continuationImpl instanceof AndroidLocationContext$getCurrentLocation$1) {
            androidLocationContext$getCurrentLocation$1 = (AndroidLocationContext$getCurrentLocation$1) continuationImpl;
            int i2 = androidLocationContext$getCurrentLocation$1.f84996c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidLocationContext$getCurrentLocation$1.f84996c = i2 - Integer.MIN_VALUE;
            } else {
                androidLocationContext$getCurrentLocation$1 = new AndroidLocationContext$getCurrentLocation$1(this, continuationImpl);
            }
        } else {
            androidLocationContext$getCurrentLocation$1 = new AndroidLocationContext$getCurrentLocation$1(this, continuationImpl);
        }
        Object objA = androidLocationContext$getCurrentLocation$1.f84995a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = androidLocationContext$getCurrentLocation$1.f84996c;
        if (i3 == 0) {
            l.b(objA);
            Context context = this.b;
            context.getClass();
            if (androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0 || androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                throw new LocationPermissionException();
            }
            in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) this.f85012h.getValue();
            if (z2 && aVar != null && bVar.f84857d >= aVar.b && bVar.f84856c >= System.currentTimeMillis() - (aVar.f84848c - aVar.f84852g)) {
                return new f(aVar);
            }
            androidLocationContext$getCurrentLocation$1.f84996c = 1;
            objA = this.f85006a.a(bVar, androidLocationContext$getCurrentLocation$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        in.swiggy.koordinates.compass.core.dataModels.i iVar = (in.swiggy.koordinates.compass.core.dataModels.i) objA;
        if (iVar instanceof f) {
            in.swiggy.koordinates.compass.core.dataModels.a aVarA = ((f) iVar).a();
            q0 q0Var = this.f85011g;
            q0Var.getClass();
            q0Var.l(null, aVarA);
        }
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(in.swiggy.koordinates.compass.core.dataModels.b bVar, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AndroidLocationContext$refreshGPSLocation$1 androidLocationContext$refreshGPSLocation$1;
        if (continuationImpl instanceof AndroidLocationContext$refreshGPSLocation$1) {
            androidLocationContext$refreshGPSLocation$1 = (AndroidLocationContext$refreshGPSLocation$1) continuationImpl;
            int i2 = androidLocationContext$refreshGPSLocation$1.f84998c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidLocationContext$refreshGPSLocation$1.f84998c = i2 - Integer.MIN_VALUE;
            } else {
                androidLocationContext$refreshGPSLocation$1 = new AndroidLocationContext$refreshGPSLocation$1(this, continuationImpl);
            }
        } else {
            androidLocationContext$refreshGPSLocation$1 = new AndroidLocationContext$refreshGPSLocation$1(this, continuationImpl);
        }
        Object objB = androidLocationContext$refreshGPSLocation$1.f84997a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = androidLocationContext$refreshGPSLocation$1.f84998c;
        if (i3 == 0) {
            l.b(objB);
            androidLocationContext$refreshGPSLocation$1.f84998c = 1;
            objB = b(bVar, false, false, androidLocationContext$refreshGPSLocation$1);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objB);
        }
        in.swiggy.koordinates.compass.core.dataModels.i iVar = (in.swiggy.koordinates.compass.core.dataModels.i) objB;
        if (iVar instanceof f) {
            in.swiggy.koordinates.compass.core.dataModels.a aVarA = ((f) iVar).a();
            q0 q0Var = this.f85011g;
            q0Var.getClass();
            q0Var.l(null, aVarA);
        }
        return Unit.f87273a;
    }

    public final void d(j jVar) {
        String str;
        q qVar = jVar.b;
        e eVar = jVar.f84864a;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            str = "last_selected_address_location";
        } else if (qVar instanceof m) {
            str = "last_selected_custom_location";
        } else if (qVar instanceof n) {
            str = "last_known_gps_location";
        } else {
            if (!qVar.equals(p.f84872a) && !qVar.equals(o.f84871a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            str = null;
        }
        LogInstrumentation.d("compass-logs", "Saving values for " + str);
        SharedPreferences sharedPreferences = this.f85007c;
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(eVar.f85061a);
            sb.append(',');
            sb.append(eVar.b);
            sharedPreferences.edit().putString(str, sb.toString()).apply();
        }
        if (Intrinsics.e(eVar, new e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(eVar.f85061a);
        sb2.append(',');
        sb2.append(eVar.b);
        sharedPreferences.edit().putString("last_known_location_context_location", sb2.toString()).apply();
        sharedPreferences.edit().putString("last_known_location_context_location_id", qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a() : null).apply();
    }

    public final void e() {
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) this.f85012h.getValue();
        q0 q0Var = this.f85009e;
        if (aVar == null) {
            j jVar = new j(new e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), p.f84872a);
            q0Var.getClass();
            q0Var.l(null, jVar);
        } else {
            j jVar2 = new j(aVar.f84847a, new n(aVar.b));
            d(jVar2);
            q0Var.getClass();
            q0Var.l(null, jVar2);
        }
    }

    public final void f(e eVar) {
        eVar.getClass();
        j jVar = new j(eVar, o.f84871a);
        q0 q0Var = this.f85009e;
        q0Var.getClass();
        q0Var.l(null, jVar);
    }

    public final void g(e eVar, String str) {
        eVar.getClass();
        str.getClass();
        j jVar = new j(eVar, new in.swiggy.koordinates.compass.core.dataModels.l(str));
        d(jVar);
        q0 q0Var = this.f85009e;
        q0Var.getClass();
        q0Var.l(null, jVar);
    }

    public final void h(e eVar, k kVar) {
        eVar.getClass();
        j jVar = new j(eVar, new m(kVar));
        d(jVar);
        q0 q0Var = this.f85009e;
        q0Var.getClass();
        q0Var.l(null, jVar);
    }
}
