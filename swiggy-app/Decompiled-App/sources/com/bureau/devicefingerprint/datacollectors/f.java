package com.bureau.devicefingerprint.datacollectors;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.payu.threedsui.constants.UIConstant;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15728a;
    public final IOCoroutineDispatcher b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f15729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f15730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f15731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f15732f;

    public f(Context context, IOCoroutineDispatcher iOCoroutineDispatcher) {
        Deobfuscator$devicefingerprint$Release.getString(-44038150280579L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-44072510018947L);
        iOCoroutineDispatcher.getClass();
        this.f15728a = context;
        this.b = iOCoroutineDispatcher;
        this.f15729c = LazyKt.lazy(new Function0<LocationManager>() { // from class: com.bureau.devicefingerprint.datacollectors.LocationInfoProvider$finally
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                try {
                    Object systemService = this.b.f15728a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-15712840963459L));
                    if (systemService instanceof LocationManager) {
                        return (LocationManager) systemService;
                    }
                    return null;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    return null;
                }
            }
        });
        this.f15730d = new AtomicInteger(0);
        this.f15731e = kotlinx.coroutines.sync.d.a();
    }

    public static final void a(f fVar, boolean z) {
        Lazy lazy = fVar.f15729c;
        d dVar = fVar.f15732f;
        if (dVar != null) {
            try {
                LocationManager locationManager = (LocationManager) lazy.getF87262a();
                if (locationManager != null) {
                    locationManager.removeUpdates(dVar);
                }
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
        }
        d dVar2 = new d(fVar, z);
        fVar.f15732f = dVar2;
        try {
            LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
            if (locationManager2 != null) {
                locationManager2.requestLocationUpdates(Deobfuscator$devicefingerprint$Release.getString(-45056057529731L), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 1.0f, dVar2, Looper.getMainLooper());
            }
        } catch (Throwable th2) {
            ExceptionSafeExecutorKt.logError(th2);
        }
    }

    public static boolean f() {
        Location location = new Location(Deobfuscator$devicefingerprint$Release.getString(-45167726679427L));
        location.setLatitude(55.5d);
        location.setLongitude(55.5d);
        location.setAccuracy(1.0f);
        location.setElapsedRealtimeNanos(System.nanoTime());
        location.setTime(System.currentTimeMillis());
        h(location);
        Location location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-45275100861827L));
        location2.setLatitude(56.5d);
        location2.setLongitude(56.5d);
        location2.setAccuracy(1.0f);
        location2.setElapsedRealtimeNanos(System.nanoTime());
        location2.setTime(System.currentTimeMillis());
        h(location2);
        return (androidx.compose.ui.contentcapture.b.f(location) && androidx.compose.ui.contentcapture.b.f(location2) && Intrinsics.e(location.getProvider(), Deobfuscator$devicefingerprint$Release.getString(-45391064978819L)) && Intrinsics.e(location2.getProvider(), Deobfuscator$devicefingerprint$Release.getString(-45498439161219L))) ? false : true;
    }

    public static void h(Location location) {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                location.setMock(true);
                return;
            }
            Method declaredMethod = Location.class.getDeclaredMethod(Deobfuscator$devicefingerprint$Release.getString(-45073237398915L), Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(location, Boolean.TRUE);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(double d2, double d3, ContinuationImpl continuationImpl) {
        LocationInfoProvider$while locationInfoProvider$while;
        if (continuationImpl instanceof LocationInfoProvider$while) {
            locationInfoProvider$while = (LocationInfoProvider$while) continuationImpl;
            int i2 = locationInfoProvider$while.f15717c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                locationInfoProvider$while.f15717c = i2 - Integer.MIN_VALUE;
            } else {
                locationInfoProvider$while = new LocationInfoProvider$while(this, continuationImpl);
            }
        } else {
            locationInfoProvider$while = new LocationInfoProvider$while(this, continuationImpl);
        }
        Object obj = locationInfoProvider$while.f15716a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = locationInfoProvider$while.f15717c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(obj);
                    return obj;
                }
                defpackage.e.f(Deobfuscator$devicefingerprint$Release.getString(-44849899099523L));
                return null;
            }
            l.b(obj);
            LocationInfoProvider$public locationInfoProvider$public = new LocationInfoProvider$public(this, d2, d3, null);
            locationInfoProvider$while.f15717c = 1;
            Object objH = f0.h(500L, locationInfoProvider$public, locationInfoProvider$while);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    public final Location c() {
        Lazy lazy = this.f15729c;
        try {
            LocationManager locationManager = (LocationManager) lazy.getF87262a();
            List<String> providers = locationManager != null ? locationManager.getProviders(true) : null;
            if (providers == null) {
                providers = EmptyList.f87280a;
            } else {
                Deobfuscator$devicefingerprint$Release.getString(-44570726225283L);
            }
            Location location = null;
            for (String str : providers) {
                LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                Location lastKnownLocation = locationManager2 != null ? locationManager2.getLastKnownLocation(str) : null;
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

    public final boolean d() {
        try {
            LocationManager locationManager = (LocationManager) this.f15729c.getF87262a();
            if (locationManager != null) {
                return locationManager.isProviderEnabled(Deobfuscator$devicefingerprint$Release.getString(-44519186617731L));
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final Boolean e() {
        boolean zIsLocationEnabled;
        int i2;
        Boolean bool = Boolean.FALSE;
        boolean z = false;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    LocationManager locationManager = (LocationManager) this.f15729c.getF87262a();
                    if (locationManager != null) {
                        zIsLocationEnabled = locationManager.isLocationEnabled();
                    }
                    return Boolean.valueOf(zIsLocationEnabled);
                }
                try {
                    i2 = Settings.Secure.getInt(this.f15728a.getContentResolver(), Deobfuscator$devicefingerprint$Release.getString(-44789769557379L));
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    i2 = 0;
                }
                if (i2 != 0 || d() || g()) {
                    z = true;
                }
            } catch (Throwable th2) {
                ExceptionSafeExecutorKt.logError(th2);
            }
            zIsLocationEnabled = z;
            return Boolean.valueOf(zIsLocationEnabled);
        } catch (Throwable th3) {
            ExceptionSafeExecutorKt.logError(th3);
            return bool;
        }
    }

    public final boolean g() {
        try {
            LocationManager locationManager = (LocationManager) this.f15729c.getF87262a();
            if (locationManager != null) {
                return locationManager.isProviderEnabled(Deobfuscator$devicefingerprint$Release.getString(-44536366486915L));
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
