package in.swiggy.android.tejas.feature.google.directions;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.feature.google.directions.model.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DirectionsManager$getDirections$5 extends FunctionReferenceImpl implements Function1<e, ArrayList<ArrayList<LatLng>>> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        return (ArrayList) ((in.swiggy.android.tejas.commons.transformers.c) this.receiver).transform(eVar);
    }
}
