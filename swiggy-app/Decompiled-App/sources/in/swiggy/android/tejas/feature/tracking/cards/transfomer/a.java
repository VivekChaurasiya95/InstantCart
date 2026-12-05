package in.swiggy.android.tejas.feature.tracking.cards.transfomer;

import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardList;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Widget;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<Widget> widgets;
        Card card;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        CardList cardList = (CardList) aVar.getData();
        if (cardList != null && (widgets = cardList.getWidgets()) != null) {
            Iterator<T> it = widgets.iterator();
            while (it.hasNext()) {
                CardContainer container = ((Widget) it.next()).getContainer();
                if (container != null && (card = container.getCard()) != null) {
                    arrayList.add(card);
                }
            }
        }
        return arrayList;
    }
}
