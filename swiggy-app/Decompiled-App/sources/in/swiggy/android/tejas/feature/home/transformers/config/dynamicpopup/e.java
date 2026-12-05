package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    public static CardType a(PopUpWidget.CardType cardType) {
        cardType.getClass();
        if (cardType.equals(PopUpWidget.CardType.CARD_TYPE_HALF_CARD.INSTANCE)) {
            return CardType.HALF_CARD;
        }
        if (cardType.equals(PopUpWidget.CardType.CARD_TYPE_POPUP.INSTANCE)) {
            return CardType.POPUP;
        }
        return cardType.equals(PopUpWidget.CardType.CARD_TYPE_FULL_SCREEN.INSTANCE) ? CardType.FULL_SCREEN : CardType.POPUP;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((PopUpWidget.CardType) obj);
    }
}
