package in.swiggy.android.swiggylocation.reverseGeocode;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.swiggylocation.reverseGeocode.ReverseGeoCodeManager", f = "ReverseGeoCodeManager.kt", l = {284, 85, 295, 295}, m = "getGeocodedAddressV2", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ReverseGeoCodeManager$getGeocodedAddressV2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f64800a;
    public d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f64801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f64802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f64803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f64804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f64805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f64806h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeoCodeManager$getGeocodedAddressV2$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64805g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64804f = obj;
        this.f64806h |= Integer.MIN_VALUE;
        return this.f64805g.f(null, null, this);
    }
}
