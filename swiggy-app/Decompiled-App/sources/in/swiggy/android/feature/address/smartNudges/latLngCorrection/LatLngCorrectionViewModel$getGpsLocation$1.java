package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.location.Location;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.iap.t;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylocation.location.LocationData;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$getGpsLocation$1", f = "LatLngCorrectionViewModel.kt", l = {396, 398}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LatLngCorrectionViewModel$getGpsLocation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47669a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$getGpsLocation$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionViewModel$getGpsLocation$1$1", f = "LatLngCorrectionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LocationData f47670a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LocationData locationData, i iVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f47670a = locationData;
            this.b = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f47670a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            i iVar = this.b;
            j jVar = iVar.f47716j;
            k kVar = iVar.f47710d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            LocationData locationData = this.f47670a;
            if (locationData == null) {
                w.l("LatLngCorrectionViewModel.GPS", (Throwable) iVar.f47713g.f47630d);
            } else {
                Location location = locationData.b;
                LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
                ((MutableLiveData) iVar.f47715i.f9034g).setValue(LatLngCorrectionMarkerState.COLLAPSED);
                iVar.K3(latLng, true);
                androidx.navigation.i iVar2 = iVar.f47718l;
                if (iVar2 != null) {
                    in.swiggy.android.swiggylocation.location.a aVar = iVar.t;
                    Drawable drawableF = kVar.f(in.swiggy.android.commonapp.g.my_location_marker);
                    aVar.getClass();
                    drawableF.getClass();
                    com.google.android.gms.maps.g gVar = (com.google.android.gms.maps.g) iVar2.f10993c;
                    MarkerOptions markerOptions = new MarkerOptions();
                    markerOptions.f21236a = latLng;
                    markerOptions.a(0.5f);
                    markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(t.S(drawableF, 30, 30, 4));
                    aVar.f64757c = gVar.b(markerOptions);
                    CircleOptions circleOptions = new CircleOptions();
                    circleOptions.f21206a = latLng;
                    circleOptions.b = 150.0d;
                    circleOptions.f21209e = aVar.f64756a;
                    circleOptions.f21207c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    com.google.android.gms.maps.model.c cVarA = gVar.a(circleOptions);
                    ValueAnimator valueAnimator = aVar.f64761g;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                    aVar.b = cVarA;
                }
            }
            jVar.f47720a.f(false);
            jVar.b.f(kVar.getString(m.confirm_location));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatLngCorrectionViewModel$getGpsLocation$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LatLngCorrectionViewModel$getGpsLocation$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LatLngCorrectionViewModel$getGpsLocation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r3, r13) == r2) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i iVar = this.b;
        in.swiggy.android.feature.address.d dVar = iVar.f47713g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47669a;
        if (i2 == 0) {
            l.b(obj);
            LocationGps locationGps = new LocationGps(null, null, null, 7, null);
            this.f47669a = 1;
            if (dVar.c(locationGps, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        LocationData locationData = (LocationData) dVar.f47629c;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(locationData, iVar, null);
        this.f47669a = 2;
    }
}
