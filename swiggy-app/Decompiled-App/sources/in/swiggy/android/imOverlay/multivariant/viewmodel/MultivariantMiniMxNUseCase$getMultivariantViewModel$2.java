package in.swiggy.android.imOverlay.multivariant.viewmodel;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MultivariantMiniMxNUseCase$getMultivariantViewModel$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.commons.feature.e, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.commons.feature.e eVar = (in.swiggy.android.tejas.commons.feature.e) obj;
        eVar.getClass();
        m mVar = (m) this.receiver;
        mVar.getClass();
        in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
        Pair pair = new Pair(EntityTileTextContainer.TITLE, cta != null ? cta.getText() : null);
        in.swiggy.android.tejas.commons.feature.a cta2 = eVar.getCta();
        HashMap mapE = p0.e(pair, new Pair(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, cta2 != null ? cta2.getUri() : null));
        dagger.a aVar = mVar.y;
        if (aVar != null) {
            ((in.swiggy.android.listingkit.interfaces.k) aVar.get()).h("OPEN_ITEM_IMAGE_STATIC_HC", null, mVar.b, mapE);
            return Unit.f87273a;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }
}
