package in.swiggy.android.mxn.feature.home;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.mxn.feature.home.video.f;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionCardViewModel$init$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ObservableField observableField;
        a aVar = (a) this.receiver;
        CollectionDiscoveryCard collectionDiscoveryCard = aVar.f58936a;
        ObservableBoolean observableBoolean = aVar.K;
        if (aVar.T < aVar.G.size() - 1) {
            aVar.T++;
            f fVar = aVar.A;
            if (fVar != null) {
                fVar.l();
            }
            f fVar2 = aVar.A;
            if (fVar2 != null) {
                fVar2.y1 = String.valueOf(fVar2.c(((VideoCard) aVar.G.get(aVar.T)).getVideoId()));
            }
            f fVar3 = aVar.A;
            if (fVar3 != null && (observableField = fVar3.C1) != null) {
                observableField.f(String.valueOf(fVar3.b(((VideoCard) aVar.G.get(aVar.T)).getVideoId(), "")));
            }
            f fVar4 = aVar.A;
            if (fVar4 != null) {
                fVar4.T1 = ((VideoCard) aVar.G.get(aVar.T)).getCta();
            }
            observableBoolean.f(collectionDiscoveryCard.getRestaurantList().get(aVar.T).c());
            f fVar5 = aVar.A;
            if (fVar5 != null) {
                fVar5.i();
            }
        } else {
            aVar.T = 0;
            observableBoolean.f(collectionDiscoveryCard.getRestaurantList().get(aVar.T).c());
            aVar.f58943i.invoke();
        }
        return Unit.f87273a;
    }
}
