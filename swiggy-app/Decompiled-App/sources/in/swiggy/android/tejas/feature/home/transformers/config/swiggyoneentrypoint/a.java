package in.swiggy.android.tejas.feature.home.transformers.config.swiggyoneentrypoint;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LoyaltyActionEntryPoint;
import com.swiggy.gandalf.widgets.v2.OneTapSwiggyOneEntryPoint;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.e;
import in.swiggy.android.tejas.feature.home.model.pageconfig.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final ContainerAnimationTransformer containerAnimationTransformer;

    @NotNull
    private final e remoteLottieSectionTransformer;

    public a(e eVar, ContainerAnimationTransformer containerAnimationTransformer) {
        this.remoteLottieSectionTransformer = eVar;
        this.containerAnimationTransformer = containerAnimationTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(HomeConfigData homeConfigData) {
        OneTapSwiggyOneEntryPoint oneTapSwiggyOneEntryPoint;
        String str;
        AnyMessage card;
        LoyaltyActionEntryPoint loyaltyActionEntryPoint;
        homeConfigData.getClass();
        SuccessResponse.PageConfigs pageConfig = homeConfigData.getPageConfig();
        ArrayList arrayList = new ArrayList();
        for (Card card2 : pageConfig.getConfig_info()) {
            AnyMessage card3 = card2.getCard();
            if ((card3 != null ? (OneTapSwiggyOneEntryPoint) card3.unpackOrNull(OneTapSwiggyOneEntryPoint.ADAPTER) : null) != null) {
                AnyMessage card4 = card2.getCard();
                if (card4 != null && (oneTapSwiggyOneEntryPoint = (OneTapSwiggyOneEntryPoint) card4.unpack(OneTapSwiggyOneEntryPoint.ADAPTER)) != null) {
                    k kVar = new k(oneTapSwiggyOneEntryPoint.getIcon_image(), oneTapSwiggyOneEntryPoint.getBg_image(), oneTapSwiggyOneEntryPoint.getText(), oneTapSwiggyOneEntryPoint.getText_color(), oneTapSwiggyOneEntryPoint.getCta(), null, null);
                    Map<String, Object> extraData = homeConfigData.getExtraData();
                    Object obj = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                    str = obj instanceof String ? (String) obj : null;
                    kVar.setRequestId(str != null ? str : "null");
                    arrayList.add(kVar);
                }
            } else {
                AnyMessage card5 = card2.getCard();
                if ((card5 != null ? (LoyaltyActionEntryPoint) card5.unpackOrNull(LoyaltyActionEntryPoint.ADAPTER) : null) != null && (card = card2.getCard()) != null && (loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) card.unpack(LoyaltyActionEntryPoint.ADAPTER)) != null) {
                    Cta cta = loyaltyActionEntryPoint.getCta();
                    e eVar = this.remoteLottieSectionTransformer;
                    LotteInfoLayoutCard info = loyaltyActionEntryPoint.getInfo();
                    if (info == null) {
                        info = new LotteInfoLayoutCard(null, null, null, 7, null);
                    }
                    k kVar2 = new k(null, null, null, null, cta, eVar.transform(info), this.containerAnimationTransformer.transform(loyaltyActionEntryPoint.getAnimation_type()));
                    Map<String, Object> extraData2 = homeConfigData.getExtraData();
                    Object obj2 = extraData2 != null ? extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                    str = obj2 instanceof String ? (String) obj2 : null;
                    kVar2.setRequestId(str != null ? str : "null");
                    arrayList.add(kVar2);
                }
            }
        }
        return arrayList;
    }
}
