package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import com.bureau.devicefingerprint.datacollectors.e;
import com.bureau.devicefingerprint.models.devicedataholder.CameraInjectionInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.iap.t;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.location.b;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f90925a;

    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider$getLastKnownLocation$2$1", f = "TestLocationInfoProvider.kt", l = {81}, m = "invokeSuspend")
    public final class COM6 extends SuspendLambda implements Function2<d0, d<? super Location>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f90926a;
        public final /* synthetic */ r1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public COM6(r1 r1Var, d dVar) {
            super(2, dVar);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new COM6(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((COM6) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90926a;
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            Task lastLocation = ((b) this.b.b.getF87262a()).getLastLocation();
            lastLocation.getClass();
            this.f90926a = 1;
            Object objB = s.b(lastLocation, this);
            return objB == coroutineSingletons ? coroutineSingletons : objB;
        }
    }

    public final class LPT5 extends Lambda implements Function0<LocationManager> {
        public final /* synthetic */ r1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT5(r1 r1Var) {
            super(0);
            this.b = r1Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object systemService = this.b.f90944a.getSystemService(FirebaseAnalytics.Param.LOCATION);
            if (systemService != null) {
                return (LocationManager) systemService;
            }
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.location.LocationManager");
            return null;
        }
    }

    public final class LPT9 extends Lambda implements Function0<b> {
        public final /* synthetic */ r1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(r1 r1Var) {
            super(0);
            this.b = r1Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Context context = this.b.f90944a;
            int i2 = com.google.android.gms.location.d.f21146a;
            return new zzbp(context);
        }
    }

    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {237}, m = "getAddressFromLocationSafe")
    public final class a0b1c2 extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f90927a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f90928c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0b1c2(r1 r1Var, ContinuationImpl continuationImpl) {
            super(continuationImpl);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90927a = obj;
            this.f90928c |= Integer.MIN_VALUE;
            return this.b.c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this);
        }
    }

    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {81}, m = "getLastKnownLocation")
    public final class check extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f90929a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f90930c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public check(r1 r1Var, ContinuationImpl continuationImpl) {
            super(continuationImpl);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90929a = obj;
            this.f90930c |= Integer.MIN_VALUE;
            return this.b.g(this);
        }
    }

    /* JADX INFO: renamed from: r0$finally, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider$getFreshLocationWithTimeout$2$1", f = "TestLocationInfoProvider.kt", l = {394}, m = "invokeSuspend")
    public final class Cfinally extends SuspendLambda implements Function2<d0, d<? super Location>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f90931a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: r0$finally$LPT9 */
        public final class LPT9 extends Lambda implements Function1<Throwable, Unit> {
            public final /* synthetic */ zzbp b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q1 f90932c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LPT9(zzbp zzbpVar, q1 q1Var) {
                super(1);
                this.b = zzbpVar;
                this.f90932c = q1Var;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.b.removeLocationUpdates(this.f90932c);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cfinally(r1 r1Var, d dVar) {
            super(2, dVar);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new Cfinally(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((Cfinally) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90931a;
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            this.f90931a = 1;
            m mVar = new m(1, a.c(this));
            mVar.t();
            r1 r1Var = this.b;
            Context applicationContext = r1Var.f90944a.getApplicationContext();
            int i3 = com.google.android.gms.location.d.f21146a;
            zzbp zzbpVar = new zzbp(applicationContext);
            q1 q1Var = new q1(zzbpVar, mVar);
            zzbpVar.requestLocationUpdates(r1.b(r1Var), q1Var, Looper.getMainLooper());
            mVar.v(new LPT9(zzbpVar, q1Var));
            Object objS = mVar.s();
            return objS == coroutineSingletons ? coroutineSingletons : objS;
        }
    }

    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider$getAddressFromLocationSafe$2$1", f = "TestLocationInfoProvider.kt", l = {394}, m = "invokeSuspend")
    public final class key extends SuspendLambda implements Function2<d0, d<? super Address>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f90933a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ double f90934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ double f90935d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public key(r1 r1Var, double d2, double d3, d dVar) {
            super(2, dVar);
            this.b = r1Var;
            this.f90934c = d2;
            this.f90935d = d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new key(this.b, this.f90934c, this.f90935d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((key) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90933a;
            int i3 = 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            r1 r1Var = this.b;
            this.f90933a = 1;
            m mVar = new m(1, a.c(this));
            mVar.t();
            try {
                Geocoder geocoder = new Geocoder(r1Var.f90944a, Locale.ENGLISH);
                if (Geocoder.isPresent()) {
                    int i4 = Build.VERSION.SDK_INT;
                    double d2 = this.f90934c;
                    double d3 = this.f90935d;
                    if (i4 >= 33) {
                        geocoder.getFromLocation(d2, d3, 1, new e(mVar, i3));
                    } else {
                        try {
                            List<Address> fromLocation = geocoder.getFromLocation(d2, d3, 1);
                            t.M(mVar, fromLocation != null ? (Address) CollectionsKt.firstOrNull(fromLocation) : null);
                        } catch (Throwable th) {
                            ExceptionSafeExecutorKt.logError(th);
                            t.M(mVar, null);
                        }
                    }
                } else {
                    k kVar = Result.b;
                    mVar.resumeWith(null);
                }
            } catch (Throwable th2) {
                ExceptionSafeExecutorKt.logError(th2);
                t.M(mVar, null);
            }
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS == coroutineSingletons ? coroutineSingletons : objS;
        }
    }

    /* JADX INFO: renamed from: r0$public, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {100}, m = "getFreshLocationWithTimeout")
    public final class Cpublic extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f90936a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f90937c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cpublic(r1 r1Var, ContinuationImpl continuationImpl) {
            super(continuationImpl);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90936a = obj;
            this.f90937c |= Integer.MIN_VALUE;
            return this.b.f(this);
        }
    }

    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {159}, m = "isLocationEnabled")
    public final class token extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public r1 f90938a;
        public Boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f90939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r1 f90940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f90941e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public token(r1 r1Var, ContinuationImpl continuationImpl) {
            super(continuationImpl);
            this.f90940d = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90939c = obj;
            this.f90941e |= Integer.MIN_VALUE;
            return this.f90940d.h(this);
        }
    }

    /* JADX INFO: renamed from: r0$while, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {91}, m = "getCurrentLocation")
    public final class Cwhile extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f90942a;
        public final /* synthetic */ r1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f90943c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cwhile(r1 r1Var, ContinuationImpl continuationImpl) {
            super(continuationImpl);
            this.b = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f90942a = obj;
            this.f90943c |= Integer.MIN_VALUE;
            return this.b.d(this);
        }
    }

    public r0(Context context) {
        context.getClass();
        this.f90925a = context;
    }

    public final CameraInjectionInfo a() {
        EmptyList emptyList = EmptyList.f87280a;
        CameraInjectionInfo cameraInjectionInfo = new CameraInjectionInfo(false, emptyList);
        try {
            if (Build.VERSION.SDK_INT > 29) {
                return new CameraInjectionInfo(false, emptyList);
            }
            List<ResolveInfo> listQueryIntentActivities = this.f90925a.getPackageManager().queryIntentActivities(new Intent("android.media.action.IMAGE_CAPTURE"), 0);
            listQueryIntentActivities.getClass();
            ArrayList arrayList = new ArrayList(b0.q(listQueryIntentActivities, 10));
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            return new CameraInjectionInfo(listQueryIntentActivities.size() > 1, arrayList);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return cameraInjectionInfo;
        }
    }
}
