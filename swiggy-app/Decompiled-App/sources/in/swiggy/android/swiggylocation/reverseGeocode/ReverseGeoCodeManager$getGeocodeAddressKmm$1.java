package in.swiggy.android.swiggylocation.reverseGeocode;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.swiggylocation.reverseGeocode.ReverseGeoCodeManager", f = "ReverseGeoCodeManager.kt", l = {176, 192, 196}, m = "getGeocodeAddressKmm", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ReverseGeoCodeManager$getGeocodeAddressKmm$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f64797a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f64798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64799d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeoCodeManager$getGeocodeAddressKmm$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64798c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64799d |= Integer.MIN_VALUE;
        return this.f64798c.d(null, null, this);
    }
}
