package in.swiggy.android.track.v4.service.extension.maps;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import in.swiggy.android.track.v4.service.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        com.google.android.gms.maps.model.e eVar = (com.google.android.gms.maps.model.e) obj;
        LatLng latLng = (LatLng) obj3;
        LatLngBounds latLngBounds = (LatLngBounds) obj4;
        eVar.getClass();
        latLng.getClass();
        latLngBounds.getClass();
        g.a((s) this.receiver, eVar, (com.google.android.gms.maps.model.g) obj2, latLng, latLngBounds);
        return Unit.f87273a;
    }
}
