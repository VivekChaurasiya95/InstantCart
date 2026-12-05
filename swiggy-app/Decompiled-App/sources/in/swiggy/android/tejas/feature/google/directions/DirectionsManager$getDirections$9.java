package in.swiggy.android.tejas.feature.google.directions;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DirectionsManager$getDirections$9 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.google.directions.model.c, ArrayList<ArrayList<LatLng>>> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.google.directions.model.c cVar = (in.swiggy.android.tejas.feature.google.directions.model.c) obj;
        cVar.getClass();
        return (ArrayList) ((in.swiggy.android.tejas.commons.transformers.c) this.receiver).transform(cVar);
    }
}
