package in.swiggy.android.widget.image.compose;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ImageGridComposeViewModel$ctaHandler$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = (e) this.receiver;
        in.swiggy.android.cappingsdk.b bVar = eVar.p;
        CappingMode cappingMode = CappingMode.CLICK;
        GridImageItem gridImageItem = eVar.f73536a;
        String id = gridImageItem.getId();
        String entityType = gridImageItem.getEntityType();
        if (entityType == null) {
            entityType = "";
        }
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType, gridImageItem.getFrequencyCapping(), false));
        return Unit.f87273a;
    }
}
