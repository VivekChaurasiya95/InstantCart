package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import com.bumptech.glide.load.resource.transcode.c;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.d;
import com.google.android.gms.location.e;
import com.google.android.gms.location.g;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f90944a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f90945c;

    public r1(Context context) {
        context.getClass();
        this.f90944a = context;
        this.b = LazyKt.lazy(new r0.LPT9(this));
        this.f90945c = LazyKt.lazy(new r0.LPT5(this));
    }

    public static final LocationRequest b(r1 r1Var) {
        boolean zE;
        r1Var.getClass();
        LocationRequest locationRequestA = LocationRequest.a();
        try {
            a aVar = b2.z;
            Context context = r1Var.f90944a;
            aVar.getClass();
            zE = a.e(context, "android.permission.ACCESS_FINE_LOCATION");
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            zE = false;
        }
        int i2 = zE ? 100 : 102;
        g.a(i2);
        locationRequestA.f21111a = i2;
        locationRequestA.f21115f = 1;
        locationRequestA.y1(0L);
        return locationRequestA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(r1 r1Var, ContinuationImpl continuationImpl) {
        s0 s0Var;
        Throwable th;
        Boolean bool;
        r1Var.getClass();
        if (continuationImpl instanceof s0) {
            s0Var = (s0) continuationImpl;
            int i2 = s0Var.f91089d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s0Var.f91089d = i2 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(r1Var, continuationImpl);
            }
        } else {
            s0Var = new s0(r1Var, continuationImpl);
        }
        Object obj = s0Var.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = s0Var.f91089d;
        boolean z = true;
        if (i3 == 0) {
            l.b(obj);
            Boolean bool2 = Boolean.FALSE;
            try {
                Context context = r1Var.f90944a;
                int i4 = d.f21146a;
                zzce zzceVar = new zzce(context);
                c cVar = new c(3);
                cVar.f15489a.add(b(r1Var));
                t0 t0Var = new t0(zzceVar, cVar, null);
                s0Var.f91087a = bool2;
                s0Var.f91089d = 1;
                Object objH = f0.h(500L, t0Var, s0Var);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objH;
            } catch (Throwable th2) {
                th = th2;
                bool = bool2;
                ExceptionSafeExecutorKt.logError(th);
                return bool;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bool = s0Var.f91087a;
            try {
                l.b(obj);
            } catch (Throwable th3) {
                th = th3;
                ExceptionSafeExecutorKt.logError(th);
                return bool;
            }
        }
        if (((e) obj) == null) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Location a() {
        Lazy lazy = this.f90945c;
        try {
            List<String> providers = ((LocationManager) lazy.getF87262a()).getProviders(true);
            providers.getClass();
            Iterator<String> it = providers.iterator();
            Location location = null;
            while (it.hasNext()) {
                Location lastKnownLocation = ((LocationManager) lazy.getF87262a()).getLastKnownLocation(it.next());
                if (lastKnownLocation != null && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                    location = lastKnownLocation;
                }
            }
            return location;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(double d2, double d3, ContinuationImpl continuationImpl) {
        r0.a0b1c2 a0b1c2Var;
        if (continuationImpl instanceof r0.a0b1c2) {
            a0b1c2Var = (r0.a0b1c2) continuationImpl;
            int i2 = a0b1c2Var.f90928c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a0b1c2Var.f90928c = i2 - Integer.MIN_VALUE;
            } else {
                a0b1c2Var = new r0.a0b1c2(this, continuationImpl);
            }
        } else {
            a0b1c2Var = new r0.a0b1c2(this, continuationImpl);
        }
        Object obj = a0b1c2Var.f90927a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = a0b1c2Var.f90928c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            r0.key keyVar = new r0.key(this, d2, d3, null);
            a0b1c2Var.f90928c = 1;
            Object objH = f0.h(500L, keyVar, a0b1c2Var);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        r0.Cwhile cwhile;
        if (continuationImpl instanceof r0.Cwhile) {
            cwhile = (r0.Cwhile) continuationImpl;
            int i2 = cwhile.f90943c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cwhile.f90943c = i2 - Integer.MIN_VALUE;
            } else {
                cwhile = new r0.Cwhile(this, continuationImpl);
            }
        } else {
            cwhile = new r0.Cwhile(this, continuationImpl);
        }
        Object obj = cwhile.f90942a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cwhile.f90943c;
        try {
            if (i3 == 0) {
                l.b(obj);
                cwhile.f90943c = 1;
                Object objF = f(cwhile);
                return objF == obj2 ? obj2 : objF;
            }
            if (i3 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ContinuationImpl continuationImpl) {
        r0.Cpublic cpublic;
        if (continuationImpl instanceof r0.Cpublic) {
            cpublic = (r0.Cpublic) continuationImpl;
            int i2 = cpublic.f90937c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cpublic.f90937c = i2 - Integer.MIN_VALUE;
            } else {
                cpublic = new r0.Cpublic(this, continuationImpl);
            }
        } else {
            cpublic = new r0.Cpublic(this, continuationImpl);
        }
        Object obj = cpublic.f90936a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cpublic.f90937c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            r0.Cfinally cfinally = new r0.Cfinally(this, null);
            cpublic.f90937c = 1;
            Object objH = f0.h(500L, cfinally, cpublic);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ContinuationImpl continuationImpl) {
        r0.check checkVar;
        if (continuationImpl instanceof r0.check) {
            checkVar = (r0.check) continuationImpl;
            int i2 = checkVar.f90930c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                checkVar.f90930c = i2 - Integer.MIN_VALUE;
            } else {
                checkVar = new r0.check(this, continuationImpl);
            }
        } else {
            checkVar = new r0.check(this, continuationImpl);
        }
        Object obj = checkVar.f90929a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = checkVar.f90930c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(obj);
                    return obj;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            r0.COM6 com6 = new r0.COM6(this, null);
            checkVar.f90930c = 1;
            Object objH = f0.h(500L, com6, checkVar);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object h(ContinuationImpl continuationImpl) {
        r0.token tokenVar;
        Throwable th;
        ?? r7;
        ?? r8;
        ?? r0;
        if (continuationImpl instanceof r0.token) {
            tokenVar = (r0.token) continuationImpl;
            int i2 = tokenVar.f90941e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tokenVar.f90941e = i2 - Integer.MIN_VALUE;
            } else {
                tokenVar = new r0.token(this, continuationImpl);
            }
        } else {
            tokenVar = new r0.token(this, continuationImpl);
        }
        ?? r9 = tokenVar.f90939c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tokenVar.f90941e;
        boolean zI = true;
        try {
            if (i3 == 0) {
                l.b(r9);
                r9 = Boolean.FALSE;
                try {
                    if (com.google.android.gms.common.c.f20694d.c(this.f90944a, com.google.android.gms.common.d.f20695a) == 0) {
                        tokenVar.f90938a = this;
                        tokenVar.b = r9;
                        tokenVar.f90941e = 1;
                        Object objE = e(this, tokenVar);
                        r0 = objE;
                        r8 = r9;
                        if (objE == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        zI = i();
                        r9 = r9;
                    }
                } catch (Throwable th2) {
                    ExceptionSafeExecutorKt.logError(th2);
                }
                return Boolean.valueOf(zI);
            }
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7 = tokenVar.b;
            r1 r1Var = tokenVar.f90938a;
            try {
                l.b(r9);
                r8 = r7;
                this = r1Var;
                r0 = r9;
            } catch (Throwable th3) {
                th = th3;
                ExceptionSafeExecutorKt.logError(th);
                return r7;
            }
            r9 = r8;
            if (!((Boolean) r0).booleanValue()) {
                if (this.i()) {
                    r9 = r8;
                } else {
                    zI = false;
                    r9 = r8;
                }
            }
            return Boolean.valueOf(zI);
        } catch (Throwable th4) {
            ?? r6 = r9;
            th = th4;
            r7 = r6;
        }
    }

    public final boolean i() {
        int i2;
        boolean zIsProviderEnabled;
        boolean zIsProviderEnabled2;
        try {
            int i3 = Build.VERSION.SDK_INT;
            Lazy lazy = this.f90945c;
            if (i3 >= 28) {
                return ((LocationManager) lazy.getF87262a()).isLocationEnabled();
            }
            try {
                i2 = Settings.Secure.getInt(this.f90944a.getContentResolver(), "location_mode");
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                i2 = 0;
            }
            if (i2 == 0) {
                try {
                    zIsProviderEnabled = ((LocationManager) lazy.getF87262a()).isProviderEnabled("gps");
                } catch (Throwable th2) {
                    ExceptionSafeExecutorKt.logError(th2);
                    zIsProviderEnabled = false;
                }
                if (!zIsProviderEnabled) {
                    try {
                        zIsProviderEnabled2 = ((LocationManager) lazy.getF87262a()).isProviderEnabled("network");
                    } catch (Throwable th3) {
                        ExceptionSafeExecutorKt.logError(th3);
                        zIsProviderEnabled2 = false;
                    }
                    if (!zIsProviderEnabled2) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th4) {
            ExceptionSafeExecutorKt.logError(th4);
            return false;
        }
    }
}
