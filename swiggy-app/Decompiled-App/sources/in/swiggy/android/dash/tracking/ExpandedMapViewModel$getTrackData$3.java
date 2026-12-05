package in.swiggy.android.dash.tracking;

import in.swiggy.android.dash.tracking.map.MapViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ExpandedMapViewModel$getTrackData$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.tracking.model.consumable.c, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.tracking.model.consumable.c cVar = (in.swiggy.android.tejas.feature.tracking.model.consumable.c) obj;
        cVar.getClass();
        ((MapViewModel) this.receiver).k(cVar);
        return Unit.f87273a;
    }
}
