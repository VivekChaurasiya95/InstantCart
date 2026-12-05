package com.bureau.devicefingerprint.datacollectors;

import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.iap.t;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.datacollectors.LocationInfoProvider$getAddressFromLocationSafe$2$1", f = "LocationInfoProvider.kt", l = {355}, m = "invokeSuspend")
public final class LocationInfoProvider$public extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Address>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15713a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f15714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f15715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationInfoProvider$public(f fVar, double d2, double d3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f15714c = d2;
        this.f15715d = d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationInfoProvider$public(this.b, this.f15714c, this.f15715d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationInfoProvider$public) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f15713a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f(Deobfuscator$devicefingerprint$Release.getString(-31952112309635L));
            return null;
        }
        l.b(obj);
        f fVar = this.b;
        this.f15713a = 1;
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
        mVar.t();
        try {
            Geocoder geocoder = new Geocoder(fVar.f15728a, Locale.ENGLISH);
            if (Geocoder.isPresent()) {
                int i3 = Build.VERSION.SDK_INT;
                double d2 = this.f15714c;
                double d3 = this.f15715d;
                if (i3 >= 33) {
                    geocoder.getFromLocation(d2, d3, 1, new e(mVar, 0));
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
