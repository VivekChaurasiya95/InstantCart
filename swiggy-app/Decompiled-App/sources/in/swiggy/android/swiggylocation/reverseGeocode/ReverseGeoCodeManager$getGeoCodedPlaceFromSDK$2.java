package in.swiggy.android.swiggylocation.reverseGeocode;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.swiggylocation.reverseGeocode.ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2", f = "ReverseGeoCodeManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/koordinates/core/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/koordinates/core/c;"}, k = 3, mv = {2, 2, 0})
final class ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.koordinates.core.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f64793a;
    public final /* synthetic */ LatLng b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2(a aVar, LatLng latLng, d dVar) {
        super(2, dVar);
        this.f64793a = aVar;
        this.b = latLng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2(this.f64793a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LatLng latLng = this.b;
        a aVar = this.f64793a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            GeocodedAddress geocodedAddressA = aVar.b.a(latLng.f21233a, latLng.b);
            if (geocodedAddressA != null) {
                return a.a(latLng, "", geocodedAddressA);
            }
            return null;
        } catch (Exception e2) {
            w.e("Location.ReverseGeoCodeManager", "RG SDK fetch failed : " + e2.getMessage());
            return null;
        }
    }
}
