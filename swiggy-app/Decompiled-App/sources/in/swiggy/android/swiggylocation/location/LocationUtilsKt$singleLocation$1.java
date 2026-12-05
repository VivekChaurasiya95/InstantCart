package in.swiggy.android.swiggylocation.location;

import android.content.Context;
import android.location.LocationManager;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylocation.location.LocationUtilsKt$singleLocation$1", f = "LocationUtils.kt", l = {283}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class LocationUtilsKt$singleLocation$1 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64750a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.location.b f64751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocationGps f64752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f64753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LocationManager f64754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f64755g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationUtilsKt$singleLocation$1(long j2, Context context, LocationManager locationManager, com.google.android.gms.location.b bVar, LocationGps locationGps, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64751c = bVar;
        this.f64752d = locationGps;
        this.f64753e = context;
        this.f64754f = locationManager;
        this.f64755g = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LocationUtilsKt$singleLocation$1 locationUtilsKt$singleLocation$1 = new LocationUtilsKt$singleLocation$1(this.f64755g, this.f64753e, this.f64754f, this.f64751c, this.f64752d, dVar);
        locationUtilsKt$singleLocation$1.b = obj;
        return locationUtilsKt$singleLocation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationUtilsKt$singleLocation$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        n nVar = (n) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64750a;
        if (i2 == 0) {
            l.b(obj);
            this.f64751c.getCurrentLocation(100, new com.google.android.gms.tasks.l()).g(new in.swiggy.android.searchpagecommons.l(new g(nVar, this.f64752d, this.f64753e, this.f64754f, this.f64755g), 4)).d(new in.swiggy.android.searchpagecommons.l(nVar, 5));
            in.swiggy.android.searchresults.aisearchloader.b bVar = new in.swiggy.android.searchresults.aisearchloader.b(8);
            this.b = null;
            this.f64750a = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
