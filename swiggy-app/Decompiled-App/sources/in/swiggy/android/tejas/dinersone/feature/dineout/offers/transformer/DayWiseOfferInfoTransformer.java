package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.presentation.dinersone.v1.OffersInfo;
import com.swiggy.presentation.dinersone.v1.SegmentInfo;
import com.swiggy.presentation.dinersone.v1.TabsOfferInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DayWiseOfferInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "segmentInfoTransformer", "Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "tabsOfferInfoTransformer", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "offerInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DayWiseOfferInfoTransformer implements c {

    @NotNull
    private final c offerInfoTransformer;

    @NotNull
    private final c segmentInfoTransformer;

    @NotNull
    private final c tabsOfferInfoTransformer;

    public DayWiseOfferInfoTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.segmentInfoTransformer = cVar;
        this.tabsOfferInfoTransformer = cVar2;
        this.offerInfoTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DayWiseOfferInfo transform(@NotNull com.swiggy.presentation.dinersone.v1.DayWiseOfferInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new com.swiggy.presentation.dinersone.v1.DayWiseOfferInfo(null, null, null, null, null, 31, null))) {
            return null;
        }
        c cVar = this.segmentInfoTransformer;
        SegmentInfo segment = t.getSegment();
        if (segment == null) {
            segment = new SegmentInfo(null, null, false, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo segmentInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo) cVar.transform(segment);
        c cVar2 = this.tabsOfferInfoTransformer;
        TabsOfferInfo tabs_offer_info = t.getTabs_offer_info();
        if (tabs_offer_info == null) {
            tabs_offer_info = new TabsOfferInfo(null, null, null, null, null, null, 63, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo tabsOfferInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo) cVar2.transform(tabs_offer_info);
        c cVar3 = this.offerInfoTransformer;
        OffersInfo add_on_offer = t.getAdd_on_offer();
        if (add_on_offer == null) {
            add_on_offer = new OffersInfo(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo offersInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo) cVar3.transform(add_on_offer);
        c cVar4 = this.offerInfoTransformer;
        OffersInfo dine_cash_info = t.getDine_cash_info();
        if (dine_cash_info == null) {
            dine_cash_info = new OffersInfo(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo offersInfo2 = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo) cVar4.transform(dine_cash_info);
        if (segmentInfo == null) {
            return null;
        }
        if (tabsOfferInfo == null && offersInfo == null && offersInfo2 == null) {
            return null;
        }
        return new DayWiseOfferInfo(segmentInfo, tabsOfferInfo, offersInfo, offersInfo2);
    }
}
