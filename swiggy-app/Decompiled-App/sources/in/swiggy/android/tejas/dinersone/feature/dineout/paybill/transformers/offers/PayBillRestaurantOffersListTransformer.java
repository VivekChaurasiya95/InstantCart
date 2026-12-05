package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersList;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersListTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$OfferList;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersList;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersTransformer;", "payBillRestaurantOffersTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "autoscrollTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;", "gridScrollDotIndicatorTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersOrientationTransformer;", "payBillRestaurantOffersOrientationTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersOrientationTransformer;)V", "t", "transform", "(Ljava/util/List;)Ljava/util/List;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridScrollDotIndicatorTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersOrientationTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillRestaurantOffersListTransformer implements c {

    @NotNull
    private final c autoscrollTransformer;

    @NotNull
    private final GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer;

    @NotNull
    private final PayBillRestaurantOffersOrientationTransformer payBillRestaurantOffersOrientationTransformer;

    @NotNull
    private final PayBillRestaurantOffersTransformer payBillRestaurantOffersTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public PayBillRestaurantOffersListTransformer(@NotNull g gVar, @NotNull PayBillRestaurantOffersTransformer payBillRestaurantOffersTransformer, @NotNull c cVar, @NotNull GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer, @NotNull PayBillRestaurantOffersOrientationTransformer payBillRestaurantOffersOrientationTransformer) {
        gVar.getClass();
        payBillRestaurantOffersTransformer.getClass();
        cVar.getClass();
        gridScrollDotIndicatorTransformer.getClass();
        payBillRestaurantOffersOrientationTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.payBillRestaurantOffersTransformer = payBillRestaurantOffersTransformer;
        this.autoscrollTransformer = cVar;
        this.gridScrollDotIndicatorTransformer = gridScrollDotIndicatorTransformer;
        this.payBillRestaurantOffersOrientationTransformer = payBillRestaurantOffersOrientationTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public List<RestaurantOffersList> transform(@NotNull List<PayAtRestaurantOffers.OfferList> t) {
        t.getClass();
        List<PayAtRestaurantOffers.OfferList> list = t;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (PayAtRestaurantOffers.OfferList offerList : list) {
            g gVar = this.textInfoV2Transformer;
            TextInfo header_ = offerList.getHeader_();
            if (header_ == null) {
                header_ = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            TextInfoV2 textInfoV2Transform = gVar.transform(header_);
            List<RestaurantOffer> listTransform = this.payBillRestaurantOffersTransformer.transform(offerList.getOffers());
            c cVar = this.autoscrollTransformer;
            Layout.AutoScrollConfig scroll_config = offerList.getScroll_config();
            if (scroll_config == null) {
                scroll_config = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
            }
            AutoscrollConfig autoscrollConfig = (AutoscrollConfig) cVar.transform(scroll_config);
            GridScrollDotIndicatorTransformer gridScrollDotIndicatorTransformer = this.gridScrollDotIndicatorTransformer;
            DotScrollBar dot_scroll_bar = offerList.getDot_scroll_bar();
            if (dot_scroll_bar == null) {
                dot_scroll_bar = new DotScrollBar(null, null, 0, 0, 0, b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null);
            }
            arrayList.add(new RestaurantOffersList(textInfoV2Transform, listTransform, autoscrollConfig, gridScrollDotIndicatorTransformer.transform(dot_scroll_bar), this.payBillRestaurantOffersOrientationTransformer.transform(offerList.getOrientation()), this.payBillRestaurantOffersTransformer.transform(offerList.getNext_best_offers())));
        }
        return CollectionsKt.E0(arrayList);
    }
}
