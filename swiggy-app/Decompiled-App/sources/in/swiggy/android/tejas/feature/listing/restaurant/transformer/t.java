package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.presentation.food.v2.ExpectationNotifier;
import com.swiggy.presentation.food.v2.ExpectationNotifierIcon;
import com.swiggy.presentation.food.v2.ExpectationNotifierPopup;
import com.swiggy.presentation.food.v2.HalfCardPopUpInfo;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.PopUpData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c halfCardTransformer;

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c iconTransformer;

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c lotteTransformer;

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c popupTransformer;

    public t(r rVar, s sVar, q qVar, in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVar) {
        this.iconTransformer = rVar;
        this.popupTransformer = sVar;
        this.halfCardTransformer = qVar;
        this.lotteTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        expectationNotifier.getClass();
        if (expectationNotifier.equals(new ExpectationNotifier(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier expectationNotifier2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier(0);
        expectationNotifier2.k(expectationNotifier.getText());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.iconTransformer;
        ExpectationNotifierIcon icon = expectationNotifier.getIcon();
        if (icon == null) {
            icon = new ExpectationNotifierIcon(null, false, 0, false, null, 31, null);
        }
        expectationNotifier2.h((IconData) cVar.transform(icon));
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.popupTransformer;
        ExpectationNotifierPopup popup = expectationNotifier.getPopup();
        if (popup == null) {
            popup = new ExpectationNotifierPopup(null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, null, 2047, null);
        }
        expectationNotifier2.i((PopUpData) cVar2.transform(popup));
        expectationNotifier2.f(expectationNotifier.getEnriched_text());
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.halfCardTransformer;
        HalfCardPopUpInfo half_card_popup = expectationNotifier.getHalf_card_popup();
        if (half_card_popup == null) {
            half_card_popup = new HalfCardPopUpInfo(null, null, null, 7, null);
        }
        expectationNotifier2.g((HalfCardPopUpInfoData) cVar3.transform(half_card_popup));
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.lotteTransformer;
        LotteInfoLayoutCard.LotteCardInfo lotte = expectationNotifier.getLotte();
        if (lotte == null) {
            lotte = new LotteInfoLayoutCard.LotteCardInfo(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null);
        }
        expectationNotifier2.j((RemoteLottieEntity) cVar4.transform(lotte));
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.iconTransformer;
        ExpectationNotifierIcon trailing_icon = expectationNotifier.getTrailing_icon();
        if (trailing_icon == null) {
            trailing_icon = new ExpectationNotifierIcon(null, false, 0, false, null, 31, null);
        }
        expectationNotifier2.l((IconData) cVar5.transform(trailing_icon));
        return expectationNotifier2;
    }
}
