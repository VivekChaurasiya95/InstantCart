package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.CardSize cardSize = (CPPopupWidget.CardSize) obj;
        cardSize.getClass();
        if (Intrinsics.e(cardSize, CPPopupWidget.CardSize.CARD_SIZE_DEFAULT.INSTANCE)) {
            return BottomToolTipCardType.DEFAULT;
        }
        if (Intrinsics.e(cardSize, CPPopupWidget.CardSize.CARD_SIZE_SMALL.INSTANCE)) {
            return BottomToolTipCardType.CARD_SMALL;
        }
        if (Intrinsics.e(cardSize, CPPopupWidget.CardSize.CARD_SIZE_MEDIUM.INSTANCE)) {
            return BottomToolTipCardType.CARD_MEDIUM;
        }
        if (Intrinsics.e(cardSize, CPPopupWidget.CardSize.CARD_SIZE_LARGE.INSTANCE)) {
            return BottomToolTipCardType.CARD_LARGE;
        }
        return Intrinsics.e(cardSize, CPPopupWidget.CardSize.CARD_SIZE_EXTRA_SMALL.INSTANCE) ? BottomToolTipCardType.CARD_EXTRA_SMALL : BottomToolTipCardType.INVALID;
    }
}
