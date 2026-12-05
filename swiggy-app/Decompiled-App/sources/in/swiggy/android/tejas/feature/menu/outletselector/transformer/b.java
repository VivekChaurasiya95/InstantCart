package in.swiggy.android.tejas.feature.menu.outletselector.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.presentation.food.v2.SiblingOutletsSection;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c outletSelectorEntityTransformer;

    public b(a aVar) {
        this.outletSelectorEntityTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<CardInfo> cards;
        Response response = (Response) obj;
        response.getClass();
        SuccessResponse success = response.getSuccess();
        if (success != null && (cards = success.getCards()) != null) {
            for (CardInfo cardInfo : cards) {
                if (cardInfo.getCard() != null) {
                    Card card = cardInfo.getCard();
                    card.getClass();
                    AnyMessage card2 = card.getCard();
                    if ((card2 != null ? (SiblingOutletsSection) card2.unpackOrNull(SiblingOutletsSection.ADAPTER) : null) != null) {
                        Card card3 = cardInfo.getCard();
                        card3.getClass();
                        AnyMessage card4 = card3.getCard();
                        card4.getClass();
                        in.swiggy.android.tejas.feature.menu.outletselector.model.a aVar = (in.swiggy.android.tejas.feature.menu.outletselector.model.a) this.outletSelectorEntityTransformer.transform((SiblingOutletsSection) card4.unpack(SiblingOutletsSection.ADAPTER));
                        if (aVar != null) {
                            aVar.g(response.getRequest_id());
                        }
                        return aVar;
                    }
                }
            }
        }
        return null;
    }
}
