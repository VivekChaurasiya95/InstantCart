package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class VoucherDetailCardViewModel$getDataModel$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String clickObjectName;
        String value;
        Integer position;
        DealInformation deal;
        CTA buttonCTA;
        ((String) obj).getClass();
        p pVar = (p) this.receiver;
        pVar.getClass();
        SkuData skuData = pVar.n;
        if (skuData != null) {
            SkuInfoData info = skuData.getInfo();
            AnalyticsData analytics = (info == null || (deal = info.getDeal()) == null || (buttonCTA = deal.getButtonCTA()) == null) ? null : buttonCTA.getAnalytics();
            in.swiggy.android.analytics.interfaces.a aVarA4 = pVar.a4();
            if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                screenName = "voucher_half_card";
            }
            if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
                clickObjectName = "add_button_object";
            }
            if (analytics == null || (value = analytics.getValue()) == null) {
                value = "add_button_value";
            }
            pVar.a4().d(aVarA4.s(screenName, clickObjectName, value, (analytics == null || (position = analytics.getPosition()) == null) ? 9999 : position.intValue(), analytics != null ? analytics.getContext() : null, analytics != null ? analytics.getExtraData() : null));
        }
        return Unit.f87273a;
    }
}
